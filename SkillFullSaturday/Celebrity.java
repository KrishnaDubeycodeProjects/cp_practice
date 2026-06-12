package SkillFullSaturday;

public class Celebrity {
    public static void main(String[] args) {
int[][] mat=  {
        {1,1,1},
        {0,1,1},
        {0,0,1}
};
        System.out.println(celebrity(mat));
    }
    public static int celebrity(int[][] mat){
        int start =0;
        for (int i = 0; i <mat.length; i++) {
            if(mat[i][start]==0)start =i;
        }
        for (int i = 0; i < mat.length; i++) {
            if(i!=start &&( mat[i][start]!=1 || mat[start][i]!=0))start =-1;
        }
        return start;
    }
}
