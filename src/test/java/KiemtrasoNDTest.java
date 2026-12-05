import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemtrasoNDTest {
    private KiemtrasoND nd= new KiemtrasoND();
    @BeforeEach
    public void setup(){
        nd= new KiemtrasoND();
    }
    // ben hl : =1,2,49,50 KHL=0,51
    @Test
    public void HL_bien1(){
        assertTrue(nd.Kiemtra(1));
    }
    @Test
    public void KHL_bien51(){
        assertThrows(IllegalArgumentException.class,()->nd.Kiemtra(-1));
    }

}