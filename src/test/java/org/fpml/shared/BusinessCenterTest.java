package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BusinessCenterTest {

    @Test
    void shouldKeepEveryElement() {
        Scheme value = SampleValues.scheme();
        NonEmptyURI businessCenterScheme = SampleValues.uri();
        Id id = SampleValues.id();

        BusinessCenter businessCenter = new BusinessCenter(value, businessCenterScheme, id);

        assertThat(businessCenter.getBusinessCenter()).isSameAs(value);
        assertThat(businessCenter.getBusinessCenterScheme()).isSameAs(businessCenterScheme);
        assertThat(businessCenter.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        BusinessCenter businessCenter = new BusinessCenter(SampleValues.scheme(), null, null);

        assertThat(businessCenter.getBusinessCenterScheme()).isNull();
        assertThat(businessCenter.getId()).isNull();
    }

    @Test
    void shouldRejectANullBusinessCenter() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new BusinessCenter(null, SampleValues.uri(), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("businessCenter value must not be null");
    }

    @Test
    void shouldReplaceEveryElement() {
        BusinessCenter businessCenter = new BusinessCenter(SampleValues.scheme(), SampleValues.uri(), SampleValues.id());
        Scheme newValue = SampleValues.scheme();
        NonEmptyURI newBusinessCenterScheme = SampleValues.uri();
        Id newId = SampleValues.id();

        businessCenter.setBusinessCenter(newValue);
        assertThat(businessCenter.getBusinessCenter()).isSameAs(newValue);
        businessCenter.setBusinessCenterScheme(newBusinessCenterScheme);
        assertThat(businessCenter.getBusinessCenterScheme()).isSameAs(newBusinessCenterScheme);
        businessCenter.setId(newId);
        assertThat(businessCenter.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullBusinessCenterInTheSetterAndKeepThePreviousOne() {
        BusinessCenter businessCenter = new BusinessCenter(SampleValues.scheme(), SampleValues.uri(), SampleValues.id());
        Scheme before = businessCenter.getBusinessCenter();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> businessCenter.setBusinessCenter(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("businessCenter value must not be null");
        assertThat(businessCenter.getBusinessCenter()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheBusinessCenterScheme() {
        BusinessCenter businessCenter = new BusinessCenter(SampleValues.scheme(), SampleValues.uri(), SampleValues.id());

        businessCenter.setBusinessCenterScheme(null);

        assertThat(businessCenter.getBusinessCenterScheme()).isNull();
    }

    @Test
    void shouldRemoveTheId() {
        BusinessCenter businessCenter = new BusinessCenter(SampleValues.scheme(), SampleValues.uri(), SampleValues.id());

        businessCenter.setId(null);

        assertThat(businessCenter.getId()).isNull();
    }

    @Test
    void shouldUseTheDefaultSchemeWhenNoneIsGiven() {
        BusinessCenter businessCenter = new BusinessCenter(SampleValues.scheme());

        assertThat(businessCenter.getId()).isNull();
        assertThat(businessCenter.getBusinessCenterScheme().getNonEmptyURI()).isEqualTo(URI.create("http://www.fpml.org/coding-scheme/business-center"));
    }

    @Test
    void shouldRejectANullBusinessCenterWithTheShortConstructor() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new BusinessCenter(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("businessCenter value must not be null");
    }
}
