package org.fpml;

import org.fpml.businessevents.PackageHeader;
import org.fpml.doc.AdditionalData;
import org.fpml.businessevents.TerminatingEvent;
import org.fpml.businessevents.TradeReferenceInformation;
import org.fpml.doc.AllocationReportingStatus;
import org.fpml.doc.Approval;
import org.fpml.doc.ApprovalId;
import org.fpml.doc.ApprovalType;
import org.fpml.doc.Approvals;
import org.fpml.doc.ClearingStatusValue;
import org.fpml.doc.ExecutionDateTime;
import org.fpml.doc.ExecutionVenueType;
import org.fpml.doc.FpMLVersion;
import org.fpml.doc.LinkId;
import org.fpml.doc.OrderId;
import org.fpml.doc.OrderIdentifier;
import org.fpml.doc.PackageInformation;
import org.fpml.doc.PackageType;
import org.fpml.doc.PartyTradeIdentifier;
import org.fpml.doc.PartyTradeInformation;
import org.fpml.doc.ProblemLocation;
import org.fpml.doc.Reason;
import org.fpml.doc.ReasonCode;
import org.fpml.doc.TimestampTypeScheme;
import org.fpml.doc.Trade;
import org.fpml.doc.TradeCategory;
import org.fpml.doc.TradeHeader;
import org.fpml.doc.TradeIdentifier;
import org.fpml.doc.TradeProcessingTimestamps;
import org.fpml.doc.TradeTimestamp;
import org.fpml.doc.UnprocessedElementWrapper;
import org.fpml.doc.Validation;
import org.fpml.doc.VersionAttributes;
import org.fpml.doc.VersionedTradeId;
import org.fpml.enums.BusinessDayConventionEnum;
import org.fpml.enums.DealtCurrencyEnum;
import org.fpml.enums.FxTenorPeriodEnum;
import org.fpml.enums.PeriodEnum;
import org.fpml.enums.QuoteBasisEnum;
import org.fpml.enums.StandardSettlementStyleEnum;
import org.fpml.fx.CrossRate;
import org.fpml.fx.ExchangeRate;
import org.fpml.fx.FxDisruption;
import org.fpml.fx.FxDisruptionEvent;
import org.fpml.fx.FxDisruptionEvents;
import org.fpml.fx.FxDisruptionFallback;
import org.fpml.fx.FxDisruptionFallbacks;
import org.fpml.fx.FxDisruptionProvisions;
import org.fpml.fx.FxSingleLeg;
import org.fpml.fx.FxTemplateTerms;
import org.fpml.fx.PointValue;
import org.fpml.msg.CorrelationId;
import org.fpml.msg.ExceptionMessageHeader;
import org.fpml.msg.MessageAddress;
import org.fpml.msg.MessageId;
import org.fpml.msg.RequestMessageHeader;
import org.fpml.msg.ResponseMessageHeader;
import org.fpml.shared.Account;
import org.fpml.shared.AccountId;
import org.fpml.shared.AccountName;
import org.fpml.shared.AccountReference;
import org.fpml.shared.AccountType;
import org.fpml.shared.Address;
import org.fpml.shared.AdjustableDate;
import org.fpml.shared.AdjustableOrAdjustedDate;
import org.fpml.shared.AssetClass;
import org.fpml.shared.Beneficiary;
import org.fpml.shared.BusinessCenter;
import org.fpml.shared.BusinessCenterTime;
import org.fpml.shared.BusinessCenters;
import org.fpml.shared.BusinessCentersReference;
import org.fpml.shared.BusinessDayAdjustments;
import org.fpml.shared.CorrespondentInformation;
import org.fpml.shared.CountryCode;
import org.fpml.shared.Currency;
import org.fpml.shared.FpmlString;
import org.fpml.shared.FxCashSettlement;
import org.fpml.shared.FxFixing;
import org.fpml.shared.FxInformationSource;
import org.fpml.shared.FxRateSourceFixing;
import org.fpml.shared.FxSettlementRateSource;
import org.fpml.shared.FxSpotRateSource;
import org.fpml.shared.HourMinuteTime;
import org.fpml.shared.IdentifiedDate;
import org.fpml.shared.InformationProvider;
import org.fpml.shared.InformationSource;
import org.fpml.shared.IntermediaryInformation;
import org.fpml.shared.IssuerId;
import org.fpml.shared.IssuerTradeId;
import org.fpml.shared.MimeType;
import org.fpml.shared.Money;
import org.fpml.shared.NonEmptyLongScheme;
import org.fpml.shared.NonEmptyNormalizedString;
import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyString;
import org.fpml.shared.NonEmptyToken;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.NonNegativeDecimal;
import org.fpml.shared.NonNegativeMoney;
import org.fpml.shared.NormalizedString;
import org.fpml.shared.OnBehalfOf;
import org.fpml.shared.OriginatingEvent;
import org.fpml.shared.Party;
import org.fpml.shared.PartyId;
import org.fpml.shared.PartyName;
import org.fpml.shared.PartyReference;
import org.fpml.shared.PartyRole;
import org.fpml.shared.PartyRoleType;
import org.fpml.shared.Payment;
import org.fpml.shared.PaymentType;
import org.fpml.shared.Percentage;
import org.fpml.shared.Period;
import org.fpml.shared.PersonId;
import org.fpml.shared.PositiveDecimal;
import org.fpml.shared.PositiveMoney;
import org.fpml.shared.PricingStructureReference;
import org.fpml.shared.ProductId;
import org.fpml.shared.ProductType;
import org.fpml.shared.QuotedCurrencyPair;
import org.fpml.shared.RateSourcePage;
import org.fpml.shared.RelatedParty;
import org.fpml.shared.Routing;
import org.fpml.shared.RoutingExplicitDetails;
import org.fpml.shared.RoutingId;
import org.fpml.shared.RoutingIds;
import org.fpml.shared.RoutingIdsAndExplicitDetails;
import org.fpml.shared.Scheme;
import org.fpml.shared.SettlementInformation;
import org.fpml.shared.SettlementInstruction;
import org.fpml.shared.SettlementMethod;
import org.fpml.shared.SettlementRateOption;
import org.fpml.shared.SplitSettlement;
import org.fpml.shared.StreetAddress;
import org.fpml.shared.Token;
import org.fpml.shared.TradeId;
import org.fpml.xsd.Href;
import org.fpml.xsd.Id;
import org.fpml.xsd.NonNegativeInteger;
import org.fpml.xsd.PositiveInteger;
import org.fpml.xsd.XsdDateTime;
import org.fpml.xsd.XsdInteger;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.List;

