package task3;

public class Restangle {
    public int length;
    public int weigth;

    public Restangle(int length, int weigth){
        this.length=length;
        this.weigth=weigth;

    }
    public int  calculateArea(){
    return length*weigth;


    }

    @Override
    public String toString() {
        return "Restangle{" +
                "length=" + length +
                ", weigth=" + weigth +
                '}';

    }
}
