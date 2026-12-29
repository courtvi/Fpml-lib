package org.fpml.doc;

import org.fpml.shared.AccountReference;
import org.fpml.shared.PartyReference;

/**
 * FpML complexType {@code PartyTradeInformation} (fpml-doc), subset:
 * <pre>
 * partyReference, accountReference?, isAccountingHedge?, executionDateTime?,
 * intentToClear?, nonStandardTerms?, offMarketPrice?, compressedTrade?, isDisputed?
 * </pre>
 * Not supported (mostly regulatory reporting): relatedParty, reportingRole, unit, relatedBusinessUnit,
 * relatedPerson, algorithm, category, trader, timestamps, allocation/clearing status, collateral portfolios,
 * reportingRegime, end-user exception, pricingContext, block trade, execution/venue type,
 * verification/confirmation method, transaction classification.
 */
public final class PartyTradeInformation {

    private PartyReference partyReference;
    private AccountReference accountReference;
    private Boolean isAccountingHedge;
    private ExecutionDateTime executionDateTime;
    private Boolean intentToClear;
    private Boolean nonStandardTerms;
    private Boolean offMarketPrice;
    private Boolean compressedTrade;
    private Boolean isDisputed;

    public PartyTradeInformation(
            PartyReference partyReference,
            AccountReference accountReference,
            Boolean isAccountingHedge,
            ExecutionDateTime executionDateTime,
            Boolean intentToClear,
            Boolean nonStandardTerms,
            Boolean offMarketPrice,
            Boolean compressedTrade,
            Boolean isDisputed) {
        if (partyReference == null) {
            throw new IllegalArgumentException("partyReference is required");
        }
        this.partyReference = partyReference;
        this.accountReference = accountReference;
        this.isAccountingHedge = isAccountingHedge;
        this.executionDateTime = executionDateTime;
        this.intentToClear = intentToClear;
        this.nonStandardTerms = nonStandardTerms;
        this.offMarketPrice = offMarketPrice;
        this.compressedTrade = compressedTrade;
        this.isDisputed = isDisputed;
    }

    public PartyReference getPartyReference() { return partyReference; }

    public AccountReference getAccountReference() { return accountReference; }

    public Boolean getIsAccountingHedge() { return isAccountingHedge; }

    public ExecutionDateTime getExecutionDateTime() { return executionDateTime; }

    public Boolean getIntentToClear() { return intentToClear; }

    public Boolean getNonStandardTerms() { return nonStandardTerms; }

    public Boolean getOffMarketPrice() { return offMarketPrice; }

    public Boolean getCompressedTrade() { return compressedTrade; }

    public Boolean getIsDisputed() { return isDisputed; }

    public void setPartyReference(PartyReference v) {
        if (v == null) {
            throw new IllegalArgumentException("partyReference is required");
        }
        this.partyReference = v;
    }

    public void setAccountReference(AccountReference v) {
        this.accountReference = v;
    }

    public void setIsAccountingHedge(Boolean v) {
        this.isAccountingHedge = v;
    }

    public void setExecutionDateTime(ExecutionDateTime v) {
        this.executionDateTime = v;
    }

    public void setIntentToClear(Boolean v) {
        this.intentToClear = v;
    }

    public void setNonStandardTerms(Boolean v) {
        this.nonStandardTerms = v;
    }

    public void setOffMarketPrice(Boolean v) {
        this.offMarketPrice = v;
    }

    public void setCompressedTrade(Boolean v) {
        this.compressedTrade = v;
    }

    public void setIsDisputed(Boolean v) {
        this.isDisputed = v;
    }

}
