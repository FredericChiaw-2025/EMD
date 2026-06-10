public class Priority {
    Call call;
    Priority next;
    public Priority(Call call){
        this.call = call;
    }
    public Priority addPriority(Priority p){
        if(p.call.severity < call.severity){
            //p has higher priority than this 新的比这个优先
            p.next = this;
            return p;
        }else if(next == null){
            //p has lower priority and this is the end 新的不优先同时这是末端
            next = p;
            return this;
        }else{
            //p has lower priority and this is not the end 新的不有限同时不是末端则给下一位进行对比
            next = next.addPriority(p);
            return this;
        }
    }
    public Priority pop(){
        //next as head 排队下一位
        return next;
    }
    public void print(){
        System.out.printf("Prioirty Call : %s at %s\n",call.call,call.location.name);
        if(next != null){
            //print till the end 印至最后一个，自！刎！归！天！
            next.print();
        }
    }
}