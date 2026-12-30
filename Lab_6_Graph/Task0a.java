public class Task0a {

    public static void main(String [] args){
        int [][] adjMat = {
            {0, 1, 0, 0, 0, 1, 1}, 
            {1, 0, 1, 0, 0, 0, 1}, 
            {0, 1, 0, 1, 1, 1, 0}, 
            {0, 0, 1, 0, 1, 1, 0}, 
            {0, 0, 1, 1, 0, 1, 0}, 
            {1, 0, 1, 1, 1, 0, 1}, 
            {1, 1, 0, 0, 0, 1, 0}
        };

        System.out.println("Adjacency Matrix :");

        for(int i = 0; i < adjMat.length; i++){
            for(int j = 0; j < adjMat[0].length; j++){
                System.out.print(adjMat[i][j] + ", ");
            }
            System.out.println();
        }

        System.out.println();


        System.out.println("Maximum Degree : " + maxDegree(adjMat));
    }

    public static int maxDegree(int[][] matrix){
        int maxDegree = 0;

        for(int i = 0; i < matrix.length; i++){
            int degree = 0;
            for(int j = 0; j < matrix[0].length; j++){
                if (matrix[i][j] == 1) {
                    degree++;
                }
            }
            if (degree > maxDegree) {
                maxDegree = degree;
            }
        }
        return maxDegree;
    }
}