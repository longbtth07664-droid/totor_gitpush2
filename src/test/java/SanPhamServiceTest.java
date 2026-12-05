import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private  SanPhamService sv = new SanPhamService();
    @BeforeEach
    public void setup(){
        sv= new SanPhamService();
    }
//viết unist test cho chuc nang them
    //hl (pv tuong duong) them san pham hop le
    @Test
    public void HL_themSP(){
        SanPham sanpham = new SanPham("SP01","Banh","Banh",1000,10);
        assertTrue(sv.themsp(sanpham));

    }
    @Test
    public void  HL_themsp_soluong1(){
        SanPham sanPham = new SanPham("Sp01","banh","banh",10,1);
        assertTrue(sv.themsp(sanPham));

    }
    @Test
    public  void KHl_themsp_soluong0(){
        SanPham sanPham = new SanPham("sp01","banh","banh",10,0);
        assertThrows(IllegalArgumentException.class,()->sv.themsp(sanPham));
    }
    @Test
    public  void KHL_themsp_dongia0(){
        SanPham sanPham= new SanPham("sp01","banh","banh",0,2);
        assertThrows(IllegalArgumentException.class,()->sv.themsp(sanPham));
    }
    @Test
    public void HL_themsp_soluog2(){
        SanPham sanPham= new SanPham("sp01","banh","banh",2,2);
        assertTrue(sv.themsp(sanPham));
    }
    //validate khong de trong
    @Test
    public void KHL_themsp_matrong(){
        assertThrows(IllegalArgumentException.class,()-> sv.themsp(new SanPham("","KEM","keo",10000,2)));
    }
    @Test
    public void KHL_themsp_tentrong(){
        assertThrows(IllegalArgumentException.class,()-> sv.themsp(new SanPham("dfgfd","","keo",10000,2)));
    }
    @Test
    public void KHL_themsp_theloaitrong(){
        assertThrows(IllegalArgumentException.class,()-> sv.themsp(new SanPham("svsdf","KEM","",10000,2)));
    }
    //validate - Madatontai
    @Test
    public void KHL_themsp_matontai(){
        sv.themsp(new SanPham("SP1","Keo","keo",1,1));
        SanPham sptrung = new SanPham("SP1","keo","cut",1,1);
        assertThrows(IllegalArgumentException.class,()-> sv.themsp(sptrung));
    }
    //sua
    //them moi truoc khi sua
    @Test
    public void HL_suasp(){
        sv.themsp(new SanPham("sp1","keo","banh",1,1));
        SanPham sua = new SanPham("sp1", "ao","ao",100,11);
        assertTrue(sv.suasp(sua));
    }
    @Test
    public void HL_suasp_soluong1(){
        sv.themsp(new SanPham("sp01","df","dd",1,1000));
        SanPham sua = new SanPham("sp01","keo","banh",1,1);
        assertTrue(sv.suasp(sua));
    }
    @Test
    public void HL_suasp_dg1(){
        sv.themsp(new SanPham("sp01","df","dd",1,1000));
        SanPham sua = new SanPham("sp01","keo","banh",1,1);
        assertTrue(sv.suasp(sua));
    }
    @Test
    public void KHL_suasp_dg0( ){
        sv.themsp(new SanPham("sp01","sjfkd","kdfjdkf",1,1));
        SanPham sua= new SanPham("sp01","skfmsf","kskfd",0,0);
        assertThrows(IllegalArgumentException.class,()-> sv.suasp(sua));
    }
    @Test
    public void tentrong(){
        sv.themsp(new SanPham("sp1","sdd","sdsd",1,1) );
        assertThrows(IllegalArgumentException.class,()-> sv.suasp(new SanPham("","","",1,1)));

    }
    @Test void khongtimthayma(){
        SanPham sp = new SanPham("sp100","ao","psodpd",1,1);
        assertThrows(IllegalArgumentException.class,()->sv.suasp(sp));
    }

}