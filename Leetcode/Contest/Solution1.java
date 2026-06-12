package Leetcode.Contest;

public class Solution1 {
    public static void main(String[] args) {
        System.out.println(countLocalMaximums(new int[][]{
                {0,0,2,0},{2,0,1,1}
        }));
    }


    public static int countLocalMaximums(int[][] matrix) {
        int ans=0;
        boolean[][] found = new boolean[matrix.length][matrix[0].length];
        for(int i =0 ; i<matrix.length ; i++){
            for(int j =0 ; j<matrix[0].length ;j++){

                if(matrix[i][j]!=0 && !found[i][j]){
                    boolean d= false;

                    for(int irow = Math.max(0,i-matrix[i][j]) ;irow<matrix.length && irow<=Math.min(matrix.length-1,matrix[i][j]+i) ;irow++ ){
                        for(int ik =j; ik<=Math.min(matrix[i][j]+j,matrix[0].length-1) ;ik++){
                            if ((Math.abs(ik - j) != matrix[i][j] || Math.abs(irow-i) != matrix[i][j]) && matrix[irow][ik] > matrix[i][j]) {
                                d = true;
                                break;
                            }
                            else if (((Math.abs(ik - j) <= matrix[irow][ik]) && Math.abs(irow - i) <= matrix[irow][ik]) &&
                                    (Math.abs(ik - j) != matrix[irow][ik] || Math.abs(irow - i) != matrix[irow][ik])
                                    && matrix[irow][ik] < matrix[i][j]) {
                                found[irow][ik] = true;

                            }
                        }

                        for(int ik =j; ik>=0 && ik>=Math.max(j-matrix[i][j],0) ;ik--){
                            if ((Math.abs(ik - j) != matrix[i][j] || Math.abs(i - irow) != matrix[i][j]) && matrix[irow][ik] > matrix[i][j]) {
                                d = true;
                                break;
                            } else   if ((Math.abs(ik - j) <= matrix[irow][ik] && Math.abs(irow - i) <= matrix[irow][ik]) && (Math.abs(ik - j) != matrix[irow][ik] || Math.abs(irow - i) != matrix[irow][ik]) && matrix[irow][ik] < matrix[i][j]) {
                                found[irow][ik] = true;

                            }
                        }
                    }

                    if(!d)ans++;

                }
            }
        }
        return ans;
    }
}
