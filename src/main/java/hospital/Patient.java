
package hospital;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "patients")
public class Patient extends Person {

    private String disease;

    // Required by JPA
    protected Patient() {
    }

    public Patient(int id, String name, int age,
                   String gender, String disease) {

        super(id, name, age, gender);
        this.disease = disease;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Disease: " + disease);
    }
}

