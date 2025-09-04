
import java.util.PriorityQueue;
import java.util.Scanner;
class Passenger implements Comparable<Passenger>{
    String name;
    int age;
    int priority;
    Passenger(String name,int age){
        this.name=name;
        this.age=age;
        if(age>=60){
            this.priority=1;
        }
        else{
            this.priority=2;
        }
    }
    @Override
    public int compareTo(Passenger p) {
        if (this.priority > p.priority) {
            return 1;     
        } else if (this.priority < p.priority) {
            return -1;    
        } else {
            return 0;    
        }
    }

    public String toString(){
        return name + " (Age: " + age + ")";
    }
}
public class railway{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int totalseats=3;
        PriorityQueue<Passenger> booked=new PriorityQueue<>();
        PriorityQueue<Passenger> waiting=new PriorityQueue<>();

        while(true){
        System.out.println("----Railway Reservation System----");
        System.out.println("1. Booking Tickets");
        System.out.println("2. Show Booked Passengers");
        System.out.println("3. Show Waiting List");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
        int choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter Passenger Name: ");
                    String name=sc.next();
                    System.out.println("Enter age: ");
                    int age=sc.nextInt();
                    Passenger p=new Passenger(name,age);
                    if(booked.size()<totalseats){
                        booked.add(p);
                        System.out.println("Ticket booked for "+p);
                    }
                    else{
                        waiting.add(p);
                        System.out.println("Added to waiting list: "+p);
                    }
                    break;
                case 2:
                    System.out.println("Booked Passengers: ");
                    if (booked.isEmpty()) {
                        System.out.println("No booked passenger");
                    } else {
                        for (Passenger bp : booked) 
                        {   
                            System.out.println(bp);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Waiting List: ");
                    if (waiting.isEmpty()) {
                        System.out.println("Waiting list is empty!");
                    } else {
                        for (Passenger wp : waiting) 
                        {   
                            System.out.println(wp);
                        }
                    }
                    break;
                case 4:
                    System.out.println("Exiting Thank you!");
                    return;
                default:
                    System.out.println("Please try again.");
                    break;
                }
        }
    }
}