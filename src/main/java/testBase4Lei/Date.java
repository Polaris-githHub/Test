package testBase4Lei;

public class Date {
    public int year;
    public int month;
    public int day;

    public void setDate(int y, int m, int d) {
        this.year = y;
        this.month = m;
        this.day = d;
    }

//    public void printDate() {
//        System.out.println(this.year + "年" + this.month+ "月" + this.day + "日");
//    }

    @Override
    public String toString() {
        return "Date{" +
                "year=" + year +
                ", month=" + month +
                ", day=" + day +
                '}';
    }
}
