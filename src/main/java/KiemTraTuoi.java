public class KiemTraTuoi {
    //=> 50 nghỉ hưu
    //
    public String kiemtratrangthai(int tuoi){
         if(tuoi<0||tuoi>110)
            throw new IllegalArgumentException("tuoi khong hop le");
        if(tuoi >=50){
            return "Nghỉ hưu";
        }else if(tuoi>=18){
            return "Đi làm";
        }else{
            return "Đi Học";
        }

    }
}
