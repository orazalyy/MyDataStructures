public class Student implements Comparable<Student> {
    private String name;
    private int age;
    private double gpa;

    public Student(String name, int age, double gpa) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public int compareTo(Student other) {
        return Double.compare(this.gpa, other.gpa);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student s = (Student) o;
        return age == s.age
                && Double.compare(gpa, s.gpa) == 0
                && name.equals(s.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode() + 31 * age + Double.hashCode(gpa);
    }

    @Override
    public String toString() {
        return name + " (" + age + ", GPA " + gpa + ")";
    }
}