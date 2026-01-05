class VehicleSpeed {
int getMaxSpeed() {
return 0;
} }
class Car extends Vehicle {
@Override
int getMaxSpeed() {
return 180;
} }
class Bike extends Vehicle {
@Override
int getMaxSpeed() {
return 120;
} }
class Truck extends Vehicle {
@Override
int getMaxSpeed() {
return 80;
} }
public class VehicleSpeed {
public static void main(String[] args) {
Vehicle car = new Car();
Vehicle bike = new Bike();
Vehicle truck = new Truck();
System.out.println("Car Maximum Speed: " +
car.getMaxSpeed() + " km/h");
System.out.println("Bike Maximum Speed: " +
bike.getMaxSpeed() + " km/h");
System.out.println("Truck Maximum Speed: " +
truck.getMaxSpeed() + " km/h");
}
}