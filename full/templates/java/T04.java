public class T04 {
    static final class Trie {
        final int[] next,end,pass;
        int size=1;
        Trie(int capacity) {
            if(capacity<1)throw new IllegalArgumentException();
            next=new int[Math.multiplyExact(capacity,26)];
            end=new int[capacity];
            pass=new int[capacity];
        }
        private int letter(char c) {
            int x=c-'a';
            if(x<0||x>=26)throw new IllegalArgumentException();
            return x;
        }
        void insert(String s) {
            int u=0;
            pass[0]++;
            for(int i=0;i<s.length();i++) {
                int pos=u*26+letter(s.charAt(i));
                if(next[pos]==0) {
                    if(size==end.length)throw new IllegalStateException("容量不足");
                    next[pos]=size++;
                }
                u=next[pos];
                pass[u]++;
            }
            end[u]++;
        }
        int node(String s) {
            int u=0;
            for(int i=0;i<s.length();i++) {
                u=next[u*26+letter(s.charAt(i))];
                if(u==0)return -1;
            }
            return u;
        }
        int count(String s) {
            int u=node(s);
            return u<0?0:end[u];
        }
        int prefixCount(String s) {
            int u=node(s);
            return u<0?0:pass[u];
        }
    }
    public static void main(String[] args) throws Exception {
        Trie t=new Trie(20);
        t.insert("apple");
        t.insert("app");
        t.insert("app");
        System.out.println(t.count("app")+" "+t.prefixCount("app"));
    }
}
