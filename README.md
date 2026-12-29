# Messages FpML échangés entre frontOffice et backOffice

## Introduction à FpML

FpML (*Financial products Markup Language*) est le standard d'échange d'informations métier pour la négociation et le traitement électroniques des produits financiers : swaps, dérivés, produits structurés et produits de change (FX). Fondé sur XML, il est publié sous une licence libre (*FpML Public License*) et maintenu par l'ISDA (*International Swaps and Derivatives Association*).

**Objectif.** Automatiser la circulation de l'information entre tous les acteurs du marché des dérivés (contreparties et clients), quels que soient les logiciels et les infrastructures qu'ils utilisent.

**Couverture.** D'abord centré sur la description des dérivés de taux, le standard couvre aujourd'hui en détail les différentes classes d'actifs dérivés ainsi que de nombreux processus métier avant, pendant et après la négociation. Il s'est étendu aux prêts commerciaux, aux obligations et aux opérations de repo, et depuis la version 5.7 il représente aussi des documents juridiques, à commencer par le CSA standardisé.

**Intérêt.** FpML est conçu pour être modulaire, simple à utiliser et compréhensible par les professionnels de la finance :
- les instruments sont décrits dans un format lisible à la fois par les machines et par les humains, ce qui permet la communication de système à système ;
- les informations s'échangent facilement entre applications hétérogènes, de nombreux éditeurs proposant des solutions qui prennent en charge FpML ;
- les coûts de traitement baissent, grâce à des échanges entre applications et des mises en œuvre moins coûteux ;
- l'automatisation réduit les risques opérationnels.

**Versions.** FpML est publié par versions (ici la 5.13). Chaque version passe par des *Working Drafts*, puis une *Recommendation* (REC), éventuellement révisée (REC2…). La librairie s'appuie sur la 5.13 REC1 ; les XSD fournis sont ceux de cette version.

**Vues.** Depuis la version 5, FpML est découpé en *vues*, chacune avec ses propres XSD et son propre espace de noms, adaptées à un usage. La version 5.13 publie six vues :

| Vue | Usage |
|---|---|
| **Pretrade** | Décrire les conditions pré-négociation des dérivés ; couvre aussi les messages de contrôle de limite de crédit (*Credit Limit Check*) des flux de *Clearing Certainty*. |
| **Confirmation** | Confirmer le détail précis des contrats et des événements post-négociation ; représentation produit très détaillée, proche de celle de FpML 1 à 4. |
| **Reporting** | Échanges liés aux activités de négociation et de gestion : positions, flux STP, rapprochement. Ce n'est pas la vue du reporting réglementaire ; représentation produit plus souple (nominal, dates clés, parties). |
| **Recordkeeping** | Déclarer les principaux termes économiques des transactions aux référentiels centraux (*Swap Data Repositories*) ; niveau de détail proche de la Confirmation, sans forcément la documentation ni les termes juridiques. |
| **Transparency** | Publication des informations de prix des transactions exécutées ; ne couvre que l'économie principale des opérations standardisées. |
| **Legal** | Documentation juridique, introduite en FpML 5.7 ; le premier document représenté est le *Standard Credit Support Annex* (SCSA), dont on décrit les choix et variables, pas les clauses complètes. |

**Documents et messages.** Un fichier FpML a un élément racine unique, d'un type qui étend `Document` : soit un document de données (`dataDocument`), soit un **message** d'un processus métier (`executionNotification`, `requestConfirmation`…). Un message a un en-tête (`header` : identifiant, émetteur, destinataires, horodatage), des éléments de corrélation qui relient les messages d'un même échange (`correlationId`, `sequenceNumber`), puis son contenu métier (le `trade`, les `party`…). L'attribut `fpmlVersion` (`5-13`) est obligatoire.

**Organisation des XSD.** Les types sont répartis par domaine : `fpml-shared` (types communs : montants, dates, parties…), `fpml-doc` (trade, document), `fpml-msg` (messages, en-têtes), `fpml-fx` (produits de change), `fpml-business-events` et `fpml-confirmation-processes` (événements et messages des processus), `fpml-enum` (énumérations), etc. ; `fpml-main` les rassemble tous.

