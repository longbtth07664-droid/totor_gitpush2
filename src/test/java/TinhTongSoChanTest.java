import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSoChanTest {
  //áp dụng kĩ thuật bên và tương đương
    // bên HL: 1,2 99,100
    // KHl 0,101

    private TinhTongSoChan tinhtong = new TinhTongSoChan();
    @BeforeEach
    public void setup(){
        tinhtong = new TinhTongSoChan();
    }

    @Test
    public void HL_bien1(){
        int thucte=tinhtong.tinhtong(1,2);
        int monguom=2;
        assertEquals(monguom,thucte);
    }
    @Test
    public void HL_bien2(){
        int thucte=tinhtong.tinhtong(2,2);
        int mongmuon=2;
        assertEquals(mongmuon,thucte);
    }
    @Test
    public void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, ()->tinhtong.tinhtong(0,2));
    }
    //tương đương HL , KHL
    @Test
    public void HL_tuongduong(){
        int thucte=tinhtong.tinhtong(1,10);
        int monguom=30;
        assertEquals(monguom,thucte);
    }

}


