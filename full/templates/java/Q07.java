import java.util.*;
public class Q07 {
    record Event(long x,int delta) {
    }
    static long unionLength(long[][] intervals) {
        ArrayList<Event> events=new ArrayList<>();
        for(long[] p:intervals) {
            if(p[0]>p[1])throw new IllegalArgumentException();
            if(p[0]<p[1]) {
                events.add(new Event(p[0],1));
                events.add(new Event(p[1],-1));
            }
        }
        events.sort(Comparator.comparingLong(Event::x));
        if(events.isEmpty())return 0;
        long previous=events.get(0).x(),total=0;
        int active=0,i=0;
        while(i<events.size()) {
            long x=events.get(i).x();
            if(active>0)total=Math.addExact(total,Math.subtractExact(x,previous));
            while(i<events.size()&&events.get(i).x()==x)active+=events.get(i++).delta();
            previous=x;
        }
        return total;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(unionLength(new long[][] {
            {
                1,4
            }, {
                2,6
            }, {
                8,9
            }
        }));
    }
}
