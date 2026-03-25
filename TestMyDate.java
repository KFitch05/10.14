public class TestMyDate {
    public static void main(String[] args) {
        MyDate date1 = new MyDate();
        System.out.println("Current Date:");
        System.out.println(date1.getMonth() + "/" + date1.getDay() + "/" + date1.getYear());

        long[] times = {34355555133101L, 5615555500000L};

        for (long time : times) {
            MyDate date = new MyDate(time);
            System.out.println("\nElapsed Time: " + time);
            System.out.println(date.getMonth() + "/" + date.getDay() + "/" + date.getYear());
        }
    }
}
