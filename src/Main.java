//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    BinarySearchTree bst = new BinarySearchTree();
    bst.insert(15);
    bst.insert(20);
    bst.insert(10);
    bst.insert(9);
    bst.insert(12);
    bst.insert(18);
    bst.insert(25);
    bst.insert(18);
    bst.insert(19);
    bst.preOrderTraverse();
    System.out.println();
//    bst.delete(20);
//    bst.delete(25);
//    bst.delete(9);
//    bst.delete(18);

    bst.preOrderTraverse();



}
