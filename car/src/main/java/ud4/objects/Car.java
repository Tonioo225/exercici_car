package ud4.objects;

public class Car {

    private String plate;
    private int speed;
    private int kilometers;

    public Car(String plate) {
        this.plate = plate;
        this.speed = 0;
        this.kilometers = 0;
    }
    public Car(String plate, int kilometers) {
        this.plate = plate;
        this.speed = 0;
        this.kilometers = kilometers;
    }

    public void accelerate(int speed){
        this.speed += speed;
    }

    public void accelerate(){
        this.speed += 5;
    }

    public void drive(){
        drive(3600);
    }

    public void decelerate_car(int speed){
        this.speed -= speed;

        if(this.speed < 0){
            this.speed = 0;
        }
    }

    public void decelerate_Car(){
        decelerate(5);
    }

    public void drive(int seconds){
        this.kilometers += (this.speed * seconds) / 3600;
    }

    public void decelerate(int speed){
        this.speed -= speed;
        if(this.speed < 0){
            this.speed = 0;
        }
    }

    public void decelerate(){
        decelerate(5);
    }

    public String getPlate() {
        return plate;
    }

    public int getSpeed() {
        return speed;
    }

    public int getKilometers() {
        return kilometers;
    }
}