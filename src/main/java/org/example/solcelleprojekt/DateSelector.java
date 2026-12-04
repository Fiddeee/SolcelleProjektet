package org.example.solcelleprojekt;

import java.time.LocalDate;

/**
 * Handles the date selected by the user in the user interface
 *
 * The class stores the selected date so it can be used
 * to filter solar panel data for a specific day
 *
 * The class can also reset the date to the current date
 */

public class DateSelector {
    private LocalDate filterDate;

    public void setFilteredDate(LocalDate chosenDate) {
       this.filterDate =  chosenDate;
    }

    public LocalDate getChosenDate() {
        return filterDate;
    }

    public void clearFilteredDate(){
        this.filterDate = LocalDate.now();
    }

}
