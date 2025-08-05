import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HotelTest {
    @Test
    void deveRetornarEstrelasHotel() {
        Hotel hotel = new Hotel();
        hotel.setAvaliacao("***");

        assertEquals("***", hotel.getAvaliacao());
    }

    @Test
    void deveRetornarNotaHotel() {
        Hotel hotel = new Hotel();
        hotel.setAvaliacao("**");

        assertEquals(4.0f, hotel.getNota());
    }
}
