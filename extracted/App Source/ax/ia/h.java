// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

public class h {

    protected final long a;
    protected final g b;

    public h(long p0, g p1) {
        new Object();
        new Object().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        new Object().b = p1;
        return;
        g.l("Required value for 'allocation' is null");
        throw 0;
    }

    public g a() {
        return this.b;
    }

    public long b() {
        return this.a;
    }

    public String c() {
        String var1 = h$a.b.j(this, 1);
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
            // jump to target [offset 25]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 15]
        }
        if (this.b == p0.b) {
            // jump to target [offset 8]
        }
        boolean var21 = this.b.equals(p0.b);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Long var1 = Long.valueOf(this.a, r1);
        array[idx] = var1;
        array[idx] = this.b;
        int var4 = Arrays.hashCode(new Object[2]);
        return var4;
    }

    public String toString() {
        String var1 = h$a.b.j(this, 0);
        return var1;
    }
}
