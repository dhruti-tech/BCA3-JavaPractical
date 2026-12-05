import java.util.GregorianCalendar;
class Practical38 {
    public static void main(String[] args) {
        GregorianCalendar c = new GregorianCalendar();
        System.out.println("Year: " + c.get(GregorianCalendar.YEAR));
        System.out.println("Month: " + (c.get(GregorianCalendar.MONTH) + 1));
        System.out.println("Day: " + c.get(GregorianCalendar.DAY_OF_MONTH));
        if (c.isLeapYear(c.get(GregorianCalendar.YEAR))) {
            System.out.println("Leap Year");
        } else {
            System.out.println("Not a Leap Year");
        }
   }
}
