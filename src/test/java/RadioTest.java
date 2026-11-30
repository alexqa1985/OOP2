import org.example.Radio;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
    public class RadioTest {
        @Test
        public void shouldSetCurrentStation() {
            Radio radio = new Radio();
            radio.setCurrentStation(5);
            int expected = 5;
            int actual = radio.getCurrentStation();
            Assertions.assertEquals(expected, actual);
        }
    }