public final class SampleValues {

    private SampleValues() {
    }

    public static NonEmptyURI uri() {
        return new NonEmptyURI(URI.create("http://www.example.com/coding-scheme"));
    }

    public static Scheme scheme() {
        return new Scheme("Code");
    }

    public static NonEmptyScheme nonEmptyScheme() {
        return new NonEmptyScheme("ID-1");
    }

    public static NonEmptyLongScheme nonEmptyLongScheme() {
        return new NonEmptyLongScheme("ForeignExchange:Spot");
    }

    public static NormalizedString normalizedString() {
        return new NormalizedString("Approved");
    }

    public static NonEmptyNormalizedString nonEmptyNormalizedString() {
        return new NonEmptyNormalizedString("Description");
    }

    public static NonEmptyString nonEmptyString() {
        return new NonEmptyString("Text");
    }

    public static Token token() {
        return new Token("xpath");
    }

    public static NonEmptyToken nonEmptyToken() {
        return new NonEmptyToken("Token");
    }

    public static FpmlString fpmlString() {
        return new FpmlString("Name");
    }

    public static PositiveDecimal positiveDecimal() {
        return new PositiveDecimal(new BigDecimal("1.085"));
    }

    public static NonNegativeDecimal nonNegativeDecimal() {
        return new NonNegativeDecimal(new BigDecimal("1000000"));
    }

