public class B0_BasicLoop extends World {
int red;
int blue;
int green;

    public void go() {
        plane.pausetime = 0;
        for (int y = 0; y < 3;  y++) {
            for (int x = 0; x < 3; x = x+ 1) {
                System.out.println("x: " + x);
                red = 0;
                blue = 255 - y * 50;
                green = y + 60;
                plane.startingAngle(0);
                plane.setColor(red, green, blue);
                plane.teleport(300+120*x,100+y*120);
                plane.square(100);
                plane.isTrail = false;
                plane.move(100);
                plane.isTrail = true;
                plane.teleport(300+100*x,250);


            }
        }
    }
}