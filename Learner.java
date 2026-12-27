import java.util.Objects;

public class Learner {

    private String learnerId;
    private String firstName;
    private String lastName;

    public Learner(String learnerId, String firstName, String lastName) {
        this.learnerId = learnerId;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getLearnerId() {
        return learnerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Learner learner = (Learner) obj;

        return Objects.equals(learnerId, learner.learnerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(learnerId);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}