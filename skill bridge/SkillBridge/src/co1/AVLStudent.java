package co1;

import model.Student;

public class AVLStudent {

    class Node {

        Student student;
        int height;
        Node left, right;

        Node(Student student) {
            this.student = student;
            height = 1;
        }
    }

    private Node root;

    int height(Node n) {
        return n == null ? 0 : n.height;
    }

    int balance(Node n) {
        return n == null ? 0 :
                height(n.left) - height(n.right);
    }

    Node rightRotate(Node y) {

        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {

        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        return y;
    }

    public void insert(Student student) {
        root = insertRec(root, student);
    }

    private Node insertRec(Node node,
                           Student student) {

        if (node == null)
            return new Node(student);

        if (student.getStudentId()
                < node.student.getStudentId())
            node.left =
                    insertRec(node.left, student);

        else
            node.right =
                    insertRec(node.right, student);

        node.height =
                1 + Math.max(height(node.left),
                        height(node.right));

        int balance = balance(node);

        if (balance > 1)
            return rightRotate(node);

        if (balance < -1)
            return leftRotate(node);

        return node;
    }

    public void display() {
        inorder(root);
    }

    private void inorder(Node node) {

        if (node != null) {
            inorder(node.left);
            System.out.println(node.student);
            inorder(node.right);
        }
    }
}