package org.fpml.fx;

/**
 * FpML complexType {@code FxDisruptionEvent} (fpml-fx), type of the abstract element {@code fxDisruptionEvent}.
 * The elements of its substitution group carry no content except {@code priceMateriality}:
 * <ul>
 *   <li>{@code dualExchangeRate}, {@code exchangeRestrictions}, {@code priceSourceDisruption}: this class;</li>
 *   <li>{@code priceMateriality}: {@link PriceMateriality}.</li>
 * </ul>
 */
public sealed class FxDisruptionEvent permits PriceMateriality {

    public static final String DUAL_EXCHANGE_RATE = "dualExchangeRate";
    public static final String EXCHANGE_RESTRICTIONS = "exchangeRestrictions";
    public static final String PRICE_SOURCE_DISRUPTION = "priceSourceDisruption";

    private String elementName;

    public FxDisruptionEvent(String elementName) {
        if (!(DUAL_EXCHANGE_RATE.equals(elementName) || EXCHANGE_RESTRICTIONS.equals(elementName) || PRICE_SOURCE_DISRUPTION.equals(elementName))) {
            throw new IllegalArgumentException("elementName must be one of " + DUAL_EXCHANGE_RATE + ", " + EXCHANGE_RESTRICTIONS + ", " + PRICE_SOURCE_DISRUPTION + ": " + elementName);
        }
        this.elementName = elementName;
    }

    /** For the subclasses, which give their own element name. */
    FxDisruptionEvent(String elementName, boolean subclass) {
        this.elementName = elementName;
    }

    public static FxDisruptionEvent dualExchangeRate() {
        return new FxDisruptionEvent(DUAL_EXCHANGE_RATE);
    }

    public static FxDisruptionEvent exchangeRestrictions() {
        return new FxDisruptionEvent(EXCHANGE_RESTRICTIONS);
    }

    public static FxDisruptionEvent priceSourceDisruption() {
        return new FxDisruptionEvent(PRICE_SOURCE_DISRUPTION);
    }

    /** Name of the XML element of the substitution group (e.g. {@code dualExchangeRate}). */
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
        if (getClass() != FxDisruptionEvent.class) {
            throw new UnsupportedOperationException("the element name of " + getClass().getSimpleName() + " is fixed");
        }
        this.elementName = new FxDisruptionEvent(v).elementName;
    }

}
