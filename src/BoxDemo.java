public class BoxDemo {
    public static void main(String[] args) {
        Box mybox1 = new Box();
        Box mybox2 = new Box();
        //double vol;

        //assigning values to mybox1 instance variables
        mybox1.width=2;
        mybox1.height=3;
        mybox1.depth=4;

        //assigning values to mybox2 instance variables
        mybox2.width=5;
        mybox2.height=2;
        mybox2.depth=5;

        //display the volume of the first box
        //vol = mybox1.volume();
        System.out.println("Volume is " + mybox1.volume());

        //display the volume of the second box
        //vol = mybox2.volume();
        System.out.println("Volume is " + mybox2.volume());
    }
}
