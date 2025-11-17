public class Counter {
    public int schet;
    public String name;

    public Counter(String name, int chislo) {
        this.name = name;
        schet = chislo;
    }

    public Counter(String name) {
        this.name = name;
        schet = 0;
    }

    public int incr(int a) {
        this.schet += a;
        return (this.schet);
    }

    public int incr() {
        this.schet += 1;
        return (this.schet);
    }

    public int decr(int a) {
        this.schet -=a;
        return (this.schet);
    }

    public int decr() {
        this.schet -=1;
        return (this.schet);
    }


}
