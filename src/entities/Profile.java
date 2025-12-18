package entities;

import java.util.ArrayList;
import java.util.List;

public class Profile {
    private String summary;
    private List<Experience> experiences = new ArrayList<>();
    private List<Education> educations = new ArrayList<>();

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void addExperience(Experience experience) {
        experiences.add(experience);
    }

    public void addEducation(Education education) {
        educations.add(education);
    }

    public void display(){
        System.out.println("Summary: " +  (summary!= null?summary:""));
        System.out.println("Experiences: ");
        if (experiences.isEmpty())
            System.out.println("    - None");
        else
            experiences.forEach(exp -> System.out.println("    - " + exp));

        System.out.println("  Education:");
        if (educations.isEmpty())
            System.out.println("    - None");
        else
            educations.forEach(edu -> System.out.println("    - " + edu));
    }
}
