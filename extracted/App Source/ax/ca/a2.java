// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.a2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class a2 {

    protected final String a;
    protected final long b;

    public a2(String p0, long p1) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        new Object().a = p0;
        new Object().b = p1;
        return;
        g.l("Required value for 'sessionId' is null");
        throw 0;
    }

    public String a() {
        String var1 = a2$a.b.j(this, 1);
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
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 11]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Long var1 = Long.valueOf(this.b, r2);
        array[idx] = this.a;
        array[idx] = var1;
        int var4 = Arrays.hashCode(new Object[2]);
        return var4;
    }

    public String toString() {
        String var1 = a2$a.b.j(this, 0);
        return var1;
    }
}
