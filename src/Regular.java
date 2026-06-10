public class Regular {
    Call call;
    Regular next;
    public Regular(Call call){
        this.call = call;
    }
    public void addRegular(Regular r){
        if(next == null){
            //come to the end 这就是regular队列最后一位呼叫
            this.next = r;
        }else{
            //give it to the next regular 单倍留给下一位
            next.addRegular(r);
        }
    }
    public Regular pop(){
        //next as head 排队下一位
        return next;
    }
    public void print(){
        System.out.printf("Regular Call : %s at %s\n",call.call,call.location.name);
        //print till the end 印至最后一个，自！刎！归！天！
        if(next != null){
            next.print();
        }
    }
}