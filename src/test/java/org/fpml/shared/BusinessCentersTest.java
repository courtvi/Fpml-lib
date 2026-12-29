package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BusinessCentersTest {

    @Test
    void shouldKeepEveryElement() {
        List<BusinessCenter> businessCenters = List.of(SampleValues.businessCenter());
        Id id = SampleValues.id();

        BusinessCenters theBusinessCenters = new BusinessCenters(businessCenters, id);

        assertThat(theBusinessCenters.getBusinessCenters()).containsExactlyElementsOf(businessCenters);
        assertThat(theBusinessCenters.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        BusinessCenters theBusinessCenters = new BusinessCenters(List.of(SampleValues.businessCenter()), null);

        assertThat(theBusinessCenters.getId()).isNull();
    }

    @Test
    void shouldRejectANullBusinessCenters() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new BusinessCenters(null, SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one businessCenter is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        BusinessCenters theBusinessCenters = new BusinessCenters(List.of(SampleValues.businessCenter()), SampleValues.id());
        List<BusinessCenter> newBusinessCenters = List.of(SampleValues.businessCenter());
        Id newId = SampleValues.id();

        theBusinessCenters.setBusinessCenters(newBusinessCenters);
        assertThat(theBusinessCenters.getBusinessCenters()).containsExactlyElementsOf(newBusinessCenters);
        theBusinessCenters.setId(newId);
        assertThat(theBusinessCenters.getId()).isSameAs(newId);
    }

    @Test
    void shouldRemoveTheBusinessCenters() {
        BusinessCenters theBusinessCenters = new BusinessCenters(List.of(SampleValues.businessCenter()), SampleValues.id());

        theBusinessCenters.setBusinessCenters(null);

        assertThat(theBusinessCenters.getBusinessCenters()).isEmpty();
    }

    @Test
    void shouldRemoveTheId() {
        BusinessCenters theBusinessCenters = new BusinessCenters(List.of(SampleValues.businessCenter()), SampleValues.id());

        theBusinessCenters.setId(null);

        assertThat(theBusinessCenters.getId()).isNull();
    }

    @Test
    void shouldCopyTheBusinessCenters() {
        List<BusinessCenter> source = new ArrayList<>(List.of(SampleValues.businessCenter()));
        BusinessCenters theBusinessCenters = new BusinessCenters(source, SampleValues.id());
        source.add(SampleValues.businessCenter());

        assertThat(theBusinessCenters.getBusinessCenters()).hasSize(1);
        assertThatThrownBy(() -> theBusinessCenters.getBusinessCenters().add(SampleValues.businessCenter()))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
