public class Train {
    private int trainId;
    private String trainName;
    private String source;
    private String destination;
    private int totalSeat;
    private int availSeat;

    public Train(int trainId, String trainName, String source, String destination, int totalSeat) {
        this.trainId = trainId;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.totalSeat = totalSeat;
        this.availSeat = totalSeat;
    }

    public int getTrainId() {
        return trainId;
    }

    public void setTrainId(int trainId) {
        this.trainId = trainId;
    }

    public String getTrainName() {
        return trainName;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getTotalSeat() {
        return totalSeat;
    }

    public void setTotalSeat(int totalSeat) {
        this.totalSeat = totalSeat;
    }

    public int getAvailSeat() {
        return availSeat;
    }

    public void setAvailSeat(int availSeat) {
        this.availSeat = availSeat;
    }

    public boolean bookSeat(int count){
        if(count <= availSeat){
            availSeat -= count;
            return true;
        }
        return false;
    }
    public void cancelSeat(int count){
        availSeat +=  count;
    }

    @Override
    public String toString() {
        return trainId +" | "+trainName+" | "+source+" --> "+destination +" Seats Available: "+availSeat;
    }
}
