package org.example.solcelleprojekt;

import java.time.LocalDate;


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
