public class BinarySearchTree {
    Node root;
    public BinarySearchTree() {
        root = null;
    }
    private static Node insert(Node n,int data){
        if (n == null){
            return new Node(data);
        }
        if (data < n.data){
            n.left=insert(n.left,data);
        }
        else if (data > n.data){
            n.right=insert(n.right,data);
        }
        return n;

    }
    public void insert(int data){
        root = insert(root,data);
    }
    private void preOrderTraverse(Node node){
        if(node == null) return;
        System.out.print(node.data+" ");
        preOrderTraverse(node.left);
        preOrderTraverse(node.right);

    }
    public void preOrderTraverse(){
        preOrderTraverse(root);
    }
    private void inOrderTraverse(Node node){
        if(node == null) return;
        inOrderTraverse(node.left);
        System.out.print(node.data+" ");
        inOrderTraverse(node.right);
    }
    public void inOrderTraverse(){
        inOrderTraverse(root);
    }
    private void postOrderTraverse(Node node){
        if(node == null) return;
        postOrderTraverse(node.left);
        postOrderTraverse(node.right);
        System.out.print(node.data+" ");
    }
    public void postOrderTraverse(){
        postOrderTraverse(root);
    }
    private boolean search(Node node,int data){
        if(node == null) return false;
        if(node.data == data){
            return true;
        }
        else if(data < node.data){
            return search(node.left,data);
        }

            return search(node.right,data);


}
private int max(Node node){
        while(node.right != null){
            node = node.right;

        }
        return node.data;
}
public  int max(){
        return max(root);
}
private int min(Node node){
        while(node.left != null){
            node = node.left;
        }
        return node.data;
}
public int min(){
        return min(root);
}

public boolean search(int data){
        return search(root,data);
}


private Node delete(Node r,int data){

        if(r == null) return null;
        if(data>r.data){
            r.right=delete(r.right,data);
        } else if (data < r.data) {
            r.left=delete(r.left,data);
        }
        else
        {
            if(r.left==null &&  r.right==null){
                r=null;
            }
            else if(r.left==null && r.right!=null){
                r.data=r.right.data;
                r.right=null;
            }
            else if(r.right==null &&r.left!=null){
                r.data=r.left.data;
                r.left=null;
            }
            else{
                int maxNum=max(r.left) ;
                r.data=maxNum;
                r.left=delete(r.left,maxNum);

            }
        }


    return r;
}
public void delete(int data){
        root=delete(root,data);
}
}
