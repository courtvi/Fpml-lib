package org.fpml.shared;

import org.fpml.SampleValues;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BusinessCenterTimeTest {

    @Test
    void shouldKeepEveryElement() {
        HourMinuteTime hourMinuteTime = SampleValues.hourMinuteTime();
        BusinessCenter businessCenter = SampleValues.businessCenter();

        BusinessCenterTime businessCenterTime = new BusinessCenterTime(hourMinuteTime, businessCenter);

        assertThat(businessCenterTime.getHourMinuteTime()).isSameAs(hourMinuteTime);
        assertThat(businessCenterTime.getBusinessCenter()).isSameAs(businessCenter);
    }

    @Test
    void shouldRejectANullHourMinuteTime() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new BusinessCenterTime(null, SampleValues.businessCenter()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("hourMinuteTime is required");
    }

    @Test
    void shouldRejectANullBusinessCenter() {
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> new BusinessCenterTime(SampleValues.hourMinuteTime(), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("businessCenter is required");
    }

    @Test
    void shouldReplaceEveryElement() {
        BusinessCenterTime businessCenterTime = new BusinessCenterTime(SampleValues.hourMinuteTime(), SampleValues.businessCenter());
        HourMinuteTime newHourMinuteTime = SampleValues.hourMinuteTime();
        BusinessCenter newBusinessCenter = SampleValues.businessCenter();

        businessCenterTime.setHourMinuteTime(newHourMinuteTime);
        assertThat(businessCenterTime.getHourMinuteTime()).isSameAs(newHourMinuteTime);
        businessCenterTime.setBusinessCenter(newBusinessCenter);
        assertThat(businessCenterTime.getBusinessCenter()).isSameAs(newBusinessCenter);
    }

    @Test
    void shouldRejectANullHourMinuteTimeInTheSetterAndKeepThePreviousOne() {
        BusinessCenterTime businessCenterTime = new BusinessCenterTime(SampleValues.hourMinuteTime(), SampleValues.businessCenter());
        HourMinuteTime before = businessCenterTime.getHourMinuteTime();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> businessCenterTime.setHourMinuteTime(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("hourMinuteTime is required");
        assertThat(businessCenterTime.getHourMinuteTime()).isSameAs(before);
    }

    @Test
    void shouldRejectANullBusinessCenterInTheSetterAndKeepThePreviousOne() {
        BusinessCenterTime businessCenterTime = new BusinessCenterTime(SampleValues.hourMinuteTime(), SampleValues.businessCenter());
        BusinessCenter before = businessCenterTime.getBusinessCenter();
        //noinspection DataFlowIssue
        assertThatThrownBy(() -> businessCenterTime.setBusinessCenter(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("businessCenter is required");
        assertThat(businessCenterTime.getBusinessCenter()).isSameAs(before);
    }
}