    public static Percentage percentage() {
        return new Percentage(new BigDecimal("0.03"));
    }

    public static PointValue pointValue() {
        return new PointValue("0.0001");
    }

    public static HourMinuteTime hourMinuteTime() {
        return new HourMinuteTime(LocalTime.of(11, 0));
    }

    public static PositiveInteger positiveInteger() {
        return new PositiveInteger(BigInteger.ONE);
    }

    public static NonNegativeInteger nonNegativeInteger() {
        return new NonNegativeInteger(BigInteger.ONE);
    }

    public static XsdInteger xsdInteger() {
        return new XsdInteger(BigInteger.TWO);
    }

    public static XsdDateTime xsdDateTime() {
        return new XsdDateTime(LocalDateTime.of(2026, 12, 29, 10, 15), ZoneOffset.UTC);
    }

    public static Id id() {
        return new Id("id1");
    }

    public static Href href() {
        return new Href("party1");
    }

    public static FpMLVersion fpmlVersion() {
        return new FpMLVersion("5-13");
    }

    public static VersionAttributes versionAttributes() {
        return new VersionAttributes(fpmlVersion());
    }

    public static IdentifiedDate identifiedDate() {
        return new IdentifiedDate(LocalDate.of(2026, 12, 29), null);
    }

    public static PartyReference partyReference() {
        return new PartyReference(href());
    }

    public static AccountReference accountReference() {
        return new AccountReference(new Href("account1"));
    }

    public static BusinessCentersReference businessCentersReference() {
        return new BusinessCentersReference(new Href("businessCenters1"));
    }

    public static PricingStructureReference pricingStructureReference() {
        return new PricingStructureReference(new Href("curve1"));
    }

    public static Currency currency() {
        return new Currency(new Scheme("EUR"));
    }

    public static CountryCode countryCode() {
        return new CountryCode(new Token("FR"));
    }

    public static AssetClass assetClass() {
        return new AssetClass(new Scheme("ForeignExchange"));
    }

    public static ProductType productType() {
        return new ProductType(nonEmptyLongScheme());
    }

    public static ProductId productId() {
        return new ProductId(nonEmptyLongScheme(), uri());
    }

    public static PaymentType paymentType() {
        return new PaymentType(new Scheme("Premium"), null);
    }

    public static MimeType mimeType() {
        return new MimeType(new Scheme("text/plain"), null);
    }

    public static RateSourcePage rateSourcePage() {
        return new RateSourcePage(new Scheme("EUR="), null);
    }

    public static RoutingId routingId() {
        return new RoutingId(new Scheme("BNPAFRPP"));
    }

    public static SettlementMethod settlementMethod() {
        return new SettlementMethod(new Scheme("CLS"));
    }

    public static SettlementRateOption settlementRateOption() {
        return new SettlementRateOption(new Scheme("BRL.PTAX/BRL09"));
    }

    public static InformationProvider informationProvider() {
        return new InformationProvider(new Scheme("Reuters"));
    }

    public static OriginatingEvent originatingEvent() {
        return new OriginatingEvent(new Scheme("Trade"));
    }

    public static TerminatingEvent terminatingEvent() {
        return new TerminatingEvent(new Scheme("Netting"));
    }

    public static BusinessCenter businessCenter() {
        return new BusinessCenter(new Scheme("EUTA"));
    }

    public static FxTemplateTerms fxTemplateTerms() {
        return new FxTemplateTerms(new Scheme("EMTA"));
    }

    public static PartyRole partyRole() {
        return new PartyRole(new Scheme("Guarantor"));
    }

    public static PartyRoleType partyRoleType() {
        return new PartyRoleType(new Scheme("AllPositions"));
    }

    public static AccountType accountType() {
        return new AccountType(new Scheme("Client"));
    }

    public static AccountName accountName() {
        return new AccountName(new Scheme("Main account"), null);
    }

    public static AccountId accountId() {
        return new AccountId(nonEmptyScheme(), null);
    }

