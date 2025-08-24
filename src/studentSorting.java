import java.util.ArrayList;
import java.util.Collections;

public class studentSorting {
    public static  void main(String[] args){
        //Create List
        ArrayList<Students> students = new ArrayList<>();

        //Create 10 students
        students.add(new Students(100,"Roger Smith","7000 South Savanah Ln"));
        students.add(new Students(105,"Jonathan Joestar","500 Regan Street"));
        students.add(new Students(101,"Jack Sparrow", "900 Davey Jones Ave."));
        students.add(new Students(102,"Vulkan","6060 Nocturne CT"));
        students.add(new Students(104, "Michael Jackson", "8000 Beat It Street"));
        students.add(new Students(103, "Malcador","40000 Sigilite Ave."));
        students.add(new Students(109,"Naruto", "1080 Hidden Leaf Drive"));
        students.add(new Students(106,"Monkey D. Luffy", "1000 Sunny Lane"));
        students.add(new Students(107,"Son Goku", "9000 Sayian Street"));
        students.add(new Students(108, "Clark Kent", "5000 Metropolis Ave"));


        System.out.println("Original List of Students:");
        for (Students s : students) {
            System.out.println(s);
        }

        // Sort by Roll Number using custom selection sort
        SelectionSorts.selectionSort(students, new RollnoComparator());
        System.out.println("\nSorted by Roll Number:");
        for (Students s : students) {
            System.out.println(s);
        }

        // Sort by Name using custom selection sort
        SelectionSorts.selectionSort(students, new NameComparator());
        System.out.println("\nSorted by Name:");
        for (Students s : students) {
            System.out.println(s);
        }





    }
}
