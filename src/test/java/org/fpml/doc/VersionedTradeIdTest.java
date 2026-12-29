package org.fpml.doc;

import org.fpml.SampleValues;
import org.fpml.shared.IdentifiedDate;
import org.fpml.shared.TradeId;
import org.fpml.xsd.NonNegativeInteger;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class VersionedTradeIdTest {

    @Test
    void shouldKeepEveryElement() {
        TradeId tradeId = SampleValues.tradeId();
        NonNegativeInteger version = SampleValues.nonNegativeInteger();
        IdentifiedDate effectiveDate = SampleValues.identifiedDate();

        VersionedTradeId versionedTradeId = new VersionedTradeId(tradeId, version, effectiveDate);

        assertThat(versionedTradeId.getTradeId()).isSameAs(tradeId);
        assertThat(versionedTradeId.getVersion()).isSameAs(version);
        assertThat(versionedTradeId.getEffectiveDate()).isSameAs(effectiveDate);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        VersionedTradeId versionedTradeId = new VersionedTradeId(SampleValues.tradeId(), SampleValues.nonNegativeInteger(), null);

        assertThat(versionedTradeId.getEffectiveDate()).isNull();
    }

    @Test
    void shouldRejectANullTradeId() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new VersionedTradeId(null, SampleValues.nonNegativeInteger(), SampleValues.identifiedDate()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeId is required");
    }

    @Test
    void shouldRejectANullVersion() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new VersionedTradeId(SampleValues.tradeId(), null, SampleValues.identifiedDate()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("version is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        VersionedTradeId versionedTradeId = new VersionedTradeId(SampleValues.tradeId(), SampleValues.nonNegativeInteger(), SampleValues.identifiedDate());
        TradeId newTradeId = SampleValues.tradeId();
        NonNegativeInteger newVersion = SampleValues.nonNegativeInteger();
        IdentifiedDate newEffectiveDate = SampleValues.identifiedDate();

        versionedTradeId.setTradeId(newTradeId);
        assertThat(versionedTradeId.getTradeId()).isSameAs(newTradeId);
        versionedTradeId.setVersion(newVersion);
        assertThat(versionedTradeId.getVersion()).isSameAs(newVersion);
        versionedTradeId.setEffectiveDate(newEffectiveDate);
        assertThat(versionedTradeId.getEffectiveDate()).isSameAs(newEffectiveDate);
    }

    @Test
    void shouldRejectANullTradeIdInTheSetterAndKeepThePreviousOne() {
        VersionedTradeId versionedTradeId = new VersionedTradeId(SampleValues.tradeId(), SampleValues.nonNegativeInteger(), SampleValues.identifiedDate());
        TradeId before = versionedTradeId.getTradeId();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> versionedTradeId.setTradeId(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("tradeId is required");
        assertThat(versionedTradeId.getTradeId()).isSameAs(before);
    }

    @Test
    void shouldRejectANullVersionInTheSetterAndKeepThePreviousOne() {
        VersionedTradeId versionedTradeId = new VersionedTradeId(SampleValues.tradeId(), SampleValues.nonNegativeInteger(), SampleValues.identifiedDate());
        NonNegativeInteger before = versionedTradeId.getVersion();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> versionedTradeId.setVersion(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("version is required");
        assertThat(versionedTradeId.getVersion()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheEffectiveDate() {
        VersionedTradeId versionedTradeId = new VersionedTradeId(SampleValues.tradeId(), SampleValues.nonNegativeInteger(), SampleValues.identifiedDate());

        versionedTradeId.setEffectiveDate(null);

        assertThat(versionedTradeId.getEffectiveDate()).isNull();
    }
}
