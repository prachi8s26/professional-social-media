package entities;

import java.time.LocalDate;

public class Experience {
    private String title;
    private String company;
    private LocalDate startDate;
    private LocalDate endDate;


    public Experience(String title, String company, LocalDate startDate, LocalDate endDate) {
        this.title = title;
        this.company = company;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return String.format("%s at %s (%s to %s)", title, company, startDate, endDate);
    }
}