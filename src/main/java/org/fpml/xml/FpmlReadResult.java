package org.fpml.xml;

import java.util.List;

/**
 * Result of a read: the model object and, in lenient mode, the paths of the elements the model does not support
 * and that were therefore ignored (always empty in strict mode).
 */
public final class FpmlReadResult<T> {

    private final T value;
    private final List<String> ignoredElements;

    FpmlReadResult(T value, List<String> ignoredElements) {
        this.value = value;
        this.ignoredElements = List.copyOf(ignoredElements);
    }

    public T value() {
        return value;
    }

    /** E.g. {@code /executionNotification/trade/tradeHeader/tradeSummary}. */
    public List<String> ignoredElements() {
        return ignoredElements;
    }

    public boolean isComplete() {
        return ignoredElements.isEmpty();
    }

}
