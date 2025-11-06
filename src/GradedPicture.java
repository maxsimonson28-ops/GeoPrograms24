public class GradedPicture extends World {
    int grass;
    int randomvalue;
    int size;

    public void go() {
        blade();
        int x;
        sky();
        sqr(100);
        tri(105);

    }

    public void blade() {     //this is a method that draws the blades of grass
        plane.pausetime = 0;
        plane.setColor(0, 200, 0);
        for (int x = 0; x < 1000; x = x + 10) {   //this loop draws each blade over and over and moves it to the right
            plane.isTrail = true;
            plane.trailWidth = 10;
            plane.teleport(x, 617);

            plane.move(200);
        }
    }

    public void sky() {
        plane.pausetime = 0;
        plane.setColor(0, 0, 200);
        for (int x = 0; x < 1000; x = x + 1) {
            for (int y = 0; y < 100; y = y + 1) {
                plane.isTrail = true;
                plane.teleport(x, y);
                if (x < 850 && y <= 250) {
                    plane.setColor(0, 0, 200);
                    plane.move(100);
                } else {
                    plane.setColor(255, 255, 0);
                    plane.move(100);


                }
            }
        }
        for (int x = 0; x < 40; x++) {
            randomvalue = plane.random(0, 10);
            if (randomvalue < 3) {
                plane.isTrail = true;
                plane.trailWidth = 4;
                plane.setColor(255, 255, 255);
                plane.teleport(plane.random(0, 850), plane.random(0, 125));
                plane.move(10);
                plane.turn(45);
                plane.move(10);
                plane.trailWidth = 5;
            }
        }
    }

    public void sqr(int size) {
        plane.teleport(144,517);
        plane.pausetime = 1;
        plane.trailWidth = 10;
        plane.setColor(3, 3, 3);
        plane.startingAngle(90);
        plane.isTrail = true;
        plane.move(size);
        plane.turn(90);
        plane.move(size);
        plane.turn(90);
       // plane.trailWidth = width;
        plane.move(size);
        plane.turn(90);
        //plane.trailWidth = width;

        //plane.trailWidth = width;




    }

    public void tri(int size) {
        plane.teleport(244,517);
        plane.pausetime = 1;
        //plane.trailWidth = width;
        plane.setColor(2, 2, 2);
        plane.startingAngle(270);

        plane.turn(25);
        plane.move(size);
        plane.turn(125);
        plane.move(size);
        plane.turn(120);
        plane.move(size);
    }
}