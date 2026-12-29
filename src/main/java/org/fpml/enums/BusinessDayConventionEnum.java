package org.fpml.enums;

/**
 * FpML simpleType {@code BusinessDayConventionEnum} (fpml-enum): how a date falling on a non-business day is adjusted.
 */
public enum BusinessDayConventionEnum {

    /** The non-business date will be adjusted to the first following day that is a business day */
    FOLLOWING,
    /** Per 2000 ISDA Definitions, Section 4.11. FRN Convention; Eurodollar Convention. */
    FRN,
    /** The non-business date will be adjusted to the first following day that is a business day unless that day
     *  falls in the next calendar month, in which case that date will be the first preceding day that is a business day. */
    MODFOLLOWING,
    /** The non-business day will be adjusted to the first preceding day that is a business day. */
    PRECEDING,
    /** The non-business date will be adjusted to the first preceding day that is a business day unless that day
     *  falls in the previous calendar month, in which case that date will be the first following day that us a business day. */
    MODPRECEDING,
    /** The non-business date will be adjusted to the nearest day that is a business day - i.e. if the non-business day
     *  falls on any day other than a Sunday or a Monday, it will be the first preceding day that is a business day,
     *  and will be the first following business day if it falls on a Sunday or a Monday. To clarify, the convention
     *  is that the day falls on a Sunday or Monday, it moves forward to the following business day. The rest of the
     *  days it moves to the preceding business day. */
    NEAREST,
    /** The date will not be adjusted if it falls on a day that is not a business day. */
    NONE,
    /** The date adjustments conventions are defined elsewhere, so it is not required to specify them here. */
    NotApplicable
}