import java.util.Arrays;

class GC_A1_66_pract8
{
    int m;
    GC_A1_66_pract8(int m)
    {
        this.m = m + 1;
    }
    
    boolean found = true;
    void Mcolor(int k, int [][]G, int []x)
    {
        if (k == G.length){
            System.out.println("Solution is: ");
            for (int i = 0; i < G.length; i++)
            {
                System.out.print("Vertex " + (i + 1) + " ---> Color " + x[i] + "\n");
            }
            found = false;
        }
        while (found)
        {
            NextValue(k,G,x);
            if (x[k] == 0) return ;
            
            else {
                Mcolor(k+1,G,x);
            }
            
        }
    }

    void NextValue(int k, int [][]G,int []x)
    {
        while (true)
        {
            int i;
            x[k] = (x[k] +1 )% (m+1);
            if (x[k] == 0) return ;
            for (i = 0 ; i<G.length;i++)
            {
                if (G[k][i] != 0 && x[k] == x[i])
                {
                    break;
                }

            }
            if (i == G.length)
            {
                return;
            }
        }
    }
    public static void main(String [] args)
    {

        int[][] G = {
            {0, 1, 1, 1, 1},
            {1, 0, 1, 1, 1},
            {1, 1, 0, 1, 1},
            {1, 1, 1, 0, 1},
            {1, 1, 1, 1, 0},
        };
        
        int max =0;
        for (int j =0; j<G.length; j++)
        {
            int count =0;
            for (int i =0; i<G.length;i++)
            {
                if (G[j][i] == 1)
                {
                    count ++;
                }
            }
            if (count > max)
            {
                max = count;
            }
        }

        GC_A1_66_pract8 g = new GC_A1_66_pract8(max);
        int k=0;
        int []x = new int [G.length];
        g.Mcolor(k,G,x);
    }

}
