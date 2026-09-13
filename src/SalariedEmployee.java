public class SalariedEmployee extends Employee implements Displayable {

      double Salari, Bouns, Deduction;

    public double getSalari() {
        return Salari;
    }

    public void setSalari(double salari) {
        Salari = salari;
    }

    public double getBouns() {
        return Bouns;
    }

    public void setBouns(double bouns) {
        Bouns = bouns;
    }

    public double getDeduction() {
        return Deduction;
    }

    public void setDeduction(double deduction) {
        Deduction = deduction;
    }

    public SalariedEmployee(){}

    public SalariedEmployee(double salari, double bouns, double deduction,String name,int ssn , String address,  Gender sex){
        super(name, ssn ,address, sex);
        this.Salari = salari;
        this.Bouns = bouns;
        this.Deduction = deduction;
    }

    public double earning(){
        return (Salari + Bouns) - Deduction;
    }

    public void Displayalldetails(){
        System.out.println(super.toString());
        System.out.println(toString());
    }

   public void Displayallearning(){
       System.out.println(earning());
   }

    public String toString() {
        return "SalariedEmployee{" +
                "Salari=" + Salari +
                ", Bouns=" + Bouns +
                ", Deduction=" + Deduction +
                '}';
    }
}
