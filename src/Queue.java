import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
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
                    if(i <= 2){
                        Priority p = new Priority(new Call(c[0],i,l));
                        if(P == null){
                            P = p;
                        }else{
                            P = P.addPriority(p);
                        }
                    }else{
                        Regular r = new Regular(new Call(c[0],i,l));
                        if(R == null){
                            R = r;
                        }else{
                            R = R.addRegular(r);
                        }
                    }
                }else{
                    System.out.println("Queue.java: Call.txt: Invalid Location");
                }
            }
        }catch(FileNotFoundException e){
            System.out.println("Queue.java: Call.txt: File was not found");
        }catch(IOException e){
            System.out.println("Queue.java: Call.txt: Error reading from file");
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
            Call c = P.call;
            P = P.pop();
            return c;
        }else if(R != null){
            Call c = R.call;
            R = R.pop();
            return c;
        }else{
            return null;
        }
    }
}