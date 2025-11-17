
public class vosem {
    public static void main(String args[]){
        String name ="chet";
        Counter chet = new Counter(name);
        name ="nechet";
        Counter nechet = new Counter(name);
        for( int i = 1; i<=100;i++){
            if(i%2==0){
                chet.incr();
            }
            else nechet.incr();
        }
        System.out.println("Четные числа "+chet.schet);
        System.out.println("NEЧетные числа "+nechet.schet);
    }
}
