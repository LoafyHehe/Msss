// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j9.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j9;

public class l {

    private final int a;
    private final int b;
    private int c;

    public l(int p0, int p1) {
        new Object();
        if (p0 < 0) {
            // jump to target [offset 18]
        }
        if (p0 > p1) {
            // jump to target [offset 9]
        }
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p0;
        return;
        a.j("Lower bound cannot be greater then upper bound");
        throw 0;
        a.j("Lower bound cannot be negative");
        throw 0;
    }

    public boolean a() {
        if (this.c < this.b) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }

    public void d(int p0) {
        if (p0 < this.a) {
            // jump to target [offset 13]
        }
        if (p0 > this.b) {
            // jump to target [offset 5]
        }
        this.c = p0;
        return;
        b.e();
        return;
        b.e();
        return;
    }

    public String toString() {
        new StringBuilder(16);
        StringBuilder var2 = new StringBuilder(16).append(91);
        StringBuilder var3 = new StringBuilder(16).append(this.a);
        StringBuilder var4 = new StringBuilder(16).append(62);
        StringBuilder var5 = new StringBuilder(16).append(this.c);
        StringBuilder var6 = new StringBuilder(16).append(62);
        StringBuilder var7 = new StringBuilder(16).append(this.b);
        StringBuilder var8 = new StringBuilder(16).append(93);
        String var9 = new StringBuilder(16).toString();
        return var9;
    }
}
