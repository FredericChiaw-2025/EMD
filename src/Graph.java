import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
public class Graph {
    public ArrayList<Location> location;
    public Graph(){
        location = new ArrayList<>();
        try(Scanner is = new Scanner(new FileInputStream("Location.txt"))){
            while(is.hasNextLine()){
                boolean success = true;
                String c = is.nextLine();
                //check if there exists location with same name 检查撞名
                for(Location l : location){
                    if(l.name.equals(c)) success = false;
                }
                if(success) location.add(new Location(c));
            }
        }catch(FileNotFoundException e){
            System.out.println("Map.java: Location.txt: File was not found");
        }catch(Exception e){
            System.out.println("Map.java: Location.txt: Error");
        }
        try(Scanner is = new Scanner(new FileInputStream("Path.txt"))){
            while(is.hasNextLine()){
                String[] c = is.nextLine().split("_");
                Location A = null;
                Location B = null;
                for(Location l : location){
                    if(l.name.equals(c[0])){ A = l; break; }
                }
                for(Location l : location){
                    if(l.name.equals(c[1])){ B = l; break; }
                }
                //make sure not the same location 确保不是原地tp
                if(A != null && B != null && A != B){
                    if(Integer.parseInt(c[2]) > 0){
                        A.addPath(new Path(A,B,Integer.parseInt(c[2])));
                        B.addPath(new Path(B,A,Integer.parseInt(c[2])));
                    }
                }
            }
        }catch(FileNotFoundException e){
            System.out.println("Map.java: Path.txt: File was not found");
        }catch(Exception e){
            System.out.println("Map.java: Path.txt: Error");
        }
        //print matrix 打印矩阵凸
        System.out.print("   ");
        for(Location l : location){
            System.out.printf("%3s",l.name);
        }
        System.out.println("");
        for(Location l : location){
            System.out.printf("%3s",l.name);
            for(Location ll : location){
                Integer i = null;
                for(Path p : l.path){
                    if(p.end == ll){
                        if(i == null || p.weight < i){
                            i = p.weight;
                        }
                    }
                }
                if(i == null) i = 0;
                System.out.printf("%3d",i);
            }
            System.out.println("");
        }
        System.out.println("");
    }
    public boolean isSingleGraph(){
        ArrayList<Location> trash = new ArrayList<>();
        ArrayList<Location> safe = new ArrayList<>();
        ArrayList<Location> trashSafe = new ArrayList<>();
        for(Location l : location){
            trash.add(l);
        }
        safe.add(location.get(0));
        trash.removeAll(safe);
        //check if it is a single complete graph 确保地图不中断
        while(safe.size() > 0){
            //move all locations in trash connected by either location of s to trashsafe 把trash里被safe链接的点移到trashsafe
            for(Location s : safe){
                for(Path p : s.path){
                    for(Location t : trash){
                        if(t == p.end && !trashSafe.contains(t)){
                            trashSafe.add(t);
                            break;
                        }
                    }
                }
            }
            //renew safe to trashsafe remove all location in safe from trash 与safe建立链接的点移除trash
            safe = trashSafe;
            trashSafe = new ArrayList<>();
            trash.removeAll(safe);
            if(trash.size() <= 0) break;
        }
        //trash.size <= 0 == graph is complete 地图安全，检测通过
        if(trash.size() <= 0){
            return true;
        }else{
            return false;
        }
    }
    public LinkedList dijkstra(Location A, Location B){
        ArrayList<Path> dijkstra = new ArrayList<>();
        ArrayList<LinkedList> nodes = new ArrayList<>();
        Path P = new Path(A,A,0);
        dijkstra.add(P);
        //null = infinite weight 无限距离
        for(Location l : location){
            if(l != A) dijkstra.add(new Path(A,l,null));
            nodes.add(null);
        }
        while(P.end != B || dijkstra.size() <= 0){
            //get address of P in dijkstra 获取P的序列号
            int i = 0;
            for(Path p : dijkstra){
                if(p == P){
                    break;
                }
                i++;
            }
            //compare new path and old path 对比距离
            for(Path p : P.end.path){
                int j = 0;
                for(Path pp : dijkstra){
                    if(p.end == pp.end){
                        if(pp.weight == null || P.weight + p.weight < pp.weight){
                            pp.weight = P.weight + p.weight;
                            LinkedList l = new LinkedList(p,nodes.get(i));
                            //connect linked list shortest path from A to P to pp 用LinkedList连接到pp的最快路径
                            nodes.set(j,l);
                            break;
                        }
                    }
                    j++;
                }
            }
            //removr P from arraylist 移除已经使用过的点
            dijkstra.remove(P);
            nodes.remove(nodes.get(i));
            P = null;
            for(Path p : dijkstra){
                if(p.weight == null){
                }else if(P == null || p.weight < P.weight){
                    P = p;
                }
            }
        }
        int k = 0;
        for(Path p : dijkstra){
            if(p == P){
                break;
            }
            k++;
        }
        //return linked list with shortest path 返回最快路径
        if(nodes.get(k) == null){
            return new LinkedList(null,null);
        }else{
            return nodes.get(k); 
        }
    }
    public Location getLocation(String L){
        for(Location l : location){
            if(l.name.equals(L)) return l;
        }
        return null;
    }
}