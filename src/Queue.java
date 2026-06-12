import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Queue {
    PriorityQueue P;
    Regular R;
    public Queue(Graph map){
        P = new PriorityQueue();
        try(Scanner is = new Scanner(new FileInputStream("Call.txt"))){
            while(is.hasNextLine()){
                String[] c = is.nextLine().split("_");
                int i = Integer.parseInt(c[1]);
                Location l = map.getLocation(c[2]);
                if(l != null && i > 0){
                    Call call = new Call(c[0],i,l);
                    //severity <= 2 == priority else regular severity小于2的是priority queue，其余为regular
                    if(i <= 2){
                        P.insert(call);
                        System.out.printf("Prioirty Call : %s at %s(%d)\n",c[0],l.name,i);
                    }else{
                        if(R == null){
                            R = new Regular(call);
                        }else{
                            //auto queue to last 自动丢到最后
                            R.insert(call);
                        }
                        System.out.printf("Regular Call : %s at %s\n",c[0],l.name);
                    }
                }else{
                    System.out.println("Queue.java: Call.txt: Invalid Location");
                }
            }
        }catch(FileNotFoundException e){
            System.out.println("Queue.java: Call.txt: File was not found");
        }catch(Exception e){
            System.out.println("Queue.java: Call.txt: Error");
        }
        if(!P.peak()){
            System.out.println("You don't have Priority Call");
        }
        if(R == null){
            System.out.println("You don't have Regular Call");
        }
        System.out.println("");
    }
    public boolean hasCall(){
        return P.peak() || R != null;
    }
    public Call getCall(){
        Call get = P.pop();
        if(get != null){
            //priority first 紧急呼叫优先
            System.out.printf("Prioirty Call : %s at %s(%d)\n",get.call,get.location.name,get.severity);
            return get;
        }else if(R != null){
            //then regular call 普通呼叫在没有紧急呼叫时调用
            get = R.call;
            System.out.printf("Regular Call : %s at %s\n",get.call,get.location.name);
            R = R.pop();
            return get;
        }else{
            return null;
        }
    }
}