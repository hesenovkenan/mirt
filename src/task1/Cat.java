package task1;

public class Cat {
    public String name;
    public int age;
    public boolean cinsdir;

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", cinsdir=" + cinsdir +
                '}';
    }

    public Cat(String name, int age, boolean cinsdir){
        this.name=name;
        this. age=age;
        this.cinsdir=cinsdir;

    }
}
