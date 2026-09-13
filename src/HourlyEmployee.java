public class HourlyEmployee extends Employee implements Displayable {
    private int hourlyrate;
    private int numberofhour;

    public int getHourlyrate() {
        return hourlyrate;
    }

    public void setHourlyrate(int hourlyrate) {
        this.hourlyrate = hourlyrate;
    }

    public int getNumberofhour() {
        return numberofhour;
    }

    public void setNumberofhour(int numberofhour) {
        this.numberofhour = numberofhour;
    }

    public HourlyEmployee(){

    }

    public HourlyEmployee(int hourlyrate, int numberofhour,String name, int ssn, String address, Gender sex){
        super(name, ssn, address, sex);
        this.hourlyrate = hourlyrate;
        this.numberofhour = numberofhour;
    }

    public double earning() {
        return numberofhour * hourlyrate;
    }

    public void Displayalldetails() {
        System.out.println(super.toString());
        System.out.println(toString());
    }

    public void Displayallearning(){
        System.out.println(earning());
    }

    public String toString() {
        return "HourlyEmployee{" +
                "hourlyrate='" + hourlyrate + '\'' +
                ", numberofhour=" + numberofhour +
                '}';
    }
}
