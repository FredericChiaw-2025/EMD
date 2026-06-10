public class Ambulance {
    Location location;
    int time;
    public Ambulance(Location location){
        //set time as 0 设冷却时间为0
        this.location = location;
        time = 0;
    }
    public void getCall(Location location, int time){
        //get location and time to go
        this.location = location;
        this.time = time;
    }
    public void go(){
        //going to destination 正在路上
        if(time > 0) time--;
    }
    public boolean isFree(){
        //if time is 0 or lower then it is free 勿扰
        if(time <= 0){
            return true;
        }else{
            return false;
        }
    }
}