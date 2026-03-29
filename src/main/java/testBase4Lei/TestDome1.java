package testBase4Lei;

public class TestDome1 {

    public static void main(String[] args) {
        Student student = new Student("zhangsan", 18);

        student.setName("lisi");
        System.out.println(student.getName());
    }

    public static void main1(String[] args) {
        Date date = new Date();

//        date.setDate(2026,2,8);

//        date.printDate();
        System.out.println(date);
    }
}
