abstract class Pen {

    protected String color;
    protected PenTypeBehavior penBehavior;
    protected InkWriteBehavior inkBehavior;
    protected boolean isOpen;

    public Pen(String color,
               PenTypeBehavior penBehavior,
               InkWriteBehavior inkBehavior) {

        this.color = color;
        this.penBehavior = penBehavior;
        this.inkBehavior = inkBehavior;
    }

    public void write(String text) {
        if (!isOpen) {
            System.out.println("Pen is closed. Please open it before writing.");
            return;
        }
        inkBehavior.write(text);
    }

    public void refill(String color) {
        inkBehavior.refill(color);
    }

    public void open() {
        if (isOpen) {
            System.out.println("Pen is already open.");
            return;
        }
        penBehavior.open();
        isOpen = true;
    }

    public void close() {
        if (!isOpen) {
            System.out.println("Pen is already closed.");
            return;
        }
        penBehavior.close();
        isOpen = false;
    }
}