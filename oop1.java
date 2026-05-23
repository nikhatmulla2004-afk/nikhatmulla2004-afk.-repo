import javax.print.attribute.standard.ColorSupported;
import javax.sound.sampled.SourceDataLine;
my car{

    car(){
        this.color = "black";
        this.model = "BMW";
        this.year = "2004";
    }

    car(String c, String m, String y){
        this.color = c;
        this.model = m;
        this.year = y;
    }

    car(car c){
        this.color = c.color;
        this.model = c.model;
        this.year = c.year;
    }
    public void display(){
        System.out.println("info about car");
        System.out.println("car color:" + this.color);
        System.out.println("car model:" + this.model);
        System.out.println("car year:" + this.year);
    }

}