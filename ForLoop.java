public class ForLoop {
    public static void main(String[] args) {


        /**
         * for (int i=0;i<4;i++){
         * 
         * }
         * 
         * in the above code it first initiate the value i then checks the condition
         * later it executes the block after that it will increments the i value 
         */

        for(int i=0;i<4;i++){ // incrementing i from 0 to 4
           System.out.println("Incrementing "+i);
        }

        System.out.println("");

        for (int i=4;i>=1;i--){ // decrementing
            System.out.println("Decrementing "+i);
        }

        // need to a days in a week(7) as well as hours(24) in a day

        for(int i= 0;i<7;i++){ // days in a week

            System.out.println("day -->"+i);

            for (int j=0;j<9;j++){  // hours in a day
                System.out.println("hours------>"+j);
            }

        }

        // what if we are calculating a number while printing by string in it

        System.out.println("hello "+10+1);// hello 101 

        // because if we try to do like above example it will concat the values rather than calculating it

        // to perform a mathematical operation while printing we need to wrap that in closed brackets() like below

        System.out.println("mathamatics "  + (10+1)); // mathamatics 11
        
      int i,j;
      i = 100;
      j=300;
      while(++i<--j);
    System.out.println(i);
      


    }
}
