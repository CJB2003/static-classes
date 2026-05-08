package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NameFormatterTest {

    @Test
    public void format_firstAndLast_shouldReturnLastCommaFirst() {

        //Arrange
        String format = NameFormatter.format("Chris", "Bunny");

        String expectedOutcome = "Bunny, Chris";

        assertEquals(expectedOutcome, format);
    }
    @Test
    public void format_allPieces_shouldReturnAllPiecesAppended() {

        //Arrange
        String format = NameFormatter.format("Dr.", "Chris", "J", "Bunny", "PhD");

        String expectedOutcome = "Bunny, Dr. Chris J, PhD";

        assertEquals(expectedOutcome, format);
    }

    @Test
    public void format_allPieces_onlyFirstAndLast_shouldOnlyReturnFirstAndLast() {

        //Arrange
        String format = NameFormatter.format("", "Chris", "", "Bunny", "");

        String expectedOutcome = "Bunny, Chris";

        assertEquals(expectedOutcome, format);
    }
}