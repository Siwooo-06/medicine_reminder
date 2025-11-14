package com.example.medicine_reminder;

import java.util.ArrayList;
import java.util.List;

class AVLNode {
    Medicine medicine;
    AVLNode left, right;
    int height;

    AVLNode(Medicine medicine) {
        this.medicine = medicine;
        this.height = 1;
    }
}

public class AVLTree {
    private AVLNode root;

    private int height(AVLNode node) {
        return node == null ? 0 : node.height;
    }

    private int getBalance(AVLNode node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    private AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    private AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    public void insert(Medicine medicine) {
        root = insert(root, medicine);
    }

    private AVLNode insert(AVLNode node, Medicine medicine) {
        if (node == null) return new AVLNode(medicine);

        // Order by time (HH:mm)
        if (medicine.time.compareTo(node.medicine.time) < 0) {
            node.left = insert(node.left, medicine);
        } else {
            node.right = insert(node.right, medicine);
        }

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);

        // Rotations
        if (balance > 1 && medicine.time.compareTo(node.left.medicine.time) < 0)
            return rightRotate(node);
        if (balance < -1 && medicine.time.compareTo(node.right.medicine.time) > 0)
            return leftRotate(node);
        if (balance > 1 && medicine.time.compareTo(node.left.medicine.time) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (balance < -1 && medicine.time.compareTo(node.right.medicine.time) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Return sorted list (in-order)
    public List<Medicine> toList() {
        List<Medicine> list = new ArrayList<>();
        inOrder(root, list);
        return list;
    }

    private void inOrder(AVLNode node, List<Medicine> list) {
        if (node != null) {
            inOrder(node.left, list);
            list.add(node.medicine);
            inOrder(node.right, list);
        }
    }
}

