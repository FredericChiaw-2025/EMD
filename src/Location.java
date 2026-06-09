import java.util.ArrayList;
public class Location {
    public String name;
    public ArrayList<Path> path;
    public Location(String name){
        this.name = name;
        path = new ArrayList<>();
    }
    public void addPath(Path path){
        if(path.start == this){
            this.path.add(path);
        }
    }
}