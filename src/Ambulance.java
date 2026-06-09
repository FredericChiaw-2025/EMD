public class Ambulance {
    Location location;
    int time;
    public Ambulance(Location location){
        this.location = location;
        time = 0;
    }
    public void getCall(Location location, int time){
        this.location = location;
        this.time = time;
    }
    public void go(){
        time--;
    }
    public boolean isFree(){
        if(time <= 0){
            return true;
        }else{
            return false;
        }
    }
}