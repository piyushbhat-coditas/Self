package Pract;

import java.util.Comparator;

public class Employee implements Comparator<Employee> {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }

    @Override
    public int compare(Employee e1, Employee e2) {
        return e1.name.compareTo(e2.name);
    }
//        return CharSequence.compare(this.name, e1.name);

//    }@Override
//    public int compareTo(Employee e1) {
//        return CharSequence.compare(this.name, e1.name);
//    }
}

//Double.compare -> for integer value sorting.
//CharSequece.compare ->for string value sorting.