    public static PartyName partyName() {
        return new PartyName(new Scheme("Bank"), null);
    }

    public static PartyId partyId() {
        return new PartyId(new NonEmptyScheme("549300ABCDEF"), uri());
    }

    public static PersonId personId() {
        return new PersonId(new NonEmptyScheme("jdoe"), null);
    }

    public static IssuerId issuerId() {
        return new IssuerId(new NonEmptyScheme("1031234567"), null);
    }

    public static TradeId tradeId() {
        return new TradeId(new NonEmptyScheme("TRADE-1"), uri(), null);
    }

    public static LinkId linkId() {
        return new LinkId(new NonEmptyScheme("LINK-1"), uri(), null);
    }

    public static OrderId orderId() {
        return new OrderId(new NonEmptyScheme("ORDER-1"), null);
    }

    public static ApprovalId approvalId() {
        return new ApprovalId(new NonEmptyScheme("APPROVAL-1"), null, null);
    }

    public static ApprovalType approvalType() {
        return new ApprovalType(new Scheme("Credit"));
    }

    public static PackageType packageType() {
        return new PackageType(new Scheme("Butterfly"));
    }

    public static TradeCategory tradeCategory() {
        return new TradeCategory(new Scheme("House"));
    }

    public static AllocationReportingStatus allocationReportingStatus() {
        return new AllocationReportingStatus(new Scheme("Unallocated"));
    }

    public static ClearingStatusValue clearingStatusValue() {
        return new ClearingStatusValue(new Scheme("Pending"));
    }

    public static ExecutionVenueType executionVenueType() {
        return new ExecutionVenueType(new Scheme("Venue"));
    }

    public static ReasonCode reasonCode() {
        return new ReasonCode(new Scheme("255"));
    }

    public static Validation validation() {
        return new Validation(new Scheme("rules"), uri());
    }

    public static TimestampTypeScheme timestampTypeScheme() {
        return new TimestampTypeScheme(new Scheme("Received"), null);
    }

    public static CorrelationId correlationId() {
        return new CorrelationId(new NonEmptyScheme("MX123456"), uri());
    }

    public static MessageId messageId() {
        return new MessageId(new NonEmptyScheme("MSG-1"), uri());
    }

    public static MessageAddress messageAddress() {
        return new MessageAddress(new Scheme("BACKOFFICE"), null);
    }

    public static ExecutionDateTime executionDateTime() {
        return new ExecutionDateTime(xsdDateTime(), null);
    }

    public static ProblemLocation problemLocation() {
        return new ProblemLocation(new NormalizedString("/trade"), token());
    }

    public static UnprocessedElementWrapper unprocessedElementWrapper() {
        return new UnprocessedElementWrapper("<trade/>");
    }

    public static AdditionalData additionalData() {
        return new AdditionalData(mimeType(), AdditionalData.Kind.STRING, nonEmptyString(), null, null);
    }

    public static Reason reason() {
        return new Reason(reasonCode(), null, null, null, null);
    }

    public static Money money() {
        return new Money(currency(), new BigDecimal("100"), null);
    }

    public static NonNegativeMoney nonNegativeMoney() {
        return new NonNegativeMoney(currency(), nonNegativeDecimal(), null);
    }

    public static PositiveMoney positiveMoney() {
        return new PositiveMoney(currency(), positiveDecimal(), null);
    }

    public static Period period() {
        return new Period(xsdInteger(), PeriodEnum.values()[0], null);
    }

    public static QuotedCurrencyPair quotedCurrencyPair() {
        return new QuotedCurrencyPair(new Currency(new Scheme("EUR")), new Currency(new Scheme("USD")),
                QuoteBasisEnum.CURRENCY2_PER_CURRENCY1);
    }

    public static StreetAddress streetAddress() {
        return new StreetAddress(List.of(new NonEmptyToken("1 rue de la Paix")));
    }

    public static Address address() {
        return new Address(streetAddress(), new NonEmptyToken("Paris"), null, countryCode(), new NonEmptyToken("75001"));
    }

