public class Test {
    public static void main(String[] args) {
        Tree234 tree = new Tree234();
        
        print("\nInserting values: 50, 30, 70, 10, 40, 60, 80");
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(10);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);
        
        print("\nTree structure:");
        tree.displayTree();
        
        print("\n");
        tree.inorderTraversal();
        
        print("\n\nAdding more values: 20, 90");
        tree.insert(20);
        tree.insert(90);
        
        print("\nUpdated tree structure:");
        tree.displayTree();
        
        print("\nUpdated In order Traversal:");
        tree.inorderTraversal();
        
        print("\n\nValues are in ascending order");
    }
    public static void print(String s) {
        System.out.println(s);
    }
}