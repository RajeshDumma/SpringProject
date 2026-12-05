package car.Example.constructer.injection;

public class Car {

    private Specification specification;

    public Car(Specification specification) {
        this.specification = specification;
    }

    public void diaplayDetails(){
        System.out.println("carDetails: "+ specification.toString());
    }
}
