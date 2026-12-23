// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.y0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class y0 extends u {

    protected final p0 a;

    public y0(p0 p0) {
        super();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        this.a = p0;
        return;
        g.l("Required value for 'metadata' is null");
        throw 0;
    }

    public p0 a() {
        return this.a;
    }

    public String b() {
        String var1 = y0$a.b.j(this, 1);
        return var1;
    }

    public boolean equals(Object p0) {
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Class var9 = p0.getClass();
        Class var10 = this.getClass();
        boolean var11 = var9.equals(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 19]
        }
        if (this.a == p0.a) {
            // jump to target [offset 10]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public int hashCode() {
        new Object[1][0] = this.a;
        int var2 = Arrays.hashCode(new Object[1]);
        int var3 = super.hashCode();
        return var3;
    }

    public String toString() {
        String var1 = y0$a.b.j(this, 0);
        return var1;
    }
}
