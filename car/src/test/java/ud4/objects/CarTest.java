package ud4.objects;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class CarTest {

    @Nested
    @DisplayName("Constructores de Car")
    class ConstructorTests {

        @Test
        @DisplayName("Constructor amb només matrícula")
        void testConstructorPlate() {

            Car car = new Car("1234ABC");

            assertAll(
                    () -> assertEquals("1234ABC", car.getPlate()),
                    () -> assertEquals(0, car.getSpeed()),
                    () -> assertEquals(0, car.getKilometers())
            );
        }

        @Test
        @DisplayName("Constructor amb matrícula i quilòmetres")
        void testConstructorPlateAndKm() {

            Car car = new Car("1234ABC", 100);

            assertAll(
                    () -> assertEquals("1234ABC", car.getPlate()),
                    () -> assertEquals(0, car.getSpeed()),
                    () -> assertEquals(100, car.getKilometers())
            );
        }
    }

    @Nested
    @DisplayName("Proves de accelerate(int)")
    class AccelerateIntTests {

        @Test
        @DisplayName("Increment de la velocitat amb un sol valor")
        void testAccelerateOnce() {

            Car car = new Car("1234");

            car.accelerate(10);

            assertEquals(10, car.getSpeed());
        }

        @Test
        @DisplayName("Increment amb diferents valors")
        void testAccelerateDifferentValues() {

            Car car = new Car("1234");

            car.accelerate(10);
            car.accelerate(5);

            assertEquals(15, car.getSpeed());
        }

        @Test
        @DisplayName("Crides múltiples acumulatives")
        void testAccelerateMultipleCalls() {

            Car car = new Car("1234");

            car.accelerate(5);
            car.accelerate(5);
            car.accelerate(5);

            assertEquals(15, car.getSpeed());
        }
    }

    @Nested
    @DisplayName("Proves de accelerate()")
    class AccelerateDefaultTests {

        @Test
        @DisplayName("Cada crida incrementa 5 km/h")
        void testAccelerateDefault() {

            Car car = new Car("1234");

            car.accelerate();
            car.accelerate();

            assertEquals(10, car.getSpeed());
        }
    }

    @Nested
    @DisplayName("Proves de drive")
    class DriveTests {

        @Test
        @DisplayName("drive(int seconds)")
        void testDriveSeconds() {

            Car car = new Car("1234");

            car.accelerate(60); // 60 km/h
            car.drive(3600);    // 1 hora

            assertEquals(60, car.getKilometers());
        }

        @Test
        @DisplayName("drive() per defecte")
        void testDriveDefault() {

            Car car = new Car("1234");

            car.accelerate(60);
            car.drive();

            assertEquals(60, car.getKilometers());
        }
    }

    @Nested
    @DisplayName("Proves de decelerate")
    class DecelerateTests {

        @Test
        @DisplayName("Redueix la velocitat")
        void testDecelerate() {

            Car car = new Car("1234");

            car.accelerate(20);
            car.decelerate(10);

            assertEquals(10, car.getSpeed());
        }

        @Test
        @DisplayName("La velocitat no pot ser negativa")
        void testDecelerateNotNegative() {

            Car car = new Car("1234");

            car.decelerate(10);

            assertEquals(0, car.getSpeed());
        }

        @Test
        @DisplayName("decelerate() resta 5 km/h")
        void testDecelerateDefault() {

            Car car = new Car("1234");

            car.accelerate(10);
            car.decelerate();

            assertEquals(5, car.getSpeed());
        }
    }

    @Nested
    @DisplayName("Proves de drive")
    class DriveTest {

        @Test
        @DisplayName("drive(int seconds) calcula correctament els km")
        void testDriveSeconds() {

            Car car = new Car("1234");

            car.accelerate(60); // 60 km/h
            car.drive(3600);    // 1 hora

            assertEquals(60, car.getKilometers());
        }

        @Test
        @DisplayName("drive() per defecte (1 hora)")
        void testDriveDefault() {

            Car car = new Car("1234");

            car.accelerate(60);
            car.drive();

            assertEquals(60, car.getKilometers());
        }
    }

    @Test
    @DisplayName("Redueix la velocitat")
    void testDecelerate() {

        Car car = new Car("1234");

        car.accelerate(20);
        car.decelerate(10);

        assertEquals(10, car.getSpeed());
    }

    @Test
    @DisplayName("La velocitat no pot ser negativa")
    void testDecelerateNotNegative() {

        Car car = new Car("1234");

        car.decelerate(10);

        assertEquals(0, car.getSpeed());
    }

    @Test
    @DisplayName("decelerate() resta 5 km/h")
    void testDecelerateDefault() {

        Car car = new Car("1234");

        car.accelerate(10);
        car.decelerate();

        assertEquals(5, car.getSpeed());
    }
}