import Models.Model;

public class Runner {
    private final Model model;
    private final double time;
    private final int runNumber;

    public Runner(Model model, double simulationTime, int runNumber) {
        this.model = model;
        this.time = simulationTime;
        this.runNumber = runNumber;
    }

    public void start() {
        for(int i = 0; i < runNumber; i++) {
            model.initialize();
            long start = System.currentTimeMillis();
            model.go(this.time);
            System.out.println("Cycle №" + (i+ 1) + ", time: " + (System.currentTimeMillis() - start) + "ms");
        }
    }
}