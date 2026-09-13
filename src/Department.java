import java.util.ArrayList;

public class Department {
    int dno;
    String dname ;
    ArrayList <Employee> emlist;


    public Department(int dno, String dname) {
        this.dno = dno;
        this.dname = dname;
        emlist = new ArrayList<Employee>();
    }

    public int getDno() {
        return dno;
    }

    public void setDno(int dno) {
        this.dno = dno;
    }

    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }

    public Department(){}

    public Department(int dno, String dname, ArrayList<Employee> emlist) {
        this.dno = dno;
        this.dname = dname;
        this.emlist = emlist;
    }

    public void addEmployee(Employee employee){
        emlist.add(employee);
    }

    public void removeempolyee(int index){
        emlist.remove(index);
    }

    public int getempolyeeaccont(){
        return emlist.size();
    }

    public void printbasicdataforemployee(){
        for (int i = 0; i < emlist.size(); i++) {
            System.out.println(emlist.get(i).getName() + emlist.get(i).getAddress() + emlist.get(i).sex + emlist.get(i).getSsn());

        }
    }

    // Becuse base class (Employee) do not have all details
    // Element stored in Arraylist as  Empolyee only

    public void printAlldatadetails(){
        for (int i = 0; i < emlist.size(); i++) {
            if (emlist.get(i) instanceof SalariedEmployee)
                ((SalariedEmployee) emlist.get(i)).Displayalldetails();
            if (emlist.get(i) instanceof CommistionEmployee)
                ((CommistionEmployee) emlist.get(i)).Displayalldetails();
            if (emlist.get(i) instanceof HourlyEmployee)
                ((HourlyEmployee) emlist.get(i)).Displayalldetails();
        }

    }
}
