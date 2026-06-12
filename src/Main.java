import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Graph map = new Graph();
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
        }catch(Exception e){
            System.out.println("Main.java: Ambulance.txt: Error");
        }
        if(map.isSingleGraph()){
            if(ambulance.size() > 0){
                while(queue.hasCall()){
                    //check if any ambulance is free 检测有没有可调用救护车
                    boolean free = false;
                    for(Ambulance a : ambulance){
                        if(a.isFree()) free = true;
                    }
                    //if there are any free ambulance 若存在可调用救护车
                    if(free){
                        do{
                            //get call 获取呼叫
                            Call C = queue.getCall();
                            Ambulance A = null;
                            Integer weight = null;
                            //compare different free ambulance by their fastest time to reach destination 对比查找最快的可调用救护车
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
                            System.out.println("");
                            //sent call to ambulance 确定救护车后，发布任务
                            A.getCall(C.location, weight);
                            //check if any free ambulance left 检查还有没有剩余可调用救护车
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