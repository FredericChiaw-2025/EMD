public class LinkedList {
    public Path path;
    public LinkedList last;
    public LinkedList(Path path, LinkedList last){
        this.path = path;
        this.last = last;
    }
    public int getPath(boolean end){
        if(path == null){
            System.out.printf("Same location\n");
            return 0;
        }else if(last == null){
            System.out.printf("Start from %s",path.start.name);
            System.out.printf(" go to %s",path.end.name);
            System.out.printf("(%d)",path.weight);
            if(end) { System.out.printf(" Total length: %d\n",path.weight); }
            return path.weight;
        }else{
            int w = last.getPath(false);
            System.out.printf(" go to %s",path.end.name);
            System.out.printf("(%d)",path.weight);
            if(end) { System.out.printf(" Total length: %d\n",w + path.weight); }
            return w + path.weight;
        }
    }
}