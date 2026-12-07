//Finds the fraction with the smallest denominator that is closer to pi than Zu Chongzhi's Milu approximation, 355/113.
public class EstimatingPi {

    public static void main(String[] args) {
        final Fraction MILU = new Fraction(355, 113);
        final double EPSILON = Math.abs(Math.PI - MILU.toDouble());

        Fraction approx = new Fraction(3, 1);

        while (Math.abs(Math.PI - approx.toDouble()) >= EPSILON) {
            if (approx.toDouble() < Math.PI) {
                // too small: make it bigger
                approx.setNum(approx.getNum() + 1);
            } else {
                // too big: make it smaller
                approx.setDenom(approx.getDenom() + 1);
            }
        }

        System.out.println("Milu:   " + MILU + " = " + MILU.toDouble());
        System.out.println("Better: " + approx + " = " + approx.toDouble());
        System.out.println("Pi:     " + Math.PI);
    }
}
