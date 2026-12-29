package org.fpml.fx;

import org.fpml.SampleValues;
import org.fpml.enums.DealtCurrencyEnum;
import org.fpml.enums.FxTenorPeriodEnum;
import org.fpml.shared.AssetClass;
import org.fpml.shared.FxCashSettlement;
import org.fpml.shared.Payment;
import org.fpml.shared.Period;
import org.fpml.shared.ProductId;
import org.fpml.shared.ProductType;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FxSingleLegTest {

    @Test
    void shouldKeepEveryElement() {
        AssetClass primaryAssetClass = SampleValues.assetClass();
        List<AssetClass> secondaryAssetClasses = List.of(SampleValues.assetClass());
        List<ProductType> productTypes = List.of(SampleValues.productType());
        List<ProductId> productIds = List.of(SampleValues.productId());
        List<AssetClass> assetClasses = List.of(SampleValues.assetClass());
        Payment exchangedCurrency1 = SampleValues.payment();
        Payment exchangedCurrency2 = SampleValues.payment();
        DealtCurrencyEnum dealtCurrency = DealtCurrencyEnum.EXCHANGED_CURRENCY1;
        Period tenorPeriod = SampleValues.period();
        LocalDate currency1ValueDate = LocalDate.of(2026, 12, 30);
        LocalDate currency2ValueDate = LocalDate.of(2026, 12, 30);
        ExchangeRate exchangeRate = SampleValues.exchangeRate();
        FxCashSettlement nonDeliverableSettlement = SampleValues.fxCashSettlement();
        List<FxDisruption> disruptions = List.of(SampleValues.fxDisruption());
        Id id = SampleValues.id();

        FxSingleLeg fxSingleLeg = new FxSingleLeg(primaryAssetClass, secondaryAssetClasses, productTypes, productIds, assetClasses, exchangedCurrency1, exchangedCurrency2, dealtCurrency, null, tenorPeriod, null, currency1ValueDate, currency2ValueDate, exchangeRate, nonDeliverableSettlement, disruptions, id);

        assertThat(fxSingleLeg.getPrimaryAssetClass()).isSameAs(primaryAssetClass);
        assertThat(fxSingleLeg.getSecondaryAssetClasses()).containsExactlyElementsOf(secondaryAssetClasses);
        assertThat(fxSingleLeg.getProductTypes()).containsExactlyElementsOf(productTypes);
        assertThat(fxSingleLeg.getProductIds()).containsExactlyElementsOf(productIds);
        assertThat(fxSingleLeg.getAssetClasses()).containsExactlyElementsOf(assetClasses);
        assertThat(fxSingleLeg.getExchangedCurrency1()).isSameAs(exchangedCurrency1);
        assertThat(fxSingleLeg.getExchangedCurrency2()).isSameAs(exchangedCurrency2);
        assertThat(fxSingleLeg.getDealtCurrency()).isSameAs(dealtCurrency);
        assertThat(fxSingleLeg.getTenorPeriod()).isSameAs(tenorPeriod);
        assertThat(fxSingleLeg.getCurrency1ValueDate()).isSameAs(currency1ValueDate);
        assertThat(fxSingleLeg.getCurrency2ValueDate()).isSameAs(currency2ValueDate);
        assertThat(fxSingleLeg.getExchangeRate()).isSameAs(exchangeRate);
        assertThat(fxSingleLeg.getNonDeliverableSettlement()).isSameAs(nonDeliverableSettlement);
        assertThat(fxSingleLeg.getDisruptions()).containsExactlyElementsOf(disruptions);
        assertThat(fxSingleLeg.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(null, null, null, null, null, SampleValues.payment(), SampleValues.payment(), null, null, null, null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), null, null, null);

        assertThat(fxSingleLeg.getPrimaryAssetClass()).isNull();
        assertThat(fxSingleLeg.getSecondaryAssetClasses()).isEmpty();
        assertThat(fxSingleLeg.getProductTypes()).isEmpty();
        assertThat(fxSingleLeg.getProductIds()).isEmpty();
        assertThat(fxSingleLeg.getAssetClasses()).isEmpty();
        assertThat(fxSingleLeg.getDealtCurrency()).isNull();
        assertThat(fxSingleLeg.getTenorName()).isNull();
        assertThat(fxSingleLeg.getTenorPeriod()).isNull();
        assertThat(fxSingleLeg.getValueDate()).isNull();
        assertThat(fxSingleLeg.getNonDeliverableSettlement()).isNull();
        assertThat(fxSingleLeg.getDisruptions()).isEmpty();
        assertThat(fxSingleLeg.getId()).isNull();
    }

    @Test
    void shouldRejectANullExchangedCurrency1() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), null, SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("exchangedCurrency1 is required");
    }

    @Test
    void shouldRejectANullExchangedCurrency2() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), null, DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("exchangedCurrency2 is required");
    }

    @Test
    void shouldRejectANullCurrency1ValueDate() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, null, LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("valueDate, or both currency1ValueDate and currency2ValueDate, are required");
    }

    @Test
    void shouldRejectANullCurrency2ValueDate() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), null, SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("valueDate, or both currency1ValueDate and currency2ValueDate, are required");
    }

    @Test
    void shouldRejectANullExchangeRate() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), null, SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("exchangeRate is required");
    }

    @Test
    void shouldRejectTenorNameWithTheOtherChoice() {
        assertThatThrownBy(() -> new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, FxTenorPeriodEnum.BROKEN, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tenorName and tenorPeriod are mutually exclusive");
    }

    @Test
    void shouldRejectValueDateWithTheOtherChoice() {
        assertThatThrownBy(() -> new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("valueDate and currency1ValueDate/currency2ValueDate are mutually exclusive");
    }

    @Test
    void shouldReplaceEveryElement() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());
        AssetClass newPrimaryAssetClass = SampleValues.assetClass();
        List<AssetClass> newSecondaryAssetClasses = List.of(SampleValues.assetClass());
        List<ProductType> newProductTypes = List.of(SampleValues.productType());
        List<ProductId> newProductIds = List.of(SampleValues.productId());
        List<AssetClass> newAssetClasses = List.of(SampleValues.assetClass());
        Payment newExchangedCurrency1 = SampleValues.payment();
        Payment newExchangedCurrency2 = SampleValues.payment();
        DealtCurrencyEnum newDealtCurrency = DealtCurrencyEnum.EXCHANGED_CURRENCY2;
        Period newTenorPeriod = SampleValues.period();
        LocalDate newCurrency1ValueDate = LocalDate.of(2026, 12, 31);
        LocalDate newCurrency2ValueDate = LocalDate.of(2026, 12, 31);
        ExchangeRate newExchangeRate = SampleValues.exchangeRate();
        FxCashSettlement newNonDeliverableSettlement = SampleValues.fxCashSettlement();
        List<FxDisruption> newDisruptions = List.of(SampleValues.fxDisruption());
        Id newId = SampleValues.id();

        fxSingleLeg.setPrimaryAssetClass(newPrimaryAssetClass);
        assertThat(fxSingleLeg.getPrimaryAssetClass()).isSameAs(newPrimaryAssetClass);
        fxSingleLeg.setSecondaryAssetClasses(newSecondaryAssetClasses);
        assertThat(fxSingleLeg.getSecondaryAssetClasses()).containsExactlyElementsOf(newSecondaryAssetClasses);
        fxSingleLeg.setProductTypes(newProductTypes);
        assertThat(fxSingleLeg.getProductTypes()).containsExactlyElementsOf(newProductTypes);
        fxSingleLeg.setProductIds(newProductIds);
        assertThat(fxSingleLeg.getProductIds()).containsExactlyElementsOf(newProductIds);
        fxSingleLeg.setAssetClasses(newAssetClasses);
        assertThat(fxSingleLeg.getAssetClasses()).containsExactlyElementsOf(newAssetClasses);
        fxSingleLeg.setExchangedCurrency1(newExchangedCurrency1);
        assertThat(fxSingleLeg.getExchangedCurrency1()).isSameAs(newExchangedCurrency1);
        fxSingleLeg.setExchangedCurrency2(newExchangedCurrency2);
        assertThat(fxSingleLeg.getExchangedCurrency2()).isSameAs(newExchangedCurrency2);
        fxSingleLeg.setDealtCurrency(newDealtCurrency);
        assertThat(fxSingleLeg.getDealtCurrency()).isSameAs(newDealtCurrency);
        fxSingleLeg.setTenorPeriod(newTenorPeriod);
        assertThat(fxSingleLeg.getTenorPeriod()).isSameAs(newTenorPeriod);
        fxSingleLeg.setCurrency1ValueDate(newCurrency1ValueDate);
        assertThat(fxSingleLeg.getCurrency1ValueDate()).isSameAs(newCurrency1ValueDate);
        fxSingleLeg.setCurrency2ValueDate(newCurrency2ValueDate);
        assertThat(fxSingleLeg.getCurrency2ValueDate()).isSameAs(newCurrency2ValueDate);
        fxSingleLeg.setExchangeRate(newExchangeRate);
        assertThat(fxSingleLeg.getExchangeRate()).isSameAs(newExchangeRate);
        fxSingleLeg.setNonDeliverableSettlement(newNonDeliverableSettlement);
        assertThat(fxSingleLeg.getNonDeliverableSettlement()).isSameAs(newNonDeliverableSettlement);
        fxSingleLeg.setDisruptions(newDisruptions);
        assertThat(fxSingleLeg.getDisruptions()).containsExactlyElementsOf(newDisruptions);
        fxSingleLeg.setId(newId);
        assertThat(fxSingleLeg.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullExchangedCurrency1InTheSetterAndKeepThePreviousOne() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());
        Payment before = fxSingleLeg.getExchangedCurrency1();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxSingleLeg.setExchangedCurrency1(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("exchangedCurrency1 is required");
        assertThat(fxSingleLeg.getExchangedCurrency1()).isSameAs(before);
    }

    @Test
    void shouldRejectANullExchangedCurrency2InTheSetterAndKeepThePreviousOne() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());
        Payment before = fxSingleLeg.getExchangedCurrency2();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxSingleLeg.setExchangedCurrency2(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("exchangedCurrency2 is required");
        assertThat(fxSingleLeg.getExchangedCurrency2()).isSameAs(before);
    }

    @Test
    void shouldRejectANullExchangeRateInTheSetterAndKeepThePreviousOne() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());
        ExchangeRate before = fxSingleLeg.getExchangeRate();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> fxSingleLeg.setExchangeRate(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("exchangeRate is required");
        assertThat(fxSingleLeg.getExchangeRate()).isSameAs(before);
    }

    @Test
    void shouldRemoveThePrimaryAssetClass() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());

        fxSingleLeg.setPrimaryAssetClass(null);

        assertThat(fxSingleLeg.getPrimaryAssetClass()).isNull();
    }

    @Test
    void shouldRemoveTheSecondaryAssetClasses() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());

        fxSingleLeg.setSecondaryAssetClasses(null);

        assertThat(fxSingleLeg.getSecondaryAssetClasses()).isEmpty();
    }

    @Test
    void shouldRemoveTheProductTypes() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());

        fxSingleLeg.setProductTypes(null);

        assertThat(fxSingleLeg.getProductTypes()).isEmpty();
    }

    @Test
    void shouldRemoveTheProductIds() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());

        fxSingleLeg.setProductIds(null);

        assertThat(fxSingleLeg.getProductIds()).isEmpty();
    }

    @Test
    void shouldRemoveTheAssetClasses() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());

        fxSingleLeg.setAssetClasses(null);

        assertThat(fxSingleLeg.getAssetClasses()).isEmpty();
    }

    @Test
    void shouldRemoveTheDealtCurrency() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());

        fxSingleLeg.setDealtCurrency(null);

        assertThat(fxSingleLeg.getDealtCurrency()).isNull();
    }

    @Test
    void shouldRemoveTheTenorPeriod() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());

        fxSingleLeg.setTenorPeriod(null);

        assertThat(fxSingleLeg.getTenorPeriod()).isNull();
    }

    @Test
    void shouldRemoveTheCurrency1ValueDate() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());

        fxSingleLeg.setCurrency1ValueDate(null);

        assertThat(fxSingleLeg.getCurrency1ValueDate()).isNull();
    }

    @Test
    void shouldRemoveTheCurrency2ValueDate() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());

        fxSingleLeg.setCurrency2ValueDate(null);

        assertThat(fxSingleLeg.getCurrency2ValueDate()).isNull();
    }

    @Test
    void shouldRemoveTheNonDeliverableSettlement() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());

        fxSingleLeg.setNonDeliverableSettlement(null);

        assertThat(fxSingleLeg.getNonDeliverableSettlement()).isNull();
    }

    @Test
    void shouldRemoveTheDisruptions() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());

        fxSingleLeg.setDisruptions(null);

        assertThat(fxSingleLeg.getDisruptions()).isEmpty();
    }

    @Test
    void shouldRemoveTheId() {
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());

        fxSingleLeg.setId(null);

        assertThat(fxSingleLeg.getId()).isNull();
    }

    @Test
    void shouldCopyTheSecondaryAssetClasses() {
        List<AssetClass> source = new ArrayList<>(List.of(SampleValues.assetClass()));
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), source, List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());
        source.add(SampleValues.assetClass());

        assertThat(fxSingleLeg.getSecondaryAssetClasses()).hasSize(1);
        assertThatThrownBy(() -> fxSingleLeg.getSecondaryAssetClasses().add(SampleValues.assetClass()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheProductTypes() {
        List<ProductType> source = new ArrayList<>(List.of(SampleValues.productType()));
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), source, List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());
        source.add(SampleValues.productType());

        assertThat(fxSingleLeg.getProductTypes()).hasSize(1);
        assertThatThrownBy(() -> fxSingleLeg.getProductTypes().add(SampleValues.productType()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheProductIds() {
        List<ProductId> source = new ArrayList<>(List.of(SampleValues.productId()));
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), source, List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());
        source.add(SampleValues.productId());

        assertThat(fxSingleLeg.getProductIds()).hasSize(1);
        assertThatThrownBy(() -> fxSingleLeg.getProductIds().add(SampleValues.productId()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheAssetClasses() {
        List<AssetClass> source = new ArrayList<>(List.of(SampleValues.assetClass()));
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), source, SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), List.of(SampleValues.fxDisruption()), SampleValues.id());
        source.add(SampleValues.assetClass());

        assertThat(fxSingleLeg.getAssetClasses()).hasSize(1);
        assertThatThrownBy(() -> fxSingleLeg.getAssetClasses().add(SampleValues.assetClass()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldCopyTheDisruptions() {
        List<FxDisruption> source = new ArrayList<>(List.of(SampleValues.fxDisruption()));
        FxSingleLeg fxSingleLeg = new FxSingleLeg(SampleValues.assetClass(), List.of(SampleValues.assetClass()), List.of(SampleValues.productType()), List.of(SampleValues.productId()), List.of(SampleValues.assetClass()), SampleValues.payment(), SampleValues.payment(), DealtCurrencyEnum.EXCHANGED_CURRENCY1, null, SampleValues.period(), null, LocalDate.of(2026, 12, 30), LocalDate.of(2026, 12, 30), SampleValues.exchangeRate(), SampleValues.fxCashSettlement(), source, SampleValues.id());
        source.add(SampleValues.fxDisruption());

        assertThat(fxSingleLeg.getDisruptions()).hasSize(1);
        assertThatThrownBy(() -> fxSingleLeg.getDisruptions().add(SampleValues.fxDisruption()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
