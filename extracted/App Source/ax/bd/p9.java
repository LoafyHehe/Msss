// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.p9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.a0.a;
import ax.xc.a5;
import ax.xc.z5;
import java.util.BitSet;

public final class p9 {

    public final String a;
    public final boolean b;
    public final z5 c;
    public final BitSet d;
    public final BitSet e;
    public final a f;
    public final a g;
    public final e h;

    public p9(e p0, String p1) {
        new Object();
        new Object().h = p0;
        new Object().a = p1;
        new Object().b = 1;
        new BitSet();
        new Object().d = new BitSet();
        new BitSet();
        new Object().e = new BitSet();
        new a();
        new Object().f = new a();
        new a();
        new Object().g = new a();
        return;
    }

    public p9(e p0, String p1, z5 p2, BitSet p3, BitSet p4, a p5, a p6) {
        new Object();
        new Object().h = p0;
        new Object().a = p1;
        new Object().d = p3;
        new Object().e = p4;
        new Object().f = p5;
        new a();
        new Object().g = new a();
        Set var9 = p6.keySet();
        Iterator var10 = var9.iterator();
        boolean var11 = var10.hasNext();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 28]
        }
        Object var15 = var10.next();
        new ArrayList();
        Object var17 = p6.get(var15);
        boolean var18 = new ArrayList().add(var17);
        Object var19 = new Object().g.put(var15, new ArrayList());
        new Object().b = 0;
        new Object().c = p2;
        return;
    }

    public final void a(c p0) {
        int var1 = p0.a();
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 8]
        }
        this.e.set(var1, 1);
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 11]
        }
        boolean var9 = p0.d.booleanValue();
        this.d.set(var1, var9);
        if (p0.e == null || p0.e == 0) {
            // jump to target [offset 38]
        }
        Integer var14 = Integer.valueOf(var1);
        Object var15 = this.f.get(var14);
        long var16 = p0.e.longValue();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 10]
        }
        long var20 = var15.longValue();
        if (var15 <= 0) {
            // jump to target [offset 9]
        }
        Long var24 = Long.valueOf(var16, r7);
        Object var25 = this.f.put(var14, var24);
        if (p0.f == null || p0.f == 0) {
            // jump to target [offset 107]
        }
        Integer var29 = Integer.valueOf(var1);
        Object var30 = this.g.get(var29);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 10]
        }
        new ArrayList();
        Object var35 = this.g.put(var29, new ArrayList());
        boolean var36 = p0.b();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 5]
        }
        new ArrayList().clear();
        jc.a();
        boolean var42 = this.h.q.Z.s(this.a, a1.G0);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 11]
        }
        boolean var46 = p0.c();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 5]
        }
        new ArrayList().clear();
        jc.a();
        boolean var52 = this.h.q.Z.s(this.a, a1.G0);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 21]
        }
        long var56 = p0.f.longValue();
        Long var57 = Long.valueOf(var56, var46);
        boolean var58 = new ArrayList().contains(var57);
        if (var58 != null && var58 != 0) {
            // jump to target [offset 18]
        }
        boolean var62 = new ArrayList().add(var57);
        return;
        long var64 = var57.longValue();
        Long var65 = Long.valueOf(var64, var46);
        boolean var66 = new ArrayList().add(var65);
        return;
    }

    public final a5 b(int p0) {
        z4 var1 = a5.x();
        var1.g();
        var1.X.y(p0);
        var1.g();
        var1.X.B(this.b);
        if (this.c == null || this.c == 0) {
            // jump to target [offset 12]
        }
        var1.g();
        var1.X.A(this.c);
        y5 var11 = z5.y();
        ArrayList var12 = e9.L(this.d);
        var11.g();
        var11.X.C(var12);
        ArrayList var15 = e9.L(this.e);
        var11.g();
        var11.X.A(var15);
        new ArrayList(this.f.Y);
        Set var19 = this.f.keySet();
        Iterator var20 = var19.iterator();
        boolean var21 = var20.hasNext();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 58]
        }
        Object var25 = var20.next();
        int var26 = var25.intValue();
        Object var27 = this.f.get(var25);
        if (var27 == null || var27 == 0) {
            // jump to target [offset -22]
        }
        h5 var31 = i5.u();
        var31.g();
        var31.X.v(var26);
        long var34 = var27.longValue();
        var31.g();
        var31.X.w(var34, var26);
        g9 var37 = var31.i();
        boolean var38 = new ArrayList(this.f.Y).add(var37);
        var11.g();
        var11.X.E(new ArrayList(this.f.Y));
        if (this.g != null && this.g != 0) {
            // jump to target [offset 5]
        }
        new ArrayList(Collections.EMPTY_LIST.Y);
        Set var45 = Collections.EMPTY_LIST.keySet();
        Iterator var46 = var45.iterator();
        boolean var47 = var46.hasNext();
        if (var47 == null || var47 == 0) {
            // jump to target [offset 57]
        }
        Object var51 = var46.next();
        a6 var52 = b6.v();
        int var53 = var51.intValue();
        var52.g();
        var52.X.w(var53);
        Object var56 = Collections.EMPTY_LIST.get(var51);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 15]
        }
        Collections.sort(var56);
        var52.g();
        var52.X.x(var56);
        g9 var63 = var52.i();
        boolean var64 = new ArrayList(Collections.EMPTY_LIST.Y).add(var63);
        var11.g();
        var11.X.G(new ArrayList(Collections.EMPTY_LIST.Y));
        var1.g();
        g9 var68 = var11.i();
        var1.X.z(var68);
        g9 var70 = var1.i();
        return var70;
    }
}
