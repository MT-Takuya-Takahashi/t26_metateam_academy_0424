package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
            int Taijyu =10;
            int N = 30;
            int Taijyu2 = N - Taijyu;
            System.out.println(Taijyu2);

        // 問2
            int n = 50;
            int m = 3;
            int p = 10;
            int res = n%(m*p);
            System.out.println(res);

        // 問3
        String[] mc={"book","pen","car","computer"};
        int max =mc[0].length();
        int min =mc[0].length();

            for(int i=0;i<mc.length;i++){
                if(mc[i].length()>max){
                    max=mc[i].length();
                    }

                else if(mc[i].length()<min){
                    min=mc[i].length();
                    }

                 }

                 int resu=0;
                 resu=max-min;
                 System.out.println(resu);


         }
        

    }

