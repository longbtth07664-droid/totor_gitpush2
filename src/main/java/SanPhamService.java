import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham> dsSanPham = new ArrayList<>();
   private void validate(SanPham sp){
       if(sp==null){
           throw  new IllegalArgumentException("SanPham khong duoc de trong");

       }
       // Kiem tra cac truong
       if(sp.getMa() == null || sp.getMa().trim().isEmpty()){
           throw new IllegalArgumentException("ma khong duoc de trong");
       }
       if(sp.getTen()== null||sp.getTen().trim().isEmpty()){
           throw new IllegalArgumentException("khong duoc de trong ten");

       }
       if(sp.getTheloai()==null|| sp.getTheloai().trim().isEmpty()){
           throw new IllegalArgumentException("khong duoc de trong the loai");

       }if(sp.getDongia()<=0 ){
           throw new IllegalArgumentException("don gia khong duoc nho hon 0");
       }if(sp.getSoluong()<1){
           throw new IllegalArgumentException("so luong khong duoc nho hon 0");
       }

   }
   //Ham them
    public boolean themsp(SanPham sp){
       validate(sp);
        for(SanPham ex : dsSanPham){
            if(ex.getMa().equals(sp.getMa())){
                throw new IllegalArgumentException("ma trung");
            }
        }

        dsSanPham.add(sp);
        return true;
    }
    //hamsua
    public boolean suasp(SanPham sp){
       validate(sp);
       for (SanPham items : dsSanPham){
           if(items.getMa().equals(sp.getMa())){
               items.setTen(sp.getTen());
               items.setTheloai(sp.getTheloai());
               items.setDongia(sp.getDongia());
               items.setSoluong(sp.getSoluong());
               return  true;
           }
       }
       throw new IllegalArgumentException("khong tim thay ma san pham");

    }

}