**Schemes (codifications).** De nombreuses valeurs sont des chaînes accompagnées d'un attribut `...Scheme` qui donne l'URI de la liste de codes utilisée (par exemple `partyIdScheme`, `reasonCodeScheme`). FpML publie ses propres listes (*coding schemes*) ; une organisation peut aussi utiliser les siennes.

## Périmètre de la librairie

Référence : FpML 5.13, vue Confirmation (XSD REC1 fournis dans `src/main/resources/xsd/fpml-5-13/confirmation`). Les éléments racines sont déclarés dans `fpml-confirmation-processes-5-13.xsd` ; leurs types viennent de plusieurs XSD (`fpml-confirmation-processes`, `fpml-msg`, `fpml-doc`, `fpml-shared`, `fpml-fx`).

**Vue couverte** : Confirmation, espace de noms `http://www.fpml.org/FpML-5/confirmation`.

**Échange de messages** : les cinq messages du flux d'exécution entre frontOffice et backOffice, détaillés plus bas :

| Message | Sens | Classe Fpml-lib |
|---|---|---|
| `executionNotification` (nouveau deal ou correction) | frontOffice → backOffice | `confirmationprocesses.ExecutionNotification` |
| `executionRetracted` | frontOffice → backOffice | `confirmationprocesses.ExecutionRetracted` |
| `executionAcknowledgement` | backOffice → frontOffice | `confirmationprocesses.EventRequestAcknowledgement` |
| `executionException` | backOffice → frontOffice | `msg.ExceptionMessage` |

**Produits** : **FX SPOT** et **FX FORWARD** (y compris le forward non livrable, NDF), tous deux représentés par le produit FpML `fxSingleLeg` (classe `fx.FxSingleLeg`), détaillés dans la section « Produits FX : spot et forward ».

**Hors périmètre** : les autres produits FX (`fxSwap`, `fxOption`, `fxDigitalOption`…) et les autres produits dérivés, ainsi que les autres messages de la vue Confirmation (confirmation, clearing, allocation, consentement…).

> **État** : la librairie Fpml-lib sait **construire** les cinq messages en Java : les constructeurs et les setters appliquent les règles du XSD (éléments obligatoires, listes `+`, choix, éléments qui vont ensemble) et refusent un message invalide par une `IllegalArgumentException`.

## Liste des messages

| # | Élément racine | Type XSD | Classe Fpml-lib | Émetteur → destinataire | Quand |
|---|---|---|---|---|---|
| 1 | `executionNotification` | `ExecutionNotification` | `confirmationprocesses.ExecutionNotification` | frontOffice → backOffice | Un deal FX vient d'être exécuté |
| 2 | `executionNotification` avec `isCorrection = true` | `ExecutionNotification` | `confirmationprocesses.ExecutionNotification` | frontOffice → backOffice | Un deal déjà envoyé est corrigé |
| 3 | `executionRetracted` | `ExecutionRetracted` | `confirmationprocesses.ExecutionRetracted` | frontOffice → backOffice | Un deal envoyé par erreur est retiré |
| 4 | `executionAcknowledgement` | `EventRequestAcknowledgement` | `confirmationprocesses.EventRequestAcknowledgement` | backOffice → frontOffice | Réponse à 1, 2 ou 3 : message reçu et pris en compte |
| 5 | `executionException` | `Exception` (fpml-msg) | `msg.ExceptionMessage` | backOffice → frontOffice | Réponse à 1, 2 ou 3 : message rejeté |

`ExceptionMessage` porte ce nom pour ne pas masquer `java.lang.Exception` : c'est un message, pas une exception Java.

## Détail des messages

### 1. executionNotification

- **Rôle** : notifier l'exécution d'un nouveau deal.
- **Contenu** : l'enveloppe du message (voir plus bas), `isCorrection = false`, puis éventuellement l'`originatingEvent`, le `trade` avec son `tradeHeader` (identifiants du deal, date de négociation) et le produit `fxSingleLeg`, et enfin les `party` (au moins une) référencées par le deal et les `account` éventuels.
- **Produits** : la classe `Trade` ne porte que le produit `fxSingleLeg` (FX spot et FX forward, y compris NDF). Un autre produit (`fxSwap`, `fxOption`…) ne peut pas être représenté.
- **Branches du XSD non prises en charge par la librairie** : `tradePackage`, `amendment`, `OptionsEventsBase.model`, `additionalEvent`, `EventValuation.model`, `collateralization`.
- **Réponse attendue** : `executionAcknowledgement` ou `executionException`.

