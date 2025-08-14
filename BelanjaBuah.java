public class BelanjaBuah {
    
    public static void main(String[] args) {
        int nanas =10, apel =8;
        double hargaNanas =12.000, hargaApel =10.000;
        
       double total ;
 
        total = (nanas*hargaNanas) + (apel*hargaApel);
        System.out.println("Jumlah Nanas yang dibeli: "+nanas+ "dan Apel: "+apel);
        System.out.println("Total pembayaran: "+total);

       scanner input = new scanner(System.in);
        System.out.println("Masukkan Pembayaran: ");
        String bayar = input.nextInt();

         System.out.println("=========");
         
        int kembalian = bayar-total; 
        System.out.println("Kembalian :"+kembalian);

        

     }
    
}  