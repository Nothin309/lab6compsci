public class Main {
  //   public static Car[] getCarByBrand(Car[] cars, String brand) {
  //       if (cars == null || brand == null) {
  //           return new Car[0];
  //       }
  //
		// //колво подх машин чтобы создать массив нужного размера
  //       int count = 0;
  //       for (Car car: cars) {
		// 	if (car != null && brand.equals(car.getBrand())) {
		// 		count++;
		// 	}
  //       }
  //
		// Car[] result = new Car[count];
		// int index = 0;
		// for (Car car: cars) {
		// 	if (car != null && brand.equals(car.getBrand())) {
		// 		result[index++] = car;
		// 	}
		// }
		// return result;
  //   }

    public static Car[] getCarByBrandAndYearsOperational(Car[] cars, String brand, int years) {
		if (cars == null || brand == null) {
			return new Car[0];
		}

		int currentYear = 2025;

		int count = 0;
        for (Car car: cars) {
			if (car != null && brand.equals(car.getBrand())) {
				int age = currentYear - car.getYear();
				if (age >= years) {
					count++;
				}
			}
        }

		Car[] result = new Car[count];
		int index = 0;
		for (Car car: cars) {
			if (car != null && brand.equals(car.getBrand())) {
				int age = currentYear - car.getYear();
				if (age >= years) {
					result[index++] = car;
				}
			}
		}

		return result;

    }

    public static void main(String[] args) {
		Car car1 = new Car(1, "BMW", "X5", 2005, "Jet Red", 120000, "ABC123");
		Car car2 = new Car(2, "Toyota", "Corolla", 1999, "Jet Red", 120000, "ABC123");
		Car car3 = new Car(3, "BMW", "X5", 2007, "Jet Red", 120000, "ABC123");
		Car car4 = new Car(4, "Lada", "Niva", 2025, "Jet Red", 120000, "ABC123");
		Car car5 = new Car(5, "BMW", "X6", 2013, "Jet Red", 120000, "ABC123");
		Car car6 = new Car(6, "Lada", "Vesta", 1999, "Jet Black", 120000, "ABC123");
		Car car7 = new Car(7, "Lada", "Largus", 2001, "Jet Black", 120000, "ABC123");
		Car car8 = new Car(8, "Toyota", "Camry", 2015, "Jet Black", 120000, "ABC123");
		Car car9 = new Car(9, "Honda", "Civic", 2019, "Jet Black", 120000, "ABC123");
		Car car10 = new Car(10, "BMW", "M3", 2009, "Jet Black", 120000, "ABC123");


		Car[] cars = {car1, car2, car3, car4, car5, car6, car7, car8, car9, car10};

		// Car[] bmws = getCarByBrand(cars, "BMW");
		// System.out.println("Найдено машин BMW" + bmws.length);
		// for (Car car: bmws) {
		// 	System.out.println(car.getBrand() + " " + car.getModel());
		// }

		//для фильтра лет эксплуатации

		Car[] bmws = getCarByBrandAndYearsOperational(cars, "BMW", 15);
		System.out.println("Найдено машин BMW (>15 лет эксплуатации) " + bmws.length);
		for (Car car: bmws) {
			System.out.println(car.getBrand() + " " + car.getModel() + " год выпуска: " + car.getYear());
		}


	}

}
