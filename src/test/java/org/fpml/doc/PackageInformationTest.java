package org.fpml.doc;

import org.fpml.shared.PartyReference;
import org.fpml.shared.PartyRole;
import org.fpml.shared.RelatedParty;
import org.fpml.shared.Scheme;
import org.fpml.xsd.Href;
import org.fpml.xsd.XsdDateTime;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PackageInformationTest {

    private static RelatedParty relatedParty() {
        return new RelatedParty(new PartyReference(new Href("party1")), null, new PartyRole(new Scheme("Guarantor")), null);
    }

    private static TradeCategory category() {
        return new TradeCategory(new Scheme("House"));
    }

    private static ExecutionDateTime executionDateTime() {
        return new ExecutionDateTime(new XsdDateTime(LocalDateTime.of(2026, 12, 29, 10, 15), ZoneOffset.UTC), null);
    }

    @Test
    void shouldBeEmptyWhenCreatedWithoutArguments() {
        PackageInformation info = new PackageInformation();

        assertThat(info.getRelatedParties()).isEmpty();
        assertThat(info.getCategories()).isEmpty();
        assertThat(info.getExecutionDateTime()).isNull();
        assertThat(info.getTimestamps()).isNull();
        assertThat(info.getIntentToAllocate()).isNull();
        assertThat(info.getAllocationStatus()).isNull();
        assertThat(info.getIntentToClear()).isNull();
        assertThat(info.getClearingStatus()).isNull();
        assertThat(info.getExecutionVenueType()).isNull();
    }

    @Test
    void shouldKeepEveryElement() {
        RelatedParty relatedParty = relatedParty();
        TradeCategory category = category();
        ExecutionDateTime executionDateTime = executionDateTime();
        TradeProcessingTimestamps timestamps = new TradeProcessingTimestamps();
        AllocationReportingStatus allocationStatus = new AllocationReportingStatus(new Scheme("Unallocated"));
        ClearingStatusValue clearingStatus = new ClearingStatusValue(new Scheme("Pending"));
        ExecutionVenueType venueType = new ExecutionVenueType(new Scheme("Venue"));

        PackageInformation info = new PackageInformation(List.of(relatedParty), List.of(category), executionDateTime,
                timestamps, Boolean.TRUE, allocationStatus, Boolean.FALSE, clearingStatus, venueType);

        assertThat(info.getRelatedParties()).containsExactly(relatedParty);
        assertThat(info.getCategories()).containsExactly(category);
        assertThat(info.getExecutionDateTime()).isSameAs(executionDateTime);
        assertThat(info.getTimestamps()).isSameAs(timestamps);
        assertThat(info.getIntentToAllocate()).isTrue();
        assertThat(info.getAllocationStatus()).isSameAs(allocationStatus);
        assertThat(info.getIntentToClear()).isFalse();
        assertThat(info.getClearingStatus()).isSameAs(clearingStatus);
        assertThat(info.getExecutionVenueType()).isSameAs(venueType);
    }

    @Test
    void shouldTurnNullListsIntoEmptyListsInTheConstructor() {
        PackageInformation info = new PackageInformation(null, null, null, null, null, null, null, null, null);

        assertThat(info.getRelatedParties()).isEmpty();
        assertThat(info.getCategories()).isEmpty();
    }

    @Test
    void shouldTurnNullListsIntoEmptyListsInTheSetters() {
        PackageInformation info = new PackageInformation();
        info.setRelatedParties(List.of(relatedParty()));
        info.setCategories(List.of(category()));

        info.setRelatedParties(null);
        info.setCategories(null);

        assertThat(info.getRelatedParties()).isEmpty();
        assertThat(info.getCategories()).isEmpty();
    }

    @Test
    void shouldCopyTheLists() {
        List<RelatedParty> parties = new ArrayList<>(List.of(relatedParty()));
        List<TradeCategory> categories = new ArrayList<>(List.of(category()));

        PackageInformation info = new PackageInformation(parties, categories, null, null, null, null, null, null, null);
        parties.add(relatedParty());
        categories.add(category());

        assertThat(info.getRelatedParties()).hasSize(1);
        assertThat(info.getCategories()).hasSize(1);
        assertThatThrownBy(() -> info.getRelatedParties().add(relatedParty()))
                .isInstanceOf(UnsupportedOperationException.class);
        assertThatThrownBy(() -> info.getCategories().add(category()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldReplaceAndRemoveTheOptionalElements() {
        PackageInformation info = new PackageInformation();
        ExecutionDateTime executionDateTime = executionDateTime();
        ClearingStatusValue clearingStatus = new ClearingStatusValue(new Scheme("Accepted"));

        info.setExecutionDateTime(executionDateTime);
        info.setIntentToClear(Boolean.TRUE);
        info.setClearingStatus(clearingStatus);

        assertThat(info.getExecutionDateTime()).isSameAs(executionDateTime);
        assertThat(info.getIntentToClear()).isTrue();
        assertThat(info.getClearingStatus()).isSameAs(clearingStatus);

        info.setExecutionDateTime(null);
        info.setIntentToClear(null);
        info.setClearingStatus(null);

        assertThat(info.getExecutionDateTime()).isNull();
        assertThat(info.getIntentToClear()).isNull();
        assertThat(info.getClearingStatus()).isNull();
    }
}