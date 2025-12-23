package week_1;

public class Member {
    private String firstName;
    private String lastName;
    private int age;
    private String membershipType;
    private boolean isActive;

    public Member(String firstName, String lastName, int age, String membershipType, boolean isActive) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.membershipType = membershipType;
        this.isActive = isActive;
    }

    public Member() {
        this.firstName = "Guest";
    }

    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }


    @Override
    public String toString() {
        return "Member{firstName='" + firstName + "', lastName='" + lastName + '\'' + ", age=" + age +
                ", membershipType='" + membershipType + '\'' +
                ", isActive=" + isActive + '}';
    }
}
