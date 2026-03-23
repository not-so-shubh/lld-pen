class PenCreation {
    private PenType penType;
    private InkType inkType;
    private String color;

    public PenCreation(PenType penType, InkType inkType, String color) {
        this.penType = penType;
        this.inkType = inkType;
        this.color = color;
    }

    public PenType getPenType() {
        return penType;
    }

    public InkType getInkType() {
        return inkType;
    }

    public String getColor() {
        return color;
    }
}