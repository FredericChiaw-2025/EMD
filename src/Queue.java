import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
public class Queue {
    Priority P;
    Regular R;
    public Queue(Map map){
        try(Scanner is = new Scanner(new FileInputStream("Call.txt"))){
            while(is.hasNextLine()){
                String[] c = is.nextLine().split("_");
                int i = Integer.parseInt(c[1]);
                Location l = map.getLocation(c[2]);
                if(l != null){
                    //severity <= 2 == priority else regular severity小于2的是priority queue，其余为regular
                    if(i <= 2){
                        Priority p = new Priority(new Call(c[0],i,l));
                        if(P == null){
                            P = p;
                        }else{
                            //auto sort 自动排序
                            P = P.addPriority(p);
                        }
                    }else{
                        Regular r = new Regular(new Call(c[0],i,l));
                        if(R == null){
                            R = r;
                        }else{
                            //auto queue to last 自动丢到最后
                            R.addRegular(r);
                        }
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
        if(P == null){
            System.out.println("You don't have Priority Call");
        }else{
            P.print();
        }
        if(R == null){
            System.out.println("You don't have Regular Call");
        }else{
            R.print();
        }
    }
    public boolean hasCall(){
        if(P == null && R == null){
            return false;
        }else{
            return true;
        }
    }
    public Call getCall(){
        if(P != null){
            //priority first 紧急呼叫优先
            Call c = P.call;
            P = P.pop();
            return c;
        }else if(R != null){
            //then regular call 普通呼叫在没有紧急呼叫时调用
            Call c = R.call;
            R = R.pop();
            return c;
        }else{
            return null;
        }
    }
}