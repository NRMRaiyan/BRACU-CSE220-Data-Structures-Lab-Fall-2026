//Assignment Task (must Submit)
// Complete the sumOfLeaves method
public class Task5 {

    //===================================TASK#5======================
    // This method takes only one parameter
    // it is root of the given tree
    // You can use extra helper private static methods as per need
    public static Integer mirrorSum( BSTNode root ){
        //TO DO
        if (root == null) {
            return 0;
        }

        return helperMirrorSum(root.left, root.right); // remove this line
    }

    private static Integer helperMirrorSum(BSTNode left, BSTNode right){
        if (left == null || right == null) {
            return 0;
        }

        return (Integer)left.elem + (Integer)right.elem + helperMirrorSum(left.left, right.right) + helperMirrorSum(left.right, right.left);
    }
    //===============================================================


}
