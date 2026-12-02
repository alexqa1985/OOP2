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
    @Test
    public void shouldSetMinStation() {
        Radio radio = new Radio();
        radio.setCurrentStation(0);
        Assertions.assertEquals(0,radio.getCurrentStation());
    }
    @Test
    public void shouldSetMaxStation() {
        Radio radio = new Radio();
        radio.setCurrentStation(9);
        Assertions.assertEquals(9,radio.getCurrentStation());
    }
    @Test
    public void shouldNotSetStation() {
        Radio radio = new Radio();
        radio.setCurrentStation(5);
        radio.setCurrentStation(-1);
        Assertions.assertEquals(5,radio.getCurrentStation());
    }
    @Test
    public void shouldNotSetStationMax() {
        Radio radio = new Radio();
        radio.setCurrentStation(5);
        radio.setCurrentStation(10);
        Assertions.assertEquals(5,radio.getCurrentStation());
    }
    @Test
    public void shouldSwitchToNextStation() {
        Radio radio = new Radio();
        radio.setCurrentStation(5);
        radio.next();
        Assertions.assertEquals(6,radio.getCurrentStation());
    }
    @Test
    public void shouldSwitchFromLastStation() {
        Radio radio = new Radio();
        radio.setCurrentStation(9);
        radio.next();
        Assertions.assertEquals(0,radio.getCurrentStation());
    }
    @Test
    public void shouldSwitchToPreviousStation() {
        Radio radio = new Radio();
        radio.setCurrentStation(5);
        radio.prev();
        Assertions.assertEquals(4,radio.getCurrentStation());
    }
    @Test
    public void shouldSwitchFromFirstToLastStation() {
        Radio radio = new Radio();
        radio.setCurrentStation(0);
        radio.prev();
        Assertions.assertEquals(9,radio.getCurrentStation());
    }
    @Test
    public void shouldIncreaseVolume() {
        Radio radio = new Radio();
        radio.increaseVolume();
        Assertions.assertEquals(1,radio.getCurrentVolume());
    }
    @Test
    public void shouldDecreaseVolume() {
        Radio radio = new Radio();
        radio.increaseVolume();
        radio.decreaseVolume();
        Assertions.assertEquals(0,radio.getCurrentVolume());
    }
    @Test
    public void shouldNotDecreaseVolumeMin() {
        Radio radio = new Radio();
        radio.decreaseVolume();
        Assertions.assertEquals(0,radio.getCurrentVolume());
    }
}
