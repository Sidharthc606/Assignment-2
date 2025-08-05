public class Employee {

    private int id;
    private String name;
    private String department;
    private TrainingModule trainingModule;

    public Employee(int id,String name,String department){
        this.id=id;
        this.name=name;
        this.department=department;
    }

    public Employee(int id,String name,String department,TrainingModule trainingModule){
        this(id,name,department);
        this.trainingModule=trainingModule;
    }


    public void showDetails(){
        System.out.println("Employee Info: ");
        System.out.println("Name: "+name +" | "+"ID: "+id+" | "+"Department: "+department);
        System.out.println("Valid Id: "+EmployeeUtils.validated(Integer.toString(id)));
        System.out.println();
        System.out.println("Training Module: "+trainingModule.getTitle()+" | "+"Duration: "
                +trainingModule.getDurationInHrs()+" hrs"
        );
        System.out.println();
        System.out.println("Bonus (base5000): "+calculateBonus(5000));
        System.out.println("Bonus (base5000 ,rating 5): "+calculateBonus(5000,5));

    }

    public int calculateBonus(int base){
          return base/=10;
    }

    public int calculateBonus(int base, int rating) {
        return base * rating / 10;
    }
}
