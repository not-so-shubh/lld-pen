public class Main {

    public static void main(String[] args) {

        PenCreation request = new PenCreation(PenType.CAPPED, InkType.GEL, "Blue");

        Pen pen = PenFactory.createPen(request);

        pen.open();
        pen.write("Hello");
        pen.close();
        pen.refill("blue");
    }
}