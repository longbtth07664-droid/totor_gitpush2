public class KiemtrasoND {
    //Kiểm tra số nguyên dương từ 1 đến 50
    public boolean Kiemtra(int n){
        if(n<1|| n>50)
            throw new IllegalArgumentException("số phải nằm trong khoảng từ 1 đến 50");
            return true;

    }
}
