package org.fpml.shared;

import org.fpml.SampleValues;
import org.fpml.enums.BusinessDayConventionEnum;
import org.fpml.xsd.Id;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BusinessDayAdjustmentsTest {

    @Test
    void shouldKeepEveryElement() {
        BusinessDayConventionEnum businessDayConvention = BusinessDayConventionEnum.FOLLOWING;
        BusinessCenters businessCenters = SampleValues.businessCenters();
        Id id = SampleValues.id();

        BusinessDayAdjustments businessDayAdjustments = new BusinessDayAdjustments(businessDayConvention, null, businessCenters, id);

        assertThat(businessDayAdjustments.getBusinessDayConvention()).isSameAs(businessDayConvention);
        assertThat(businessDayAdjustments.getBusinessCenters()).isSameAs(businessCenters);
        assertThat(businessDayAdjustments.getId()).isSameAs(id);
    }

    @Test
    void shouldAcceptTheMinimalContent() {
        BusinessDayAdjustments businessDayAdjustments = new BusinessDayAdjustments(BusinessDayConventionEnum.FOLLOWING, null, null, null);

        assertThat(businessDayAdjustments.getBusinessCentersReference()).isNull();
        assertThat(businessDayAdjustments.getBusinessCenters()).isNull();
        assertThat(businessDayAdjustments.getId()).isNull();
    }

    @Test
    void shouldRejectANullBusinessDayConvention() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new BusinessDayAdjustments(null, null, SampleValues.businessCenters(), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("businessDayConvention is required");
    }

    @Test
    void shouldRejectBusinessCentersReferenceWithTheOtherChoice() {
        assertThatThrownBy(() -> new BusinessDayAdjustments(BusinessDayConventionEnum.FOLLOWING, SampleValues.businessCentersReference(), SampleValues.businessCenters(), SampleValues.id()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("businessCentersReference and businessCenters are mutually exclusive");
    }

    @Test
    void shouldReplaceEveryElement() {
        BusinessDayAdjustments businessDayAdjustments = new BusinessDayAdjustments(BusinessDayConventionEnum.FOLLOWING, null, SampleValues.businessCenters(), SampleValues.id());
        BusinessDayConventionEnum newBusinessDayConvention = BusinessDayConventionEnum.FRN;
        BusinessCenters newBusinessCenters = SampleValues.businessCenters();
        Id newId = SampleValues.id();

        businessDayAdjustments.setBusinessDayConvention(newBusinessDayConvention);
        assertThat(businessDayAdjustments.getBusinessDayConvention()).isSameAs(newBusinessDayConvention);
        businessDayAdjustments.setBusinessCenters(newBusinessCenters);
        assertThat(businessDayAdjustments.getBusinessCenters()).isSameAs(newBusinessCenters);
        businessDayAdjustments.setId(newId);
        assertThat(businessDayAdjustments.getId()).isSameAs(newId);
    }

    @Test
    void shouldRejectANullBusinessDayConventionInTheSetterAndKeepThePreviousOne() {
        BusinessDayAdjustments businessDayAdjustments = new BusinessDayAdjustments(BusinessDayConventionEnum.FOLLOWING, null, SampleValues.businessCenters(), SampleValues.id());
        BusinessDayConventionEnum before = businessDayAdjustments.getBusinessDayConvention();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> businessDayAdjustments.setBusinessDayConvention(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("businessDayConvention is required");
        assertThat(businessDayAdjustments.getBusinessDayConvention()).isSameAs(before);
    }

    @Test
    void shouldRemoveTheBusinessCenters() {
        BusinessDayAdjustments businessDayAdjustments = new BusinessDayAdjustments(BusinessDayConventionEnum.FOLLOWING, null, SampleValues.businessCenters(), SampleValues.id());

        businessDayAdjustments.setBusinessCenters(null);

        assertThat(businessDayAdjustments.getBusinessCenters()).isNull();
    }

    @Test
    void shouldRemoveTheId() {
        BusinessDayAdjustments businessDayAdjustments = new BusinessDayAdjustments(BusinessDayConventionEnum.FOLLOWING, null, SampleValues.businessCenters(), SampleValues.id());

        businessDayAdjustments.setId(null);

        assertThat(businessDayAdjustments.getId()).isNull();
    }
}