    public static BusinessCenters businessCenters() {
        return new BusinessCenters(List.of(businessCenter()), null);
    }

    public static BusinessDayAdjustments businessDayAdjustments() {
        return new BusinessDayAdjustments(BusinessDayConventionEnum.NONE, null, null, null);
    }

    public static BusinessCenterTime businessCenterTime() {
        return new BusinessCenterTime(hourMinuteTime(), businessCenter());
    }

    public static AdjustableDate adjustableDate() {
        return new AdjustableDate(identifiedDate(), businessDayAdjustments(), null, null);
    }

    public static AdjustableOrAdjustedDate adjustableOrAdjustedDate() {
        return new AdjustableOrAdjustedDate(identifiedDate(), businessDayAdjustments(), null, null);
    }

    public static RoutingIds routingIds() {
        return new RoutingIds(List.of(routingId()));
    }

    public static RoutingExplicitDetails routingExplicitDetails() {
        return new RoutingExplicitDetails("Bank", null, null, null);
    }

    public static RoutingIdsAndExplicitDetails routingIdsAndExplicitDetails() {
        return new RoutingIdsAndExplicitDetails(List.of(routingIds()), routingExplicitDetails());
    }

    public static Routing routing() {
        return new Routing(routingIds(), null, null);
    }

    public static Beneficiary beneficiary() {
        return new Beneficiary(routing(), null);
    }

    public static CorrespondentInformation correspondentInformation() {
        return new CorrespondentInformation(routing(), null);
    }

    public static IntermediaryInformation intermediaryInformation() {
        return new IntermediaryInformation(routing(), positiveInteger(), null);
    }

    public static SplitSettlement splitSettlement() {
        return new SplitSettlement(money(), null, routing());
    }

    public static SettlementInstruction settlementInstruction() {
        return new SettlementInstruction(null, null, null, null, beneficiary(), null, null);
    }

    public static SettlementInformation settlementInformation() {
        return new SettlementInformation(StandardSettlementStyleEnum.values()[0], null);
    }

    public static InformationSource informationSource() {
        return new InformationSource(informationProvider(), null, null);
    }

    public static FxSpotRateSource fxSpotRateSource() {
        return new FxSpotRateSource(informationSource(), null, null);
    }

    public static FxInformationSource fxInformationSource() {
        return new FxInformationSource(informationProvider(), null, null, null);
    }

    public static FxSettlementRateSource fxSettlementRateSource() {
        return new FxSettlementRateSource(settlementRateOption(), null);
    }

    public static FxFixing fxFixing() {
        return new FxFixing(quotedCurrencyPair(), LocalDate.of(2026, 12, 29), fxSpotRateSource());
    }

    public static FxRateSourceFixing fxRateSourceFixing() {
        return new FxRateSourceFixing(fxSettlementRateSource(), adjustableDate());
    }

    public static FxCashSettlement fxCashSettlement() {
        return new FxCashSettlement(currency(), null, null, List.of(fxFixing()), null, null);
    }

    public static Party party() {
        return new Party(new Id("party1"), List.of(partyId()), null);
    }

    public static Account account() {
        return new Account(new Id("account1"), List.of(accountId()), null, null, partyReference(), null);
    }

    public static OnBehalfOf onBehalfOf() {
        return new OnBehalfOf(partyReference(), null);
    }

    public static RelatedParty relatedParty() {
        return new RelatedParty(partyReference(), null, partyRole(), null);
    }

    public static Payment payment() {
        return new Payment(partyReference(), null, new PartyReference(new Href("party2")), null, nonNegativeMoney(),
                null, null, null, null, null, null, null, null);
    }

    public static CrossRate crossRate() {
        return new CrossRate(currency(), new Currency(new Scheme("JPY")), QuoteBasisEnum.CURRENCY2_PER_CURRENCY1,
                positiveDecimal(), null, null);
    }

    public static ExchangeRate exchangeRate() {
        return new ExchangeRate(quotedCurrencyPair(), positiveDecimal(), null, null, null, null);
    }

    public static FxDisruptionEvent fxDisruptionEvent() {
        return FxDisruptionEvent.priceSourceDisruption();
    }

    public static FxDisruptionFallback fxDisruptionFallback() {
        return FxDisruptionFallback.calculationAgentDetermination();
    }

    public static FxDisruptionEvents fxDisruptionEvents() {
        return new FxDisruptionEvents(List.of(fxDisruptionEvent()));
    }

    public static FxDisruptionFallbacks fxDisruptionFallbacks() {
        return new FxDisruptionFallbacks(List.of(fxDisruptionFallback()));
    }

    public static FxDisruptionProvisions fxDisruptionProvisions() {
        return new FxDisruptionProvisions(fxDisruptionEvents(), fxDisruptionFallbacks(), null);
    }

    public static FxDisruption fxDisruption() {
        return new FxDisruption(currency(), new Currency(new Scheme("BRL")), List.of(fxDisruptionProvisions()));
    }

    public static FxSingleLeg fxSingleLeg() {
        return new FxSingleLeg(null, null, null, null, null, payment(), payment(), null, null, null,
                LocalDate.of(2026, 12, 31), null, null, exchangeRate(), null, null, null);
    }

    public static PartyTradeIdentifier partyTradeIdentifier() {
        return new PartyTradeIdentifier(null, partyReference(), null, List.of(tradeId()), null, null);
    }

    public static PartyTradeInformation partyTradeInformation() {
        return new PartyTradeInformation(partyReference(), null, null, null, null, null, null, null, null);
    }

    public static TradeHeader tradeHeader() {
        return new TradeHeader(List.of(partyTradeIdentifier()), null, identifiedDate(), null);
    }

    public static Trade trade() {
        return new Trade(tradeHeader(), fxSingleLeg(), null, null, null, null, null, null);
    }

    public static VersionedTradeId versionedTradeId() {
        return new VersionedTradeId(tradeId(), nonNegativeInteger(), null);
    }

    public static TradeIdentifier tradeIdentifier() {
        return new TradeIdentifier(partyReference(), null, List.of(tradeId()), null, null);
    }

    public static IssuerTradeId issuerTradeId() {
        return new IssuerTradeId(issuerId(), tradeId());
    }

    public static OrderIdentifier orderIdentifier() {
        return new OrderIdentifier(orderId());
    }

    public static TradeTimestamp tradeTimestamp() {
        return new TradeTimestamp(timestampTypeScheme(), xsdDateTime());
    }

    public static TradeProcessingTimestamps tradeProcessingTimestamps() {
        return new TradeProcessingTimestamps();
    }

    public static PackageInformation packageInformation() {
        return new PackageInformation();
    }

    public static PackageHeader packageHeader() {
        return new PackageHeader(null, null, null, null, null, null);
    }

    public static Approval approval() {
        return new Approval(approvalType(), normalizedString(), null, null, null, null);
    }

    public static Approvals approvals() {
        return new Approvals(List.of(approval()));
    }

    public static TradeReferenceInformation tradeReferenceInformation() {
        return new TradeReferenceInformation(null, null, List.of(partyTradeIdentifier()), null, null, null);
    }

    public static RequestMessageHeader requestMessageHeader() {
        return new RequestMessageHeader(messageId(), messageAddress(), null, null, xsdDateTime(), null);
    }

    public static ResponseMessageHeader responseMessageHeader() {
        return new ResponseMessageHeader(messageId(), messageId(), messageAddress(), null, null, xsdDateTime(), null);
    }

    public static ExceptionMessageHeader exceptionMessageHeader() {
        return new ExceptionMessageHeader(messageId(), null, messageAddress(), null, null, xsdDateTime(), null);
    }

    public static DealtCurrencyEnum dealtCurrencyEnum() {
        return DealtCurrencyEnum.values()[0];
    }

    public static FxTenorPeriodEnum fxTenorPeriodEnum() {
        return FxTenorPeriodEnum.values()[0];
    }
}
