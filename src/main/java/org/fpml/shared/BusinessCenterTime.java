package org.fpml.shared;

/**
 * FpML complexType {@code BusinessCenterTime} (fpml-shared): {@code hourMinuteTime, businessCenter}.
 * E.g. 14:15:00 in EUTA.
 */
public final class BusinessCenterTime {

    private HourMinuteTime hourMinuteTime;
    private BusinessCenter businessCenter;

    public BusinessCenterTime(HourMinuteTime hourMinuteTime, BusinessCenter businessCenter) {
        if (hourMinuteTime == null) {
            throw new IllegalArgumentException("hourMinuteTime is required");
        }
        if (businessCenter == null) {
            throw new IllegalArgumentException("businessCenter is required");
        }
        this.hourMinuteTime = hourMinuteTime;
        this.businessCenter = businessCenter;
    }

    public HourMinuteTime getHourMinuteTime() { return hourMinuteTime; }
    public BusinessCenter getBusinessCenter() { return businessCenter; }

    public void setHourMinuteTime(HourMinuteTime v) {
        if (v == null) {
            throw new IllegalArgumentException("hourMinuteTime is required");
        }
        this.hourMinuteTime = v;
    }

    public void setBusinessCenter(BusinessCenter v) {
        if (v == null) {
            throw new IllegalArgumentException("businessCenter is required");
        }
        this.businessCenter = v;
    }
}
