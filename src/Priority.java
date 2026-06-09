public class Priority {
    Call call;
    Priority next;
    public Priority(Call call){
        this.call = call;
    }
    public Priority addPriority(Priority p){
        if(p.call.severity < call.severity){
            p.next = this;
            return p;
        }else if(next == null){
            next = p;
            return this;
        }else{
            next = next.addPriority(p);
            return this;
        }
    }
    public Priority pop(){
        return next;
    }
    public void print(){
        System.out.printf("Prioirty Call : %s at %s\n",call.call,call.location.name);
        if(next != null){
            next.print();
        }
    }
}