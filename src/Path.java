public class Path {
    public Location start;
    public Location end;
    public Integer weight;
    public Path(Location start, Location end, Integer weight){
        this.start = start;
        this.end = end;
        this.weight = weight;
    }
}