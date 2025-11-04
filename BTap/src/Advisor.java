public class Advisor extends Person {
    public Advisor(String fullName, String email) {
        super(fullName, email);
    }

    @Override
    public void printInfo() {
        System.out.println("Advisor: " + fullName + ", Email: " + email);
    }
}
