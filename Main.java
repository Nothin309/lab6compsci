public class Main {
    public static Car[] getCarByBrand(Car[] cars, String brand) {
        if (cars == null || brand == null) {
            return new Car[0];
        }

		//колво подх машин чтобы создать массив нужного размера
        int count = 0;
        for (Car car: cars) {
			if (car != null && brand.equals(car.getBrand())) {
				count++;
			}
        }

		Car[] result = new Car[count];
		int index = 0;
		for (Car car: cars) {
			if (car != null && brand.equals(car.getBrand())) {
				result[index++] = car;
			}
		}
		return result;
    }

    public static void main(String[] args) {
		Car car1 = new Car(1, "BMW", "X5", 2005, "Red", 1200, "ABC123");
		Car car2 = new Car(2, "Toyota", "Corolla", 2523, "Black", 15, "BCA123");
		Car car3 = new Car(3, "BMW", "X5", 2007, "Yellow", 1400, "DEB321");
		Car car4 = new Car(4, "Lada", "Niva", 2025, "Pink", 20, "ABE228");
		Car car5 = new Car(5, "BMW", "X6", 2013, "Jet Black", 120000, "NAB426");

		Car[] cars = {car1, car2, car3, car4, car5};

		Car[] bmws = getCarByBrand(cars, "BMW");
		System.out.println("Найдено машин BMW" + bmws.length);

		for (Car car: bmws) {
			System.out.println(car.getBrand() + " " + car.getModel());
		}
	}

}
