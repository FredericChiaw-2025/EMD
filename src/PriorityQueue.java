public class PriorityQueue {
    class Node {
        Call call;
        Node left, right, parent;
        Node(Call call) {
            this.call = call;
        }
    }
    private Node root;
    private int size = 0;
    public void insert(Call call){
        Node newNode = new Node(call);
        //get index of newNode 新号新编号
        size++;
        if(root == null){
            root = newNode;
        }else{
            Node parent = getNode(size / 2);
            newNode.parent = parent;
            if(parent.left == null) {
                parent.left = newNode;
            }else{
                parent.right = newNode;
            }
            heapifyUp(newNode);
        }
    }
    public Call pop(){
        if (root == null) return null;
        Call max = root.call;
        if (size == 1) {
            //priority queue empty 队列清零
            root = null;
            size = 0;
        }else{
            //last go to top 最后一位上楼顶
            Node last = getNode(size);
            root.call = last.call;
            //remove last 移除最后一位
            if (last.parent.left == last) {
                last.parent.left = null;
            } else {
                last.parent.right = null;
            }
            size--;
            heapifyDown(root);
        }
        return max;
    }
    private void heapifyUp(Node node){
        while(node.parent != null && node.call.severity < node.parent.call.severity) {
            swap(node, node.parent);
            //go to upper layer 爬塔
            node = node.parent;
        }
    }
    private void heapifyDown(Node node){
        while(node.left != null) {
            Node larger = node.left;
            if(node.right != null && node.right.call.severity < node.left.call.severity){
                larger = node.right;
            }
            if (node.call.severity <= larger.call.severity) break;
            swap(node, larger);
            //go to lower layer 坠机
            node = larger;
        }
    }
    private void swap(Node a, Node b){
        //swap content of two node 交换
        Call temp = a.call;
        a.call = b.call;
        b.call = temp;
    }
    private Node getNode(int index){
        //index become binary 0100111 0=left 1=right 二进制决定二分叉树的左右
        //   1
        // 2   3
        //4 5 6 7
        String path = Integer.toBinaryString(index);
        Node current = root;

        for(int i = 1; i < path.length(); i++){
            if(path.charAt(i) == '0') {
                current = current.left;
            }else{
                current = current.right;
            }
        }
        return current;
    }
    public boolean peak(){
        return size > 0;
    }
}