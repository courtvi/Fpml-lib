package org.fpml.shared;

/**
 * <pre>{@code
 * <xsd:complexType name="PersonId">
 *   <xsd:simpleContent>
 *     <xsd:extension base="NonEmptyScheme">
 *       <xsd:attribute name="personIdScheme" type="NonEmptyURI"/>
 *     </xsd:extension>
 *   </xsd:simpleContent>
 * </xsd:complexType>
 * }</pre>
 * An identifier used to identify an individual person.
 */
public final class PersonId {

    private NonEmptyScheme value;
    private NonEmptyURI personIdScheme;

    public PersonId(NonEmptyScheme value, NonEmptyURI personIdScheme) {
        if (value == null) {
            throw new IllegalArgumentException("personId value must not be null");
        }
        this.value = value;
        this.personIdScheme = personIdScheme;
    }

    public NonEmptyScheme getPersonId() {
        return value;
    }

    public void setPersonId(NonEmptyScheme v) {
        if (v == null) {
            throw new IllegalArgumentException("personId value must not be null");
        }
        this.value = v;
    }

    public NonEmptyURI getPersonIdScheme() {
        return personIdScheme;
    }

    public void setPersonIdScheme(NonEmptyURI v) {
        this.personIdScheme = v;
    }
}