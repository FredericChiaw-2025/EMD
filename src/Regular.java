public class Regular {
    Call call;
    Regular next;
    public Regular(Call call){
        this.call = call;
    }
    public void addRegular(Regular r){
        if(next == null){
            this.next = r;
        }else{
            next.addRegular(r);
        }
    }
    public Regular pop(){
        return next;
    }
    public void print(){
        System.out.printf("Regular Call : %s at %s\n",call.call,call.location.name);
        if(next != null){
            next.print();
        }
    }
}