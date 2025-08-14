public class Main {


    public static void main(String[] args) {
        boolean isSunny = true;
        boolean isWarm = false;
        System.out.println("Go outside?" + (isSunny && isWarm));
        System.out.println("Stay in?" + !(isSunny && isWarm));



        int a = 5, b = 10;

        System.out.println("Equal?" + (a == b));
        System.out.println("Not Equal  ?" + (a != b));
        System.out.println("Greater  " + (a > b));
        System.out.println("Less or Equal?  " + (a <= b));


        int grade = 87;
        String result = (grade >= 70) ? "Pass" : "Fail";
        System.out.println(result);

        System.out.println("Eligible? " + canVote(20, true));   // true
        System.out.println("Eligible? " + canVote(16, true));   // false
    }

    private static boolean canVote(int age, boolean isCitizen) {
        return age >= 18 && isCitizen;
    }


}


