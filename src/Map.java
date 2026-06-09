import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
public class Map {
    public ArrayList<Location> location;
    public Map(){
        location = new ArrayList<>();
        try(Scanner is = new Scanner(new FileInputStream("Location.txt"))){
            while(is.hasNextLine()){
                boolean success = true;
                String c = is.nextLine();
                for(Location l : location){
                    if(l.name.equals(c)) success = false;
                }
                if(success) location.add(new Location(c));
            }
        }catch(FileNotFoundException e){
            System.out.println("Map.java: Location.txt: File was not found");
        }catch(IOException e){
            System.out.println("Map.java: Location.txt: Error reading from file");
        }catch(Exception e){
            System.out.println("Map.java: Location.txt: Error");
        }
        try(Scanner is = new Scanner(new FileInputStream("Path.txt"))){
            while(is.hasNextLine()){
                String[] c = is.nextLine().split("_");
                for(Location l : location){
                    if(l.name.equals(c[0])){
                        for(Location ll : location){
                            if(ll.name.equals(c[1])){
                                if(l != ll){
                                    l.addPath(new Path(l,ll,Integer.parseInt(c[2])));
                                    ll.addPath(new Path(ll,l,Integer.parseInt(c[2])));
                                }
                            }
                        }
                    }
                }
            }
        }catch(FileNotFoundException e){
            System.out.println("Map.java: Path.txt: File was not found");
        }catch(IOException e){
            System.out.println("Map.java: Path.txt: Error reading from file");
        }catch(Exception e){
            System.out.println("Map.java: Path.txt: Error");
        }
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
        while(safe.size() > 0){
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
            safe = new ArrayList<>();
            for(Location l : trashSafe){
                safe.add(l);
            }
            trashSafe = new ArrayList<>();
            trash.removeAll(safe);
            if(trash.size() <= 0) break;
        }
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
        for(Location l : location){
            if(l != A) dijkstra.add(new Path(A,l,null));
            nodes.add(null);
        }
        while(P.end != B || dijkstra.size() <= 0){
            int i = 0;
            for(Path p : dijkstra){
                if(p == P){
                    break;
                }
                i++;
            }
            for(Path p : P.end.path){
                int j = 0;
                for(Path pp : dijkstra){
                    if(p.end == pp.end){
                        if(pp.weight == null || P.weight + p.weight < pp.weight){
                            pp.weight = P.weight + p.weight;
                            LinkedList l = new LinkedList(p,nodes.get(i));
                            nodes.set(j,l);
                            break;
                        }
                    }
                    j++;
                }
            }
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