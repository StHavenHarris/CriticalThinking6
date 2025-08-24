import java.util.Comparator;

public class Students {
    int rollno;
    String name;
    String address;

    public Students(int rollno, String name, String address){
        this.rollno = rollno;
        this.name = name;
        this.address = address;
    }

    //Getter for rollno
    public int getRollno(){
        return rollno;
    }

    //Getter for name
    public String getName(){
        return name;
    }

    //getter for address
    public String getAddress() {
        return address;
    }

    @Override
    public String toString(){
        return "Roll No: " + rollno + " Name: " + name + " Address: " + address;
    }
}

// Comparator for sorting by Roll Number
class RollnoComparator implements Comparator<Students> {
    @Override
    public int compare(Students s1, Students s2) {
        return Integer.compare(s1.getRollno(), s2.getRollno());
    }
}

// Comparator for sorting by Name
class NameComparator implements Comparator<Students> {
    @Override
    public int compare(Students s1, Students s2) {
        return s1.getName().compareTo(s2.getName());
    }
}