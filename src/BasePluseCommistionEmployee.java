public class BasePluseCommistionEmployee extends CommistionEmployee {
    private double Base;

    public double getBase() {
        return Base;
    }

    public void setBase(double base) {
        Base = base;
    }

    public void Displayalldetails() {
        super.Displayalldetails();
        Displayallearning();

    }

    public void Displayallearning() {
        System.out.println("Earning" + earning());
    }

    public double earning() {
        return Base + super.earning();
    }

}
