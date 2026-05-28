package Review.Practice.P7;

public class LapTracker {
    private int freq;
    private int numCalls;
    private int numLaps;

    public LapTracker(int freq){
        this.freq=freq;
        numCalls=0;
        numLaps=0;
    }
    public int addLaps(int laps){
        if(numLaps==freq){
            numLaps=0;
            numCalls=0;
        }
        numLaps+=laps;

        return freq;
    }
}
