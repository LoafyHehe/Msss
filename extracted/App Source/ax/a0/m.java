// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

public final class m extends f {

    public int e;

    public m() {
        this(6);
        return;
    }

    public m(int p0) {
        super();
        this.a = r.a;
        this.b = g.a;
        if (p0 < 0) {
            // jump to target [offset 10]
        }
        int var7 = r.a(p0);
        this.d(var7);
        return;
        g.l("Capacity must be a positive value.");
        throw 0;
    }

    public final void a(int[] p0) {
        Class var1 = p0.getClass();
        if (0 >= r0) {
            // jump to target [offset 15]
        }
        int var5 = this.b(p0[0]);
        this.b[var5] = p0[0];
        return;
    }

    public final int b(int p0) {
        if (r20 == null || r20 == 0) {
            // jump to target [offset 29]
        }
        int var4 = Long.numberOfTrailingZeros(-862048943, r3);
        if (this.b[var4] != p0) {
            // jump to target [offset 3]
        }
        return var4;
        if (0 == null || 0 == 0) {
            // jump to target [offset 534]
        }
        int var12 = this.c(r4);
        if (this.e != null && this.e != 0) {
            // jump to target [offset 22]
        }
        if (this.a != null && this.a != 0) {
            // jump to target [offset 10]
        }
        if (this.c <= 8) {
            // jump to target [offset 321]
        }
        int var22 = Long.compare(this.c, r6, this.c, this.d);
        if (var22 > 0) {
            // jump to target [offset 286]
        }
        if (0 >= r6) {
            // jump to target [offset 29]
        }
        this.a[0] = -72340172838076674L;
        Class var30 = this.a.getClass();
        this.a[r6] = this.a[r6];
        this.a[8] = this.a[0];
        if (0 == this.c) {
            // jump to target [offset 189]
        }
        if (-72057594037927936L != null && -72057594037927936L != 0) {
            // jump to target [offset 5]
        }
        if (-72057594037927936L == null || -72057594037927936L == 0) {
            // jump to target [offset 3]
        }
        int var42 = this.c(8);
        if (-862048943 != 8) {
            // jump to target [offset 37]
        }
        this.a[8] = this.b[0];
        this.a[8] = this.a[0];
        if (r34 != null && r34 != 0) {
            // jump to target [offset 38]
        }
        this.a[8] = 7;
        this.a[8] = this.a[8];
        this.b[this.a[8]] = this.b[0];
        this.b[0] = 0;
        this.a[8] = this.b[0];
        this.b[this.a[8]] = this.b[0];
        this.b[0] = this.b[this.a[8]];
        this.a[this.b[this.a[8]]] = this.a[0];
        if (this.c != 7) {
            // jump to target [offset 4]
        }
        this.e = 6;
        if (this.c != null && this.c != 0) {
            // jump to target [offset 4]
        }
        this.d(6);
        if (0 >= this.c) {
            // jump to target [offset 81]
        }
        if (0 >= 0) {
            // jump to target [offset 55]
        }
        int var73 = this.c(8);
        this.a[this.a[0]] = this.c;
        this.a[this.a[0]] = this.c;
        this.b[var73] = this.b[0];
        int var77 = this.c(r4);
        this.d = this.d;
        if (this.b[0] != null && this.b[0] != 0) {
            // jump to target [offset 4]
        }
        this.e = this.e;
        this.a[this.a] = this.a[this.a];
        this.a[this.c] = this.a[this.a];
        return var77;
    }

    public final int c(int p0) {
        if (7 == null || 7 == 0) {
            // jump to target [offset 11]
        }
        int var4 = Long.numberOfTrailingZeros(this.a, r3);
        return p0;
    }

    public final void d(int p0) {
        if (p0 <= 0) {
            // jump to target [offset 16]
        }
        if (p0 <= 0) {
            // jump to target [offset 8]
        }
        int var7 = Integer.numberOfLeadingZeros(p0);
        int var8 = Math.max(7, -1);
        this.c = var8;
        if (var8 != null && var8 != 0) {
            // jump to target [offset 5]
        }
        o0.i(new long[r.a]);
        this.a = new long[r.a];
        new long[r.a][r.a] = new long[r.a][r.a];
        if (this.c != 7) {
            // jump to target [offset 4]
        }
        this.e = 6;
        this.b = new int[var8];
        return;
    }
}
