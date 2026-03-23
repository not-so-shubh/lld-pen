public class PenFactory {

    public static Pen createPen(PenCreation request) {

        PenTypeBehavior penBehavior = switch (request.getPenType()) {

            case CAPPED -> new cappedPenBehavior();
            case CLICKING -> new clickingPenBehavior();
        };

        InkWriteBehavior inkBehavior = switch (request.getInkType()) {

            case GEL -> new GellInk();
            case BALLPOINT -> new BallpointInk();
            case FOUNTAIN -> new FountainInk();
        };

        return new BasicPen(
                request.getColor(),
                penBehavior,
                inkBehavior
        );
    }
}
