public class CommistionEmployee extends Employee implements Displayable{
    private double GrossSalari, CommistionRate;

    public double getGrossSalari() {
        return GrossSalari;
    }

    public void setGrossSalari(double grossSalari) {
        GrossSalari = grossSalari;
    }

    public double getCommistionRate() {
        return CommistionRate;
    }

    public void setCommistionRate(double commistionRate) {
        CommistionRate = commistionRate;
    }


    public CommistionEmployee(){}

    public CommistionEmployee(double grossSalari,double commistionRate,String name, int ssn, String address, Gender sex){
        super( name,  ssn, address,  sex);
        this.GrossSalari = grossSalari;
        this.CommistionRate = commistionRate;
    }

    public double earning(){
        return GrossSalari * CommistionRate;
    }

    public void Displayalldetails() {
        System.out.println(super.toString());
        System.out.println(toString());

    }

    public void Displayallearning() {
        System.out.println(earning());
    }

    public String toString() {
        return "CommistionEmployee{" +
                "GrossSalari=" + GrossSalari +
                ", CommistionRate=" + CommistionRate +
                '}';
    }
}
