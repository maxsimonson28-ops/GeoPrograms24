public class ExitTicket extends World {
    public int distance;

    public void go() {
        distance = plane.random(1, 100);
        plane.isTrail = true;
        plane.move(distance);


        for (int y = 1; y < 5; y = y + 1) {
            plane.move(distance);
            plane.turn(90);


        }

    }
}