### 2. executionNotification (correction)

- **Rôle** : corriger un deal déjà notifié.
- **Contenu** : même structure que le message 1, avec `isCorrection = true`, les mêmes identifiants de deal (`partyTradeIdentifier`) et le même `correlationId` que la notification d'origine, et un `sequenceNumber` supérieur.
- **Réponse attendue** : `executionAcknowledgement` ou `executionException`.

### 3. executionRetracted

- **Rôle** : retirer un deal envoyé par erreur.
- **Contenu** : l'en-tête du message, puis facultativement `correlationId` et `sequenceNumber`, toujours ensemble (avec `parentCorrelationId` facultatif), qui le relient à la notification d'origine, puis éventuellement l'`originatingEvent` et le `trade` (un `originatingEvent` exige un `trade`), et les `party` / `account` (des `account` exigent au moins une `party`). Pas de `isCorrection` : ce message n'est pas corrigeable.
- **Produits** : comme pour le message 1, seul `fxSingleLeg` est pris en charge ; les autres branches du XSD (`tradePackage`, `additionalEvent`, `optionExercise`) ne sont pas prises en charge par la librairie.
- **Réponse attendue** : `executionAcknowledgement` ou `executionException`.

### 4. executionAcknowledgement

- **Rôle** : accuser réception d'un message 1, 2 ou 3 et confirmer qu'il a été pris en compte.
- **Contenu** :
  - `header/inReplyTo` : le `messageId` du message reçu (obligatoire) ;
  - `validation` (0..n) ;
  - `correlationId` (obligatoire), `parentCorrelationId` et `sequenceNumber` (facultatifs) repris du message reçu ;
  - `onBehalfOf` (facultatif) ;
  - facultatif : `originalMessage`, le message reçu tel quel ;
  - facultatif : `tradeReferenceInformation`, les identifiants du deal, sans ses termes ;
  - facultatif : les `party` du deal et les `account` (des `account` exigent au moins une `party`).
- **Effet dans frontOffice** : le deal est considéré comme reçu par backOffice.

### 5. executionException

