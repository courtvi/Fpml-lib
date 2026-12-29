package org.fpml.fx;

/**
 * FpML complexType {@code FxDisruptionFallback} (fpml-fx), type of the abstract element {@code fxDisruptionFallback}.
 * Elements of its substitution group:
 * <ul>
 *   <li>{@code calculationAgentDetermination}, {@code noFaultTermination}: this class (no content);</li>
 *   <li>{@code fallbackReferencePrice}: {@link FxFallbackReferencePrice};</li>
 *   <li>{@code nonDeliverableSubstitute}: {@link NonDeliverableSubstitute};</li>
 *   <li>{@code settlementPostponement}, {@code valuationPostponement}: {@link Postponement}.</li>
 * </ul>
 */
public sealed class FxDisruptionFallback permits FxFallbackReferencePrice, NonDeliverableSubstitute, Postponement {

    public static final String CALCULATION_AGENT_DETERMINATION = "calculationAgentDetermination";
    public static final String NO_FAULT_TERMINATION = "noFaultTermination";

    private String elementName;

    public FxDisruptionFallback(String elementName) {
        if (!(CALCULATION_AGENT_DETERMINATION.equals(elementName) || NO_FAULT_TERMINATION.equals(elementName))) {
            throw new IllegalArgumentException("elementName must be one of " + CALCULATION_AGENT_DETERMINATION + ", " + NO_FAULT_TERMINATION + ": " + elementName);
        }
        this.elementName = elementName;
    }

    /** For the subclasses, which give their own element name. */
    FxDisruptionFallback(String elementName, boolean subclass) {
        this.elementName = elementName;
    }

    public static FxDisruptionFallback calculationAgentDetermination() {
        return new FxDisruptionFallback(CALCULATION_AGENT_DETERMINATION);
    }

    public static FxDisruptionFallback noFaultTermination() {
        return new FxDisruptionFallback(NO_FAULT_TERMINATION);
    }

    /** Name of the XML element of the substitution group (e.g. {@code noFaultTermination}). */
    public String elementName() {
        return elementName;
    }

    /**
     * Sets the element of the substitution group. Only for this class: the subclasses have a fixed element name.
     *
     * @throws IllegalArgumentException      if the name is not one of the elements without content
     * @throws UnsupportedOperationException on a subclass
     */
    public void setElementName(String v) {
        if (getClass() != FxDisruptionFallback.class) {
            throw new UnsupportedOperationException("the element name of " + getClass().getSimpleName() + " is fixed");
        }
        this.elementName = new FxDisruptionFallback(v).elementName;
    }

    /** For {@link Postponement}, which has two element names. */
    void setName(String v) {
        this.elementName = v;
    }

}
