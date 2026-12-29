package org.fpml.fx;

import org.fpml.enums.DealtCurrencyEnum;
import org.fpml.enums.FxTenorPeriodEnum;
import org.fpml.shared.AssetClass;
import org.fpml.shared.FxCashSettlement;
import org.fpml.shared.Payment;
import org.fpml.shared.Period;
import org.fpml.shared.ProductId;
import org.fpml.shared.ProductType;
import org.fpml.xsd.Id;

import java.time.LocalDate;
import java.util.List;

/**
 * FpML complexType {@code FxSingleLeg} (fpml-fx): a simple FX spot or forward transaction.
 * <pre>
 * primaryAssetClass?, secondaryAssetClass*, productType*, productId*, assetClass*,   -- Product.model
 * exchangedCurrency1, exchangedCurrency2, dealtCurrency?,
 * (tenorName | tenorPeriod)?,
 * (valueDate | (currency1ValueDate, currency2ValueDate)),
 * exchangeRate, nonDeliverableSettlement?, disruption*
 * </pre>
 * Attribute {@code id}. The abstract base type {@code Product} has no class of its own.
 */
public final class FxSingleLeg {

    private AssetClass primaryAssetClass;
    private List<AssetClass> secondaryAssetClasses;
    private List<ProductType> productTypes;
    private List<ProductId> productIds;
    private List<AssetClass> assetClasses;
    private Payment exchangedCurrency1;
    private Payment exchangedCurrency2;
    private DealtCurrencyEnum dealtCurrency;
    private FxTenorPeriodEnum tenorName;
    private Period tenorPeriod;
    private LocalDate valueDate;
    private LocalDate currency1ValueDate;
    private LocalDate currency2ValueDate;
    private ExchangeRate exchangeRate;
    private FxCashSettlement nonDeliverableSettlement;
    private List<FxDisruption> disruptions;
    private Id id;

    public FxSingleLeg(
            AssetClass primaryAssetClass,
            List<AssetClass> secondaryAssetClasses,
            List<ProductType> productTypes,
            List<ProductId> productIds,
            List<AssetClass> assetClasses,
            Payment exchangedCurrency1,
            Payment exchangedCurrency2,
            DealtCurrencyEnum dealtCurrency,
            FxTenorPeriodEnum tenorName,
            Period tenorPeriod,
            LocalDate valueDate,
            LocalDate currency1ValueDate,
            LocalDate currency2ValueDate,
            ExchangeRate exchangeRate,
            FxCashSettlement nonDeliverableSettlement,
            List<FxDisruption> disruptions,
            Id id) {
        secondaryAssetClasses = secondaryAssetClasses == null ? List.of() : secondaryAssetClasses;
        productTypes = productTypes == null ? List.of() : productTypes;
        productIds = productIds == null ? List.of() : productIds;
        assetClasses = assetClasses == null ? List.of() : assetClasses;
        disruptions = disruptions == null ? List.of() : disruptions;
        if (exchangedCurrency1 == null) {
            throw new IllegalArgumentException("exchangedCurrency1 is required");
        }
        if (exchangedCurrency2 == null) {
            throw new IllegalArgumentException("exchangedCurrency2 is required");
        }
        if (exchangeRate == null) {
            throw new IllegalArgumentException("exchangeRate is required");
        }
        if (tenorName != null && tenorPeriod != null) {
            throw new IllegalArgumentException("tenorName and tenorPeriod are mutually exclusive");
        }
        boolean split = currency1ValueDate != null || currency2ValueDate != null;
        if (valueDate != null && split) {
            throw new IllegalArgumentException("valueDate and currency1ValueDate/currency2ValueDate are mutually exclusive");
        }
        if (valueDate == null && (currency1ValueDate == null || currency2ValueDate == null)) {
            throw new IllegalArgumentException("valueDate, or both currency1ValueDate and currency2ValueDate, are required");
        }
        this.primaryAssetClass = primaryAssetClass;
        this.secondaryAssetClasses = List.copyOf(secondaryAssetClasses);
        this.productTypes = List.copyOf(productTypes);
        this.productIds = List.copyOf(productIds);
        this.assetClasses = List.copyOf(assetClasses);
        this.exchangedCurrency1 = exchangedCurrency1;
        this.exchangedCurrency2 = exchangedCurrency2;
        this.dealtCurrency = dealtCurrency;
        this.tenorName = tenorName;
        this.tenorPeriod = tenorPeriod;
        this.valueDate = valueDate;
        this.currency1ValueDate = currency1ValueDate;
        this.currency2ValueDate = currency2ValueDate;
        this.exchangeRate = exchangeRate;
        this.nonDeliverableSettlement = nonDeliverableSettlement;
        this.disruptions = List.copyOf(disruptions);
        this.id = id;
    }

