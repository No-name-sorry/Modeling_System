import Models.Model;
import Models.NotLinearModel;
import Models.LinearModel;

public class Main
{
    private static final int[] numSystems = {10, 50, 100, 200, 400, 800};
    private static final double SIMULATION_TIME = 10_000;
    private static final int DEVICE_COUNT = 2;
    private static final int cyclesPerTest = 4;

    public static void main( String[] args ) {

        for(int nSystems : numSystems) {
//            Model model = new LinearModel(nSystems, DEVICE_COUNT, false);
            Model model = new NotLinearModel(nSystems, DEVICE_COUNT, false);
            Runner runner = new Runner(model, SIMULATION_TIME, cyclesPerTest);
            long simulationTime = System.currentTimeMillis();
            runner.start();
            long simulationTimeEnd = System.currentTimeMillis();
            System.out.println("Global time for size: " + nSystems + ", time: " + ((simulationTimeEnd - simulationTime)) + " ms");
        }
    }
}
