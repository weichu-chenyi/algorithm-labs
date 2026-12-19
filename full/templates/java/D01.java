public class D01 {
    static long best(long[] a) {
        long previous2=0,previous1=0;
        for(long x:a) {
            long current=Math.max(previous1,previous2+x);
            previous2=previous1;
            previous1=current;
        }
        return previous1;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(best(new long[] {
            2,7,9,3,1
        }));
    }
}