    public AssetClass getPrimaryAssetClass() { return primaryAssetClass; }

    public List<AssetClass> getSecondaryAssetClasses() { return secondaryAssetClasses; }

    public List<ProductType> getProductTypes() { return productTypes; }

    public List<ProductId> getProductIds() { return productIds; }

    public List<AssetClass> getAssetClasses() { return assetClasses; }

    public Payment getExchangedCurrency1() { return exchangedCurrency1; }

    public Payment getExchangedCurrency2() { return exchangedCurrency2; }

    public DealtCurrencyEnum getDealtCurrency() { return dealtCurrency; }

    public FxTenorPeriodEnum getTenorName() { return tenorName; }

    public Period getTenorPeriod() { return tenorPeriod; }

    public LocalDate getValueDate() { return valueDate; }

    public LocalDate getCurrency1ValueDate() { return currency1ValueDate; }

    public LocalDate getCurrency2ValueDate() { return currency2ValueDate; }

    public ExchangeRate getExchangeRate() { return exchangeRate; }

    public FxCashSettlement getNonDeliverableSettlement() { return nonDeliverableSettlement; }

    public List<FxDisruption> getDisruptions() { return disruptions; }

    public Id getId() { return id; }

    public void setPrimaryAssetClass(AssetClass v) {
        this.primaryAssetClass = v;
    }

    public void setSecondaryAssetClasses(List<AssetClass> v) {
        this.secondaryAssetClasses = v == null ? List.of() : List.copyOf(v);
    }

    public void setProductTypes(List<ProductType> v) {
        this.productTypes = v == null ? List.of() : List.copyOf(v);
    }

    public void setProductIds(List<ProductId> v) {
        this.productIds = v == null ? List.of() : List.copyOf(v);
    }

    public void setAssetClasses(List<AssetClass> v) {
        this.assetClasses = v == null ? List.of() : List.copyOf(v);
    }

    public void setExchangedCurrency1(Payment v) {
        if (v == null) {
            throw new IllegalArgumentException("exchangedCurrency1 is required");
        }
        this.exchangedCurrency1 = v;
    }

    public void setExchangedCurrency2(Payment v) {
        if (v == null) {
            throw new IllegalArgumentException("exchangedCurrency2 is required");
        }
        this.exchangedCurrency2 = v;
    }

    public void setDealtCurrency(DealtCurrencyEnum v) {
        this.dealtCurrency = v;
    }

    public void setTenorName(FxTenorPeriodEnum v) {
        this.tenorName = v;
    }

    public void setTenorPeriod(Period v) {
        this.tenorPeriod = v;
    }

    public void setValueDate(LocalDate v) {
        this.valueDate = v;
    }

    public void setCurrency1ValueDate(LocalDate v) {
        this.currency1ValueDate = v;
    }

    public void setCurrency2ValueDate(LocalDate v) {
        this.currency2ValueDate = v;
    }

    public void setExchangeRate(ExchangeRate v) {
        if (v == null) {
            throw new IllegalArgumentException("exchangeRate is required");
        }
        this.exchangeRate = v;
    }

    public void setNonDeliverableSettlement(FxCashSettlement v) {
        this.nonDeliverableSettlement = v;
    }

    public void setDisruptions(List<FxDisruption> v) {
        this.disruptions = v == null ? List.of() : List.copyOf(v);
    }

    public void setId(Id v) {
        this.id = v;
    }
}
