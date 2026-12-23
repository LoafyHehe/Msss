// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

import ax.ga.a;

public class j {

    protected final long a;
    protected final long b;
    protected final long c;
    protected final a d;
    protected final long e;

    public j(long p0, long p1, long p2, a p3, long p4) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 7]
        }
        new Object().d = p3;
        new Object().e = p4;
        return;
        g.l("Required value for 'userWithinTeamSpaceLimitType' is null");
        throw 0;
    }

    public long a() {
        return this.b;
    }

    public long b() {
        return this.a;
    }

    public String c() {
        String var1 = j$a.b.j(this, 1);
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
            // jump to target [offset 49]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 39]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 31]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 23]
        }
        if (this.d == p0.d) {
            // jump to target [offset 8]
        }
        boolean var27 = this.d.equals(p0.d);
        if (var27 == null || var27 == 0) {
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
        Long var3 = Long.valueOf(this.c, r3);
        Long var4 = Long.valueOf(this.e, r5);
        array[idx] = var1;
        array[idx] = var2;
        array[idx] = var3;
        array[idx] = this.d;
        array[idx] = var4;
        int var10 = Arrays.hashCode(new Object[5]);
        return var10;
    }

    public String toString() {
        String var1 = j$a.b.j(this, 0);
        return var1;
    }
}
