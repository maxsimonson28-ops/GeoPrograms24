public class A1_HowToMove extends World {

   int width;
   int redColor;
   int greenColor;
   int blueColor;

    public void go() {
        redColor = plane.random(1,255);
        greenColor = plane.random(1,255);
        blueColor = plane.random(1,255);
        width = plane.random(1,10);
        sqr(100);
        sqr(55);
        sqr(200);
        tri(12);
        tri(120);
        tri(212);

    //parameter is a variable inside parenthesis

    }

    public void sqr(int size){

        plane.pausetime = 1;
        plane.trailWidth = width;
        plane.setColor(redColor,greenColor,blueColor);
        plane.startingAngle(45);
        plane.isTrail = true;
        plane.move(size);
        plane.turn(45);
        plane.move(size);
        plane.turn(90);
        plane.trailWidth = width;
        plane.move(size);
        plane.turn(90);
        plane.trailWidth = width;
        plane.move(size);
        plane.turn(90);
        plane.trailWidth = width;
        plane.move(size);
        plane.turn(90);

    }

    public void tri(int size){
        plane.pausetime = 1;
        plane.trailWidth = width;
        plane.setColor(redColor,greenColor,blueColor);
        plane.move(size);
        plane.turn(90);
        plane.move(size);
        plane.turn(25);
        plane.move(size);
        plane.turn(125);
        plane.move(size);
        plane.turn(120);
        plane.move(size);

    }
}

