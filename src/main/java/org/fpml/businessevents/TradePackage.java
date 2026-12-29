package org.fpml.businessevents;

import org.fpml.doc.Approvals;
import org.fpml.doc.Trade;
import org.fpml.doc.TradeIdentifier;

import java.util.List;

/**
 * <pre>{@code
 * <xsd:complexType name="TradePackage">
 *   <xsd:sequence>
 *     <xsd:element name="packageHeader" type="PackageHeader" minOccurs="0"/>
 *     <xsd:choice>
 *       <xsd:element name="trade" type="Trade" maxOccurs="unbounded"/>
 *       <xsd:group ref="TradeReferenceInformation.model" maxOccurs="unbounded"/>
 *       <xsd:element name="tradeIdentifier" type="TradeIdentifier" maxOccurs="unbounded"/>
 *     </xsd:choice>
 *     <xsd:element name="approvals" type="Approvals" minOccurs="0"/>
 *   </xsd:sequence>
 * </xsd:complexType>
 * }</pre>
 * A bundle of trades collected together into a single unit for reporting.
 */
public final class TradePackage {

    private static final String CHOICE_MESSAGE =
            "exactly one of trades, tradeReferenceInformations or tradeIdentifiers is required";

    private PackageHeader packageHeader;
    private List<Trade> trades;
    private List<TradeReferenceInformation> tradeReferenceInformations;
    private List<TradeIdentifier> tradeIdentifiers;
    private Approvals approvals;

    public TradePackage(
            PackageHeader packageHeader,
            List<Trade> trades,
            List<TradeReferenceInformation> tradeReferenceInformations,
            List<TradeIdentifier> tradeIdentifiers,
            Approvals approvals) {
        List<Trade> t = copy(trades);
        List<TradeReferenceInformation> r = copy(tradeReferenceInformations);
        List<TradeIdentifier> i = copy(tradeIdentifiers);
        requireExactlyOne(t, r, i);
        this.packageHeader = packageHeader;
        this.trades = t;
        this.tradeReferenceInformations = r;
        this.tradeIdentifiers = i;
        this.approvals = approvals;
    }

    private static <T> List<T> copy(List<T> list) {
        return list == null ? List.of() : List.copyOf(list);
    }

    private static void requireExactlyOne(List<?> trades, List<?> references, List<?> identifiers) {
        int branches = (trades.isEmpty() ? 0 : 1) + (references.isEmpty() ? 0 : 1) + (identifiers.isEmpty() ? 0 : 1);
        if (branches != 1) {
            throw new IllegalArgumentException(CHOICE_MESSAGE);
        }
    }

    public PackageHeader getPackageHeader() {
        return packageHeader;
    }

    public void setPackageHeader(PackageHeader v) {
        this.packageHeader = v;
    }

    public List<Trade> getTrades() {
        return trades;
    }

    public void setTrades(List<Trade> v) {
        List<Trade> t = copy(v);
        requireExactlyOne(t, tradeReferenceInformations, tradeIdentifiers);
        this.trades = t;
    }

    public List<TradeReferenceInformation> getTradeReferenceInformations() {
        return tradeReferenceInformations;
    }

    public void setTradeReferenceInformations(List<TradeReferenceInformation> v) {
        List<TradeReferenceInformation> r = copy(v);
        requireExactlyOne(trades, r, tradeIdentifiers);
        this.tradeReferenceInformations = r;
    }

    public List<TradeIdentifier> getTradeIdentifiers() {
        return tradeIdentifiers;
    }

    public void setTradeIdentifiers(List<TradeIdentifier> v) {
        List<TradeIdentifier> i = copy(v);
        requireExactlyOne(trades, tradeReferenceInformations, i);
        this.tradeIdentifiers = i;
    }

    public Approvals getApprovals() {
        return approvals;
    }

    public void setApprovals(Approvals v) {
        this.approvals = v;
    }
}