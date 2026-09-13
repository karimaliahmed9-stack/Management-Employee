//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Department d1 = new Department(1,"IT");

        SalariedEmployee se1 = new SalariedEmployee(1000 , 500 , 50 ,"Karim ",1200 , "suze " , Gender .male  );
        d1.addEmployee(se1);


        SalariedEmployee se2 = new SalariedEmployee(5000 , 250 , 50 , "Ahmed" , 1500 , "Cairo " , Gender .male );
        d1.addEmployee(se2);


        HourlyEmployee he1 = new HourlyEmployee(15 , 200 , "Yousef " , 1600 , "Qena "  , Gender .male );
        d1.addEmployee(he1);


        HourlyEmployee he2 = new HourlyEmployee(16 , 500 , "mohra " , 1800 , "Giza " , Gender .female );
        d1.addEmployee(he2);


        CommistionEmployee cm1 = new CommistionEmployee(550.5 , 15.5 , "Mahmoud " , 1400 , "Alexsandrai " , Gender .male );
        d1.addEmployee(cm1);


       CommistionEmployee cm2 = new CommistionEmployee(660.40 , 18.5 , "Mostafa " , 1900 , "Ismalia " , Gender .male );
       d1.addEmployee(cm2);


    System.out.println(d1.getempolyeeaccont());
        d1.printbasicdataforemployee();
        d1.printAlldatadetails();
        System.out.println(d1.emlist);


    }
}