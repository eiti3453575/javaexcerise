public class mat2 {
    public static void main(String[] args) {
        int[][]table={{17, 24, 1, 8, 15},
                      {23, 5, 7, 14, 16},
                      {4, 6, 13, 20, 22},
                      {10, 12, 14, 21, 3},
                      {11, 18, 25, 2, 9}};
       boolean ismagic=true;
       int magicsum=0;
        for (int col = 0; col <table[0].length ; col++) {
            magicsum+=table[0][col];
        }
       for (int row=0;row< table.length;row++) {
       int sum=0;
           for (int col = 0; col <table[row].length ; col++) {
           sum+=table[row][col];
           }
        if (sum!=magicsum) {
        ismagic=false;
        break;
}
       }
        for (int col = 0; col <table[0].length ; col++) {
            int colsum=0;
            for (int row = 0; row < table.length ; row++) {
                colsum+=table[row][col];
            }
            if(colsum!=magicsum) {
                ismagic=false;
                break;
            }
        }
        int slant=0;
        for (int i = 0; i <table.length ; i++) {
            slant+=table[i][i];
        }
       if (slant!=magicsum){
           ismagic=false;
       }
       int secsant=0;
        for (int i = 0; i < table.length ; i++) {
            secsant+=table[i][table.length-1-i];
        }
        if (secsant!=magicsum){
            ismagic=false;
        }
        if (ismagic){
              System.out.println("magic");
        }else {
          System.out.println("not magic");
        }


    }
}
