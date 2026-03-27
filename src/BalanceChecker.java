public class BalanceChecker {

    private static final int LIMIT = 40;

    public static boolean isGameOver(Block current, Block prev){

        if(prev == null) return false;

        int diff = Math.abs(current.getX() - prev.getX());

        return diff > LIMIT;
    }
}