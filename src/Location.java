import java.util.ArrayList;
public class Location {
    public String name;
    public ArrayList<Path> path;
    public Location(String name){
        this.name = name;
        path = new ArrayList<>();
    }
    public void addPath(Path path){
        boolean success = true;
        if(path.start == this){
            //use shortest direct path between two locations 近路一定要近
            for(Path p : this.path){
                if(p.end.name.equals(path.end.name)){
                    success = false;
                    if(path.weight < p.weight) p.weight = path.weight;
                }
            }
            if(success)this.path.add(path);
        }
    }
}