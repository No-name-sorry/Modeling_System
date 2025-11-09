package universal.util;
import java.util.Random;

public class FunRand {
    public static double Exp(double timeMean) {
        double a = 0;
        while (a == 0) {
            a = Math.random();
        }
        a = -timeMean * Math.log(a);
        return a;
    }

    public static double Unif(double timeMin, double timeMax) {
        double a = 0;
        while (a == 0) {
            a = Math.random();
        }
        a = timeMin + a * (timeMax - timeMin);
        return a;
    }

    public static double Norm(double timeMean, double timeDeviation) {
        double a;
        Random r = new Random();
        a = timeMean + timeDeviation * r.nextGaussian();
        return a;
    }

    public static double Erlang(double timeMean, int k) {
        double lambda = k / timeMean;
        double sum = 0;
        for (int i = 0; i < k; i++) {
            sum += Exp(1.0 / lambda);
        }
        return sum;
    }
}