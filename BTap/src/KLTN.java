public class KLTN<T extends Student, V extends Person> implements Comparable<KLTN<T, V>> {
    private T student;
    private V supervisor;
    private String topicName;

    public KLTN(T student, V supervisor, String topicName) {
        this.student = student;
        this.supervisor = supervisor;
        this.topicName = topicName;
    }

    @Override
    public int compareTo(KLTN<T, V> o) {
        return this.topicName.compareToIgnoreCase(o.topicName);
    }

    public void print() {
        System.out.println("----- Khoa luan -----");
        System.out.println("Topic: " + topicName);
        student.printInfo();
        supervisor.printInfo();
    }
}
