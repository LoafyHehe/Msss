// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.d0$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

public final class d0$e {

    static final String k;
    private static final String l;
    static final String m;
    static final String n;
    static final String o;
    private static final String p;
    private static final String q;
    public final Object a;
    @Deprecated
    public final int b;
    public final int c;
    public final v d;
    public final Object e;
    public final int f;
    public final long g;
    public final long h;
    public final int i;
    public final int j;

    static {
        String var1 = l0.G0(0);
        d0$e.k = var1;
        String var3 = l0.G0(1);
        d0$e.l = var3;
        String var5 = l0.G0(2);
        d0$e.m = var5;
        String var7 = l0.G0(3);
        d0$e.n = var7;
        String var9 = l0.G0(4);
        d0$e.o = var9;
        String var11 = l0.G0(5);
        d0$e.p = var11;
        String var13 = l0.G0(6);
        d0$e.q = var13;
        return;
    }

    public d0$e(Object p0, int p1, v p2, Object p3, int p4, long p5, long p6, int p7, int p8) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p1;
        new Object().d = p2;
        new Object().e = p3;
        new Object().f = p4;
        new Object().g = p5;
        new Object().h = p6;
        new Object().i = p7;
        new Object().j = p8;
        return;
    }

    public boolean a(d0$e p0) {
        if (this.c != p0.c) {
            // jump to target [offset 48]
        }
        if (this.f != p0.f) {
            // jump to target [offset 42]
        }
        if (r4 != null && r4 != 0) {
            // jump to target [offset 34]
        }
        if (r4 != null && r4 != 0) {
            // jump to target [offset 26]
        }
        if (this.i != p0.i) {
            // jump to target [offset 20]
        }
        if (this.j != p0.j) {
            // jump to target [offset 14]
        }
        boolean var19 = Objects.equals(this.d, p0.d);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 40]
        }
        Class var8 = p0.getClass();
        if (d0$e.class == var8) {
            // jump to target [offset 3]
        }
        boolean var12 = this.a(p0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 23]
        }
        boolean var16 = Objects.equals(this.a, p0.a);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 13]
        }
        boolean var20 = Objects.equals(this.e, p0.e);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Integer var1 = Integer.valueOf(this.c);
        Integer var2 = Integer.valueOf(this.f);
        Long var3 = Long.valueOf(this.g, r6);
        Long var4 = Long.valueOf(this.h, r7);
        Integer var5 = Integer.valueOf(this.i);
        Integer var6 = Integer.valueOf(this.j);
        array[idx] = this.a;
        array[idx] = var1;
        array[idx] = this.d;
        array[idx] = this.e;
        array[idx] = var2;
        array[idx] = var3;
        array[idx] = var4;
        array[idx] = var5;
        array[idx] = var6;
        int var16 = Objects.hash(new Object[9]);
        return var16;
    }

    public String toString() {
        new StringBuilder("mediaItem=");
        StringBuilder var2 = new StringBuilder("mediaItem=").append(this.c);
        StringBuilder var3 = new StringBuilder("mediaItem=").append(", period=");
        StringBuilder var4 = new StringBuilder("mediaItem=").append(this.f);
        StringBuilder var5 = new StringBuilder("mediaItem=").append(", pos=");
        StringBuilder var6 = new StringBuilder("mediaItem=").append(this.g, r2);
        String var7 = new StringBuilder("mediaItem=").toString();
        if (this.i != -1) {
            // jump to target [offset 3]
        }
        return var7;
        StringBuilder var12 = g.e(var7, ", contentPos=");
        StringBuilder var13 = var12.append(this.h, -1);
        StringBuilder var14 = var12.append(", adGroup=");
        StringBuilder var15 = var12.append(this.i);
        StringBuilder var16 = var12.append(", ad=");
        StringBuilder var17 = var12.append(this.j);
        String var18 = var12.toString();
        return var18;
    }
}
