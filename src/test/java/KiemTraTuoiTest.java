import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraTuoiTest {
    KiemTraTuoi ktratuoi = new KiemTraTuoi();
    @BeforeEach
    public void setup(){
        ktratuoi= new KiemTraTuoi();
    }
 //18,19,...
    @Test
    public void HL_tuoi0(){
        String thucte= ktratuoi.kiemtratrangthai(0);
        String mongmuon= "Đi Học";
        assertEquals(mongmuon,thucte);
    }
    @Test
    public void Hl_tuoi50(){
        String thucte= ktratuoi.kiemtratrangthai(50);
        String mongmuon= "Nghỉ hưu";
        assertEquals(mongmuon,thucte);
    }
    @Test
    public void HL_tuoiam(){
        assertThrows(IllegalArgumentException.class,()->ktratuoi.kiemtratrangthai(-1));
    }
    @Test
    public void Hl_tuoi18(){
        String thucte= ktratuoi.kiemtratrangthai(18);
        String mongmuon= "Đi làm";
        assertEquals(thucte,mongmuon);
    }
//tương đương
    @Test
    public void HL_dihoc(){
        String thucte= ktratuoi.kiemtratrangthai(10);
        String mongmuong="Đi Học";
        assertEquals(mongmuong,thucte);
    }

    @Test
    public void HL_dilam(){
        String thucte= ktratuoi.kiemtratrangthai(40);
        String mongmuong="Đi làm";
        assertEquals(mongmuong,thucte);
    }

}