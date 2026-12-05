public class TinhTongSoChan {
    //Bài toán tính tổng số chẵn từ 1 đến 100
   public  int tinhtong(int a, int b){
       if(a<1||b>100 || a>b)
           throw new IllegalArgumentException("chỉ nhận các số từ 1 đến 100");
       int tong =0;
       for(int i=a;i<=b;i++){
           if(i%2 ==0){ // kiểm tra số chẵn chia hết cho 2
               tong +=i;
           }
       }
       return tong;
   }
   //về nhà tính tổng các số
}
