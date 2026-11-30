public class Point {

    public int x;
    public int y;


    public class MyClass {

        static void main() {


            Rectangle rect = new Rectangle();
            rect.topLeft.x = 0;
            rect.topLeft.y = 0;
            rect.bottomRight.x = 100;
            rect.bottomRight.y = 100;

            System.out.println(rect.topLeft.x + " " +
                    rect.topLeft.y + " " +
                    rect.bottomRight.x + " " +
                    rect.bottomRight.y); // 0 0 100 100


        }

       static class Rectangle {

            public Point topLeft = new Point();
            public Point bottomRight = new Point();
        }

    }


}