- **Rôle** : rejeter un message 1, 2 ou 3 (structure invalide, produit non pris en charge, contrepartie inconnue, version déjà reçue…).
- **Contenu** :
  - `header/inReplyTo` : le `messageId` du message rejeté, facultatif (absent si le message n'a pas pu être lu) ;
  - `validation` (0..n) ;
  - `correlationId`, facultatif, repris du message reçu ; `parentCorrelationId` et `sequenceNumber` ne sont possibles qu'avec un `correlationId` ;
  - au moins un `reason` : `reasonCode` (liste FpML `http://www.fpml.org/coding-scheme/reason-code` par défaut), `location` (où est le problème, par exemple un XPath), `description` ;
  - facultatif : `additionalData` (texte, binaire hexadécimal ou base64, ou message d'origine).
- **Effet dans frontOffice** : le deal doit être corrigé et renvoyé.

## Produits FX : spot et forward

Le FX spot et le FX forward utilisent le même produit FpML, `fxSingleLeg` (type `FxSingleLeg`, classe `fx.FxSingleLeg`), placé dans le `trade` après le `tradeHeader`. Le XSD n'a pas d'élément qui indique « spot » ou « forward » : la différence se voit à la date de valeur par rapport à la date de négociation (`tradeHeader/tradeDate`) et au contenu de `exchangeRate`. Les éléments facultatifs `tenorName`, `tenorPeriod` et `productType` peuvent le préciser.

### Structure commune de `fxSingleLeg`

| Élément | Obligatoire | Classe Fpml-lib | Rôle |
|---|---|---|---|
| `primaryAssetClass`, `secondaryAssetClass*`, `productType*`, `productId*`, `assetClass*` | non | `AssetClass`, `ProductType`, `ProductId` | Classification du produit (`Product.model`) |
| `exchangedCurrency1` | oui | `Payment` | Premier flux : payeur, receveur, montant et devise (`paymentAmount`) |
| `exchangedCurrency2` | oui | `Payment` | Second flux, en sens inverse |
| `dealtCurrency` | non | `DealtCurrencyEnum` | Devise négociée : `ExchangedCurrency1` ou `ExchangedCurrency2` |
| `tenorName` ou `tenorPeriod` | non (l'un ou l'autre) | `FxTenorPeriodEnum` ou `Period` | Échéance : `Broken`, `Today`, `Tomorrow`, `TomorrowNext`, `Spot`, `SpotNext`, ou une période (`3M`…) |
| `valueDate` ou (`currency1ValueDate` et `currency2ValueDate`) | oui (l'un ou l'autre) | `LocalDate` | Date de valeur commune, ou une date par devise |
| `exchangeRate` | oui | `ExchangeRate` | Paire de devises cotée (`quotedCurrencyPair`) et taux traité (`rate`) |
| `nonDeliverableSettlement` | non | `FxCashSettlement` | Règlement en cash dans une seule devise (NDF) |
| `disruption*` | non | `FxDisruption` | Événements de perturbation et solutions de repli (NDF) |

`quotedCurrencyPair` contient `currency1`, `currency2` et `quoteBasis` (`Currency2PerCurrency1` ou `Currency1PerCurrency2`), qui dit dans quel sens le taux est coté.

### FX spot

Échange de deux devises à la date de valeur spot. `exchangeRate` ne contient que le taux traité (`rate`).

Exemple FpML `fx-ex01-fx-spot.xml` : négocié le 2001-10-23, valeur le 2001-10-25 ; party2 paie 10 000 000 GBP à party1, party1 paie 14 800 000 USD à party2, au taux de 1,48 USD pour 1 GBP.

```xml
<fxSingleLeg>
  <exchangedCurrency1>
    <payerPartyReference href="party2"/>
    <receiverPartyReference href="party1"/>
    <paymentAmount><currency>GBP</currency><amount>10000000</amount></paymentAmount>
  </exchangedCurrency1>
  <exchangedCurrency2>
    <payerPartyReference href="party1"/>
    <receiverPartyReference href="party2"/>
    <paymentAmount><currency>USD</currency><amount>14800000</amount></paymentAmount>
  </exchangedCurrency2>
  <valueDate>2001-10-25</valueDate>
  <exchangeRate>
    <quotedCurrencyPair>
      <currency1>GBP</currency1>
      <currency2>USD</currency2>
      <quoteBasis>Currency2PerCurrency1</quoteBasis>
    </quotedCurrencyPair>
    <rate>1.48</rate>
  </exchangeRate>
</fxSingleLeg>
```

### FX forward

Échange de deux devises à une date de valeur postérieure à la date spot. Même structure que le spot ; en plus du taux traité (`rate`), `exchangeRate` peut donner le taux spot (`spotRate`) et les points de terme (`forwardPoints`, avec `pointValue` facultatif). Le XSD n'autorise `forwardPoints` qu'avec `spotRate`.

Exemple FpML `fx-ex03-fx-fwd.xml` : négocié le 2001-11-19, valeur le 2001-12-21 ; party2 paie 10 000 000 EUR à party1, party1 paie 9 175 000 USD à party2, au taux de 0,9175 USD pour 1 EUR (spot 0,9130 + points 0,0045).

```xml
<fxSingleLeg>
  <exchangedCurrency1>
    <payerPartyReference href="party2"/>
    <receiverPartyReference href="party1"/>
    <paymentAmount><currency>EUR</currency><amount>10000000</amount></paymentAmount>
  </exchangedCurrency1>
  <exchangedCurrency2>
    <payerPartyReference href="party1"/>
    <receiverPartyReference href="party2"/>
    <paymentAmount><currency>USD</currency><amount>9175000</amount></paymentAmount>
  </exchangedCurrency2>
  <valueDate>2001-12-21</valueDate>
  <exchangeRate>
    <quotedCurrencyPair>
      <currency1>EUR</currency1>
      <currency2>USD</currency2>
      <quoteBasis>Currency2PerCurrency1</quoteBasis>
    </quotedCurrencyPair>
    <rate>0.9175</rate>
    <spotRate>0.9130</spotRate>
    <forwardPoints>0.0045</forwardPoints>
  </exchangeRate>
</fxSingleLeg>
```

**Forward non livrable (NDF)** : même structure, avec `nonDeliverableSettlement` (devise de règlement, fixings, source du taux) et éventuellement `disruption` ; un seul montant est réglé, dans la devise de règlement (exemple FpML `fx-ex07-non-deliverable-forward.xml`).

## Enveloppe des messages reçus (1, 2 et 3)

| Élément | Obligatoire | Rôle |
|---|---|---|
| `@fpmlVersion` | oui | Version FpML, `5-13` |
| `@expectedBuild`, `@actualBuild` | non | Numéro de build attendu / utilisé (`actualBuild` vaut 7 pour la 5.13 REC1) |
| `header/messageId` | oui | Identifiant unique du message |
| `header/sentBy` | oui | Émetteur du message |
| `header/sendTo` | non (0..n) | Destinataire(s) du message |
| `header/copyTo` | non (0..n) | Destinataire(s) en copie |
| `header/creationTimestamp` | oui | Date et heure de création du message |
| `header/expiryTimestamp` | non | Date et heure après laquelle le message n'est plus valable |
| `validation` | non (0..n) | Règles de validation à appliquer au message |
| `isCorrection` | oui pour 1 et 2, absent pour 3 | `false` pour un nouveau deal, `true` pour une correction |
| `parentCorrelationId` | non | Corrélation parente ; seulement avec `correlationId` |
| `correlationId` | non, mais toujours avec `sequenceNumber` | Relie entre eux tous les messages d'un même deal |
| `sequenceNumber` | non, mais toujours avec `correlationId` | Ordre des messages d'un même `correlationId` |
| `onBehalfOf` | non | Partie pour le compte de laquelle le message est envoyé |
| `party` | oui pour 1 et 2 (au moins une), facultatif pour 3 | Parties référencées par `href` dans le deal |
| `account` | non (0..n) | Comptes ; exigent au moins une `party` |

Éléments de l'en-tête prévus par le XSD mais pas encore pris en charge par la librairie : `implementationSpecification`, `partyMessageInformation`, `dsig:Signature`.

Le `correlationId` est facultatif dans la notification mais obligatoire dans l'acquittement : **frontOffice doit envoyer un `correlationId`**, sinon backOffice ne peut répondre que par une `executionException`.

## Exemples de messages

Les exemples suivent un même deal : un FX forward EUR/USD repris de l'exemple FpML `fx-ex03-fx-fwd.xml` (10 000 000 EUR contre USD, négocié le 2001-11-19, valeur le 2001-12-21). Les identifiants de message, les schemes `frontoffice.example` / `backoffice.example` et les adresses `FRONTOFFICE` / `BACKOFFICE` sont fictifs. Les cinq exemples sont valides par rapport aux XSD FpML 5.13 REC1 (`fpml-main-5-13.xsd`).

### executionNotification

frontOffice notifie le nouveau deal (`isCorrection = false`, `sequenceNumber = 1`).

```xml
<executionNotification xmlns="http://www.fpml.org/FpML-5/confirmation" fpmlVersion="5-13">
  <header>
    <messageId messageIdScheme="http://www.frontoffice.example/coding-scheme/message-id">FO-0001</messageId>
    <sentBy>FRONTOFFICE</sentBy>
    <sendTo>BACKOFFICE</sendTo>
    <creationTimestamp>2001-11-19T08:57:00Z</creationTimestamp>
  </header>
  <isCorrection>false</isCorrection>
  <correlationId correlationIdScheme="http://www.frontoffice.example/coding-scheme/correlation-id">FX987</correlationId>
  <sequenceNumber>1</sequenceNumber>
  <trade>
    <tradeHeader>
      <partyTradeIdentifier>
        <partyReference href="party1"/>
        <tradeId tradeIdScheme="http://www.abn-amro.com/fx/trade-id">ABN1234</tradeId>
      </partyTradeIdentifier>
      <partyTradeIdentifier>
        <partyReference href="party2"/>
        <tradeId tradeIdScheme="http://www.db.com/fx/trade-id">DB5678</tradeId>
      </partyTradeIdentifier>
      <tradeDate>2001-11-19</tradeDate>
    </tradeHeader>
    <fxSingleLeg>
      <exchangedCurrency1>
        <payerPartyReference href="party2"/>
        <receiverPartyReference href="party1"/>
        <paymentAmount>
          <currency>EUR</currency>
          <amount>10000000</amount>
        </paymentAmount>
      </exchangedCurrency1>
      <exchangedCurrency2>
        <payerPartyReference href="party1"/>
        <receiverPartyReference href="party2"/>
        <paymentAmount>
          <currency>USD</currency>
          <amount>9175000</amount>
        </paymentAmount>
      </exchangedCurrency2>
      <valueDate>2001-12-21</valueDate>
      <exchangeRate>
        <quotedCurrencyPair>
          <currency1>EUR</currency1>
          <currency2>USD</currency2>
          <quoteBasis>Currency2PerCurrency1</quoteBasis>
        </quotedCurrencyPair>
        <rate>0.9175</rate>
        <spotRate>0.9130</spotRate>
        <forwardPoints>0.0045</forwardPoints>
      </exchangeRate>
    </fxSingleLeg>
  </trade>
  <party id="party1">
    <partyId partyIdScheme="http://www.fpml.org/coding-scheme/external/iso17442">BFXS5XCH7N0Y05NIXW11</partyId>
  </party>
  <party id="party2">
    <partyId partyIdScheme="http://www.fpml.org/coding-scheme/external/iso17442">213800QILIUD4ROSUO03</partyId>
  </party>
</executionNotification>
```

### executionNotification (correction)

frontOffice corrige le deal : même `correlationId`, mêmes `partyTradeIdentifier`, `isCorrection = true` et `sequenceNumber = 2`. Le taux devient 0,9180 (spot 0,9135 + points 0,0045) et le montant USD 9 180 000.

```xml
<executionNotification xmlns="http://www.fpml.org/FpML-5/confirmation" fpmlVersion="5-13">
  <header>
    <messageId messageIdScheme="http://www.frontoffice.example/coding-scheme/message-id">FO-0002</messageId>
    <sentBy>FRONTOFFICE</sentBy>
    <sendTo>BACKOFFICE</sendTo>
    <creationTimestamp>2001-11-19T10:15:00Z</creationTimestamp>
  </header>
  <isCorrection>true</isCorrection>
  <correlationId correlationIdScheme="http://www.frontoffice.example/coding-scheme/correlation-id">FX987</correlationId>
  <sequenceNumber>2</sequenceNumber>
  <trade>
    <tradeHeader>
      <partyTradeIdentifier>
        <partyReference href="party1"/>
        <tradeId tradeIdScheme="http://www.abn-amro.com/fx/trade-id">ABN1234</tradeId>
      </partyTradeIdentifier>
      <partyTradeIdentifier>
        <partyReference href="party2"/>
        <tradeId tradeIdScheme="http://www.db.com/fx/trade-id">DB5678</tradeId>
      </partyTradeIdentifier>
      <tradeDate>2001-11-19</tradeDate>
    </tradeHeader>
    <fxSingleLeg>
      <exchangedCurrency1>
        <payerPartyReference href="party2"/>
        <receiverPartyReference href="party1"/>
        <paymentAmount>
          <currency>EUR</currency>
          <amount>10000000</amount>
        </paymentAmount>
      </exchangedCurrency1>
      <exchangedCurrency2>
        <payerPartyReference href="party1"/>
        <receiverPartyReference href="party2"/>
        <paymentAmount>
          <currency>USD</currency>
          <amount>9180000</amount>
        </paymentAmount>
      </exchangedCurrency2>
      <valueDate>2001-12-21</valueDate>
      <exchangeRate>
        <quotedCurrencyPair>
          <currency1>EUR</currency1>
          <currency2>USD</currency2>
          <quoteBasis>Currency2PerCurrency1</quoteBasis>
        </quotedCurrencyPair>
        <rate>0.9180</rate>
        <spotRate>0.9135</spotRate>
        <forwardPoints>0.0045</forwardPoints>
      </exchangeRate>
    </fxSingleLeg>
  </trade>
  <party id="party1">
    <partyId partyIdScheme="http://www.fpml.org/coding-scheme/external/iso17442">BFXS5XCH7N0Y05NIXW11</partyId>
  </party>
  <party id="party2">
    <partyId partyIdScheme="http://www.fpml.org/coding-scheme/external/iso17442">213800QILIUD4ROSUO03</partyId>
  </party>
</executionNotification>
```

### executionRetracted

frontOffice retire le deal envoyé par erreur. Le `correlationId` et le `sequenceNumber` suffisent à le désigner ; le `trade` et les `party` sont facultatifs.

```xml
<executionRetracted xmlns="http://www.fpml.org/FpML-5/confirmation" fpmlVersion="5-13">
  <header>
    <messageId messageIdScheme="http://www.frontoffice.example/coding-scheme/message-id">FO-0003</messageId>
    <sentBy>FRONTOFFICE</sentBy>
    <sendTo>BACKOFFICE</sendTo>
    <creationTimestamp>2001-11-19T11:30:00Z</creationTimestamp>
  </header>
  <correlationId correlationIdScheme="http://www.frontoffice.example/coding-scheme/correlation-id">FX987</correlationId>
  <sequenceNumber>3</sequenceNumber>
</executionRetracted>
```

### executionAcknowledgement

backOffice accuse réception de la notification `FO-0001` : `inReplyTo` reprend son `messageId`, `correlationId` et `sequenceNumber` sont repris, `tradeReferenceInformation` ne donne que les identifiants du deal.

```xml
<executionAcknowledgement xmlns="http://www.fpml.org/FpML-5/confirmation" fpmlVersion="5-13">
  <header>
    <messageId messageIdScheme="http://www.backoffice.example/coding-scheme/message-id">BO-0001</messageId>
    <inReplyTo messageIdScheme="http://www.frontoffice.example/coding-scheme/message-id">FO-0001</inReplyTo>
    <sentBy>BACKOFFICE</sentBy>
    <sendTo>FRONTOFFICE</sendTo>
    <creationTimestamp>2001-11-19T08:57:05Z</creationTimestamp>
  </header>
  <correlationId correlationIdScheme="http://www.frontoffice.example/coding-scheme/correlation-id">FX987</correlationId>
  <sequenceNumber>1</sequenceNumber>
  <tradeReferenceInformation>
    <partyTradeIdentifier>
      <partyReference href="party1"/>
      <tradeId tradeIdScheme="http://www.abn-amro.com/fx/trade-id">ABN1234</tradeId>
    </partyTradeIdentifier>
    <partyTradeIdentifier>
      <partyReference href="party2"/>
      <tradeId tradeIdScheme="http://www.db.com/fx/trade-id">DB5678</tradeId>
    </partyTradeIdentifier>
  </tradeReferenceInformation>
  <party id="party1">
    <partyId partyIdScheme="http://www.fpml.org/coding-scheme/external/iso17442">BFXS5XCH7N0Y05NIXW11</partyId>
  </party>
  <party id="party2">
    <partyId partyIdScheme="http://www.fpml.org/coding-scheme/external/iso17442">213800QILIUD4ROSUO03</partyId>
  </party>
</executionAcknowledgement>
```

### executionException

backOffice rejette la correction `FO-0002` parce qu'une contrepartie est inconnue. Le code de rejet vient ici d'une liste interne (`reasonCodeScheme` du backOffice) ; sans `reasonCodeScheme`, c'est la liste FpML `http://www.fpml.org/coding-scheme/reason-code` qui s'applique.

```xml
<executionException xmlns="http://www.fpml.org/FpML-5/confirmation" fpmlVersion="5-13">
  <header>
    <messageId messageIdScheme="http://www.backoffice.example/coding-scheme/message-id">BO-0002</messageId>
    <inReplyTo messageIdScheme="http://www.frontoffice.example/coding-scheme/message-id">FO-0002</inReplyTo>
    <sentBy>BACKOFFICE</sentBy>
    <sendTo>FRONTOFFICE</sendTo>
    <creationTimestamp>2001-11-19T10:15:05Z</creationTimestamp>
  </header>
  <correlationId correlationIdScheme="http://www.frontoffice.example/coding-scheme/correlation-id">FX987</correlationId>
  <sequenceNumber>2</sequenceNumber>
  <reason>
    <reasonCode reasonCodeScheme="http://www.backoffice.example/coding-scheme/reason-code">UNKNOWN_COUNTERPARTY</reasonCode>
    <location locationType="XPath">/executionNotification/party[2]/partyId</location>
    <description>La contrepartie 213800QILIUD4ROSUO03 est inconnue du backOffice</description>
  </reason>
</executionException>
```
