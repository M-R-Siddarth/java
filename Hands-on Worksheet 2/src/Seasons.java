class Seasons {
    public static void main(String[] args) {
        int M = Integer.parseInt(args[0]);
        int D = Integer.parseInt(args[1]);

        if ((M == 3 && D >= 21) || (M > 3 && M < 6) || (M == 6 && D <= 20))
            System.out.println("Spring");
        else if ((M == 6 && D >= 21) || (M > 6 && M < 9) || (M == 9 && D <= 22))
            System.out.println("Summer");
        else if ((M == 9 && D >= 23) || (M > 9 && M < 12) || (M == 12 && D <= 21))
            System.out.println("Fall");
        else
            System.out.println("Winter");
    }
}
