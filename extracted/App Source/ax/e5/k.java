// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e5.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e5;

import ax.i5.d;
import ax.i5.e;
import java.util.TreeMap;

public final class k implements e, d {

    public static final TreeMap r0;
    public String X;
    public final long[] Y;
    public final double[] Z;
    public final String[] n0;
    public final byte[][] o0;
    public final int[] p0;
    public final byte q;
    public byte q0;

    static {
        new TreeMap();
        k.r0 = new TreeMap();
        return;
    }

    public k(int p0) {
        new Object();
        new Object().q = p0;
        new Object().p0 = new int[p0];
        new Object().Y = new long[p0];
        new Object().Z = new double[p0];
        new Object().n0 = new String[p0];
        new Object().o0 = new byte[][p0];
        return;
    }

    public static final k c(int p0, String p1) {
        Integer var1 = Integer.valueOf(p0);
        Map$Entry var2 = k.r0.ceilingEntry(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 26]
        }
        Object var6 = var2.getKey();
        Object var7 = k.r0.remove(var6);
        Object var8 = var2.getValue();
        Class var9 = var8.getClass();
        var8.X = p1;
        var8.q0 = p0;
        return var8;
        new k(p0);
        new k(p0).X = p1;
        new k(p0).q0 = p0;
        return new k(p0);
        throw p0;
    }

    public final void D(int p0, double p1) {
        array[idx] = 3;
        array[idx] = p1;
        return;
    }

    public final void L(int p0, long p1) {
        array[idx] = 2;
        array[idx] = p1;
        return;
    }

    public final void P(int p0, byte[] p1) {
        array[idx] = 5;
        array[idx] = p1;
        return;
    }

    public final String a() {
        if (this.X == null || this.X == 0) {
            // jump to target [offset 3]
        }
        return this.X;
        d.u("Required value was null.");
        return 0;
    }

    public final void b(d p0) {
        if (1 > this.q0) {
            // jump to target [offset 76]
        }
        if (this.p0[idx] == 1) {
            // jump to target [offset 61]
        }
        if (this.p0[idx] == 2) {
            // jump to target [offset 50]
        }
        if (this.p0[idx] == 3) {
            // jump to target [offset 39]
        }
        if (this.p0[idx] == 4) {
            // jump to target [offset 20]
        }
        if (this.p0[idx] == 5) {
            // jump to target [offset 3]
        }
        if (this.o0[idx] == null || this.o0[idx] == 0) {
            // jump to target [offset 6]
        }
        p0.P(1, this.o0[idx]);
        g.l("Required value was null.");
        return;
        if (this.n0[idx] == null || this.n0[idx] == 0) {
            // jump to target [offset 6]
        }
        p0.u(1, this.n0[idx]);
        g.l("Required value was null.");
        return;
        p0.D(1, this.Z[idx], "Required value was null.");
        p0.L(1, this.Y[idx], "Required value was null.");
        p0.j0(1);
        if (1 == this.q0) {
            // jump to target [offset 5]
        }
        return;
    }

    public final void close() {
        return;
    }

    public final void d() {
        Integer var1 = Integer.valueOf(this.q);
        Object var2 = k.r0.put(var1, this);
        int var3 = k.r0.size();
        if (var3 <= 15) {
            // jump to target [offset 31]
        }
        int var7 = k.r0.size();
        NavigableSet var8 = k.r0.descendingKeySet();
        Iterator var9 = var8.iterator();
        Class var10 = var9.getClass();
        if (var7 <= 0) {
            // jump to target [offset 10]
        }
        Object var14 = var9.next();
        var9.remove();
        return;
        throw m.a;
    }

    public final void j0(int p0) {
        array[idx] = 1;
        return;
    }

    public final void u(int p0, String p1) {
        Class var1 = p1.getClass();
        array[idx] = 4;
        array[idx] = p1;
        return;
    }
}
