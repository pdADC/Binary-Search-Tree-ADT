package BinarySearchTree;

import javax.annotation.processing.Completion;

public class BinarySearchTree<T extends Comparable<T>> {
    private TreeNode<T> root;

    public BinarySearchTree(){this.root=null;}

    public TreeNode<T> getRoot(){
        return root;
    }
    public void setRoot(TreeNode<T> root){
        this.root = root;
    }

    //============add with loop============
    public TreeNode<T> insert(TreeNode<T> root, T data){
        //TH1: root=null
        if(root == null){
            root = new TreeNode<>(data);
            setRoot(root);
            return root;
        }
        else{
            TreeNode<T> temp=root;
            while(true){
                if (data.compareTo(temp.getData())>0){
                    if(temp.getRight() == null){
                        temp.setRight(new TreeNode<>(data));
                        break;
                    }
                    else{
                        temp=temp.getRight();
                    }
                }
                else if(data.compareTo(temp.getData())<0){
                    if(temp.getLeft() == null){
                        temp.setLeft(new TreeNode<>(data));
                        break;
                    }
                    else{temp=temp.getLeft();}
                }
                else{
                    System.out.println("Duplicate value");
                }
            }
            return root;
        }
    }
    //=========add with Recursion===========
    public TreeNode<T> insertRecursive(TreeNode<T> root, T data){
        if(root == null){
            root = new TreeNode<>(data);
            setRoot(root);
            return root;
        }
        if(data.compareTo(root.getData())<0){
            if(root.getLeft() == null){
                root.setLeft(new TreeNode<>(data));
            }
            else{
                insertRecursive(root.getLeft(),data);
            }
        }
        else if(data.compareTo(root.getData())>0){
            if(root.getRight() == null){
                root.setRight(new TreeNode<>(data));
            }
            else{
                insertRecursive(root.getRight(),data);
            }
        }
        else {
            System.out.println("Duplicate value");
        }
        return root;
    }
    //=============Delete===========
    public TreeNode<T> findLeftMostNode(TreeNode<T> root){
        if(root == null){return null;}
        TreeNode<T> leftMost=root;
        while (leftMost.getLeft()!=null){
            leftMost=leftMost.getLeft();
        }
        return leftMost;
    }
    public TreeNode<T> delete(TreeNode<T> root, T key){
        if (root == null){
            return null;
        }
        // B1 xác định node cần xóa
        if(key.compareTo(root.getData())<0){
            root.setLeft(delete(root.getLeft(),key));
        }
        else if(key.compareTo(root.getData())>0){
            root.setRight(delete(root.getRight(),key));
        }
        //B2 xóa node
        else{
            //TH1 node cần xóa là lá
            if(root.getLeft() == null && root.getRight() == null){return null;}
            //TH2 chỉ có 1 con bên trái
            if (root.getLeft()!=null && root.getRight()==null){return root.getLeft();}
            //TH2 chỉ có 1 con bên phải
            if(root.getRight()!=null && root.getLeft()==null) {return root.getRight();}
            //TH3 có cả 2 con
            TreeNode<T> leftMost=findLeftMostNode(root.getRight());
            root.setData(leftMost.getData());
            root.setRight(delete(root.getRight(),leftMost.getData()));
        }
        return root;
    }
    //===========search============
    public TreeNode<T> Search(TreeNode<T> root, T key){
        if(root == null){return null;}
        if(key.compareTo(root.getData())<0){
            return Search(root.getLeft(),key);
        }
        else if(key.compareTo(root.getData())>0){
            return Search(root.getRight(),key);
        }
        else {
            return root;
        }
    }
    //=============Traverse=============
    public void PreOrder(TreeNode<T> currentNode){
        //Node -> L-> R
        if(currentNode == null){return;}
        System.out.println(currentNode.getData()+" ");
        PreOrder(currentNode.getLeft());
        PreOrder(currentNode.getRight());
    }
    public void InOrder(TreeNode<T> currentNode){
        // L -> Node -> R
        if(currentNode == null){return;}
        InOrder(currentNode.getLeft());
        System.out.println(currentNode.getData()+" ");
        InOrder(currentNode.getRight());
    }
    public void PostOrder(TreeNode<T> currentNode){
        // L -> R -> Node
        if(currentNode == null){return;}
        PostOrder(currentNode.getLeft());
        PostOrder(currentNode.getRight());
        System.out.println(currentNode.getData()+" ");
    }
}
