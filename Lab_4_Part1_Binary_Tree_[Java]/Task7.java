// Complete the levelSum method
//ASSIGNMENT TASK MUST SUBMIT
public class Task7 {

    //===================================TASK#6===================================
    // This method takes only 1 parameter which is root of the given tree
    // This method returns an Integer
    // At times you may need to typeCast root.elem to Integer
    // You can use extra helper private static methods with extra extra params as per need
    public static Integer levelSum( BTNode root ){
        //TO DO
        
        return calculateSum(root, 1); //remove this line once ready
    }

    private static Integer calculateSum(BTNode root, int level){
        if (root == null) {
            return 0;
        }

        if (level % 2 ==1) {
            return -(Integer)root.elem + calculateSum(root.left, level + 1) + calculateSum(root.right, level + 1);
        }else{
            return (Integer)root.elem + calculateSum(root.left, level + 1) + calculateSum(root.right, level + 1);
        }
    }
    //============================================================================

}
