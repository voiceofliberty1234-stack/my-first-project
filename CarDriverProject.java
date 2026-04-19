    public static class Car {
        private String modelName;   
        private Float fuelQuantity; 
        private Driver driver = null; 

        
        public Car(String modelName, Float fuelQuantity) {
            this.modelName = modelName;
            this.fuelQuantity = fuelQuantity;
        }

        
        public void drive(Driver driver) {
            this.driver = driver;
            
            System.out.print("Ну что " + driver.getDriverName() + ", " + this.modelName + " отвезет тебя куда угодно");
        }

        // getters/setters
        public String getModelName() {
            return modelName;
        }

        public void setModelName(String modelName) {
            this.modelName = modelName;
        }

        public Float getFuelQuantity() {
            return fuelQuantity;
        }

        public void setFuelQuantity(Float fuelQuantity) {
            this.fuelQuantity = fuelQuantity;
        }

        public Driver getDriver() {
            return driver;
        }

        public void setDriver(Driver driver) {
            this.driver = driver;
        }
    }

    public static class Driver {
        private String driverName; 
        private Car car;           

        
        public Driver(String driverName, Car car) {
            this.driverName = driverName;
            this.car = car;
        }

        
        public void driveByCar() {
            float fuel = (car.getFuelQuantity() != null) ? car.getFuelQuantity() : 0f;

            if (fuel == 0f) {
                System.out.println("Сегодня я никуда не поеду");
                return;
            }

            if (fuel < 10f) {
                System.out.println("Ох, доехать бы до заправки");
                car.drive(this);
            } else { // fuel > 10
                System.out.println("Вроде права не забыл, ну поехали");
                car.drive(this);
            }
        }

        
        public String getDriverName() {
            return driverName;
        }

        public void setDriverName(String driverName) {
            this.driverName = driverName;
        }

        public Car getCar() {
            return car;
        }

        public void setCar(Car car) {
            this.car = car;
        }
    }
