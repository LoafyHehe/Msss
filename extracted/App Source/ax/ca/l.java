// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class l {

    protected final long a;
    protected final long b;

    public l(long p0, long p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public String a() {
        String var1 = l$a.b.j(this, 1);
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
            // jump to target [offset 21]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 11]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Long var1 = Long.valueOf(this.a, r1);
        Long var2 = Long.valueOf(this.b, r2);
        array[idx] = var1;
        array[idx] = var2;
        int var5 = Arrays.hashCode(new Object[2]);
        return var5;
    }

    public String toString() {
        String var1 = l$a.b.j(this, 0);
        return var1;
    }
}
