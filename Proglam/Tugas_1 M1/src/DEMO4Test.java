import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class DEMO4Test {

    @Test
    public void testFindMin_PositiveNumbers() {
        // Skenario 1: input positif
        assertEquals(1, Tugas_4.findMin(1, 2, 3));
    }

    @Test
    public void testFindMin_NegativeNumbers() {
        // Skenario 2: input negatif
        assertEquals(-3, Tugas_4.findMin(-1, -2, -3));
    }

    @Test
    public void testFindMin_WithZeros() {
        // Skenario 3: ada nol
        assertEquals(0, Tugas_4.findMin(0, 0, 1));
    }

    @Test
    public void testFindMin_AllSame() {
        // Semua angka sama
        assertEquals(5, Tugas_4.findMin(5, 5, 5));
    }

    @Test
    public void testFindMin_MixedValues() {
        // Campuran positif, negatif, dan nol
        assertEquals(-10, Tugas_4.findMin(0, -10, 5));
    }
}