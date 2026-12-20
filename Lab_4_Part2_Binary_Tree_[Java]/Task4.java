//Assignment Task (must Submit)
// Complete the rangeSum method
public class Task4 {

    //===================================TASK#4======================
    // This method takes only three parameters
    // first one is the root of the given tree
    // second one the low range and third one is high range
    // You can use extra helper private static methods as per need
    public static Integer rangeSum( BSTNode root, Integer low, Integer high ){
        //TO DO
        if (root == null) {
            return 0;
        }

        Integer rootValue = (Integer) root.elem;

        if (rootValue < low) {
            return rangeSum(root.right, low, high);
        }

        if (rootValue > high) {
            return rangeSum(root.left, low, high);
        }

        return rootValue + rangeSum(root.left, low, high) + rangeSum(root.right, low, high); // remove this line
    }
    //===============================================================


}
