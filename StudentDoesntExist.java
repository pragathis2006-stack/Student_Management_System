package exception;

public class StudentDoesntExist extends Exception {
    String s;

    public StudentDoesntExist(String s)
    {
        this.s = s;
    }

    @Override
    public String toString() {
        return "StudentDoesntExist{" +
                "s='" + s + '\'' +
                '}';
    }
}
