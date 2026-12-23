// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g7.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g7;

public class a implements Comparable {

    public String X;
    public String q;

    public a(String p0, String p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    public int c(a p0) {
        int var1 = this.q.compareTo(p0.q);
        return var1;
    }

    public int compareTo(Object p0) {
        int var1 = this.c(p0);
        return var1;
    }
}
