//Assignment Task (must Submit)
// Complete the isBST method
public class Task6 {

    //===================================TASK#6======================
    // This method takes only one parameter
    // it is root of the given tree
    // You can use extra helper private static methods as per need
    public static Boolean isBST( BSTNode root ){
        //TO DO
        return helperCheckBST(root, 0, 0, false, false); // remove this line
    }

    private static boolean helperCheckBST(BSTNode root, int min, int max, boolean hasMin, boolean hasMax){
        if (root == null) {
            return true;
        }

        Integer rootValue = (Integer) root.elem;

        if (hasMin && rootValue <= min) {
            return false;
        }

        if (hasMax && rootValue >= max) {
            return false;
        }

        return helperCheckBST(root.left, min, rootValue, hasMin, true) && helperCheckBST(root.right, rootValue, max, true, hasMax);
    }
    //===============================================================

}
