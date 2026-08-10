public class Student {
    private int rollno;
    private String name;
    private int standard;
    private String stream;
    private int percentage;

    public Student(int rollno, String name, int standard, String stream, int percentage) {
        this.rollno = rollno;
        this.name = name;
        this.standard = standard;
        this.stream = stream;
        this.percentage = percentage;
    }

    public int getrollno() {
        return rollno;
    }

    public String getname() {
        return name;
    }

    public int getstandard() {
        return standard;
    }

    public String getstream() {
        return stream;
    }

    public int getpercentage() {
        return percentage;
    }

    public void setrollno(int rollno) {
        this.rollno = rollno;
    }

    public void setname(String name) {
        this.name = name;
    }

    public void setstandard(int standard) {
        this.standard = standard;
    }

    public void setstream(String stream) {
        this.stream = stream;
    }

    public void setpercentage(int percentage) {
        this.percentage = percentage;
    }
}