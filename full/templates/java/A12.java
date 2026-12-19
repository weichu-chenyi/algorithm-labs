import java.util.*;
public class A12 {
    static int[] submasks(int mask) {
        if(mask<0||Integer.bitCount(mask)>20)throw new IllegalArgumentException("演示列表最多 2^20 项");
        int[] a=new int[1<<Integer.bitCount(mask)];
        int k=0;
        for(int s=mask;;s=(s-1)&mask) {
            a[k++]=s;
            if(s==0)break;
        }
        return a;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(submasks(5)));
    }
}
