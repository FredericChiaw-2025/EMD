import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map map = new Map();
        Queue queue = new Queue(map);
        ArrayList<Ambulance> ambulance = new ArrayList<>();
        try(Scanner is = new Scanner(new FileInputStream("Ambulance.txt"))){
            while(is.hasNextLine()){
                String c = is.nextLine();
                Location l = map.getLocation(c);
                if(l != null){
                    ambulance.add(new Ambulance(l));
                }else{
                    System.out.println("Main.java: Ambulance.txt: Invalid Location");
                }
            }
        }catch(FileNotFoundException e){
            System.out.println("Main.java: Ambulance.txt: File was not found");
        }catch(IOException e){
            System.out.println("Main.java: Ambulance.txt: Error reading from file");
        }catch(Exception e){
            System.out.println("Main.java: Ambulance.txt: Error");
        }
        if(map.isSingleGraph()){
            if(ambulance.size() > 0){
                while(queue.hasCall()){
                    boolean free = false;
                    for(Ambulance a : ambulance){
                        if(a.isFree()) free = true;
                    }
                    if(free){
                        do{
                            Call C = queue.getCall();
                            Ambulance A = null;
                            Integer weight = null;
                            for(Ambulance a : ambulance){
                                if(a.isFree()){
                                    int i = map.dijkstra(a.location,C.location).getPath(true);
                                    if(weight == null || i < weight){
                                        A = a; weight = i;
                                    }
                                }
                            }
                            System.out.printf("Ambulance : Call %s from %s to %s, time : %d. Enter to continue: ",C.call,A.location.name,C.location.name,weight);
                            sc.nextLine();
                            A.getCall(C.location, weight);
                            free = false;
                            for(Ambulance a : ambulance){
                                if(a.isFree()) free = true;
                            }
                        }while(free);
                    }
                    for(Ambulance a : ambulance){
                        a.go();
                    }
                }
                if(!queue.hasCall()){
                    System.out.println("All Call Has Done");
                }
            }else{
                System.out.println("You don't have Ambulance");
            }
        }else{
            System.out.println("Your Map is not Complete");
        }
    }
}