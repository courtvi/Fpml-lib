package org.fpml.doc;

import org.fpml.enums.QuoteBasisEnum;
import org.fpml.fx.ExchangeRate;
import org.fpml.fx.FxSingleLeg;
import org.fpml.shared.Currency;
import org.fpml.shared.IdentifiedDate;
import org.fpml.shared.NonEmptyScheme;
import org.fpml.shared.NonEmptyURI;
import org.fpml.shared.NonNegativeDecimal;
import org.fpml.shared.NonNegativeMoney;
import org.fpml.shared.PartyReference;
import org.fpml.shared.Payment;
import org.fpml.shared.PositiveDecimal;
import org.fpml.shared.QuotedCurrencyPair;
import org.fpml.shared.Scheme;
import org.fpml.shared.TradeId;
import org.fpml.xsd.Href;

import java.math.BigDecimal;
import java.net.URI;
import java.time.LocalDate;
import java.util.List;

public final class SampleTrades  {

    private static final NonEmptyURI ISO_4217 =
            new NonEmptyURI(URI.create("http://www.fpml.org/coding-scheme/external/iso4217"));

    private SampleTrades() {
    }

    public static Trade trade() {
        return new Trade(tradeHeader(), fxSingleLeg(), null, null, null, null, null, null);
    }

    public static PartyTradeIdentifier partyTradeIdentifier() {
        TradeId tradeId = new TradeId(new NonEmptyScheme("TRADE-1"), new NonEmptyURI(URI.create("http://www.example.com/trade-id")), null);
        return new PartyTradeIdentifier(null, party("party1"), null, List.of(tradeId), null, null);
    }

    private static TradeHeader tradeHeader() {
        return new TradeHeader(List.of(partyTradeIdentifier()), null,
                new IdentifiedDate(LocalDate.of(2026, 12, 29), null), null);
    }

    private static FxSingleLeg fxSingleLeg() {
        Payment eur = payment("party1", "party2", "EUR", "1000000");
        Payment usd = payment("party2", "party1", "USD", "1085000");
        ExchangeRate rate = new ExchangeRate(
                new QuotedCurrencyPair(currency("EUR"), currency("USD"), QuoteBasisEnum.CURRENCY2_PER_CURRENCY1),
                new PositiveDecimal(new BigDecimal("1.085")), null, null, null, null);
        return new FxSingleLeg(null, null, null, null, null, eur, usd, null, null, null,
                LocalDate.of(2026, 12, 31), null, null, rate, null, null, null);
    }

    private static Payment payment(String payer, String receiver, String currency, String amount) {
        NonNegativeMoney money = new NonNegativeMoney(currency(currency), new NonNegativeDecimal(new BigDecimal(amount)), null);
        return new Payment(party(payer), null, party(receiver), null, money, null, null, null, null, null, null, null, null);
    }

    private static Currency currency(String code) {
        return new Currency(new Scheme(code));
    }

    private static PartyReference party(String href) {
        return new PartyReference(new Href(href));
    }
}