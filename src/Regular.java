public class Regular {
    Call call;
    Regular next;
    public Regular(Call call){
        this.call = call;
    }
    public void insert(Call call){
        if(next == null){
            //come to the end 这就是regular队列最后一位呼叫
            this.next = new Regular(call);
        }else{
            //give it to the next regular 单倍留给下一位
            next.insert(call);
        }
    }
    public Regular pop(){
        //next as head 排队下一位
        return next;
    }
    public void peak(){
        System.out.printf("Regular Call : %s at %s\n",call.call,call.location.name);
    }
    public void print(){
        System.out.printf("Regular Call : %s at %s\n",call.call,call.location.name);
    }
}