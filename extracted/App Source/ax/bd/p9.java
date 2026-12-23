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
        super();
        this.h = p0;
        this.a = p1;
        this.b = true;
        BitSet var1 = new BitSet();
        this.d = var1;
        BitSet var2 = new BitSet();
        this.e = var2;
        a var3 = new a();
        this.f = var3;
        a var4 = new a();
        this.g = var4;
        return;
    }

    public p9(e p0, String p1, z5 p2, BitSet p3, BitSet p4, a p5, a p6) {
        super();
        this.h = p0;
        this.a = p1;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        a var1 = new a();
        this.g = var1;
        Set var2 = p6.keySet();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            ArrayList var6 = new ArrayList();
            Object var7 = p6.get(var5);
            boolean var8 = var6.add(var7);
            Object var9 = this.g.put(var5, var6);
            continue;
        }
        this.b = false;
        this.c = p2;
        return;
    }

    public final void a(c p0) {
        int var1 = p0.a();
        if (p0.c != null) {
            this.e.set(var1, true);
        }
        if (p0.d != null) {
            boolean var2 = p0.d.booleanValue();
            this.d.set(var1, var2);
        }
        if (p0.e != null) {
            Integer var3 = Integer.valueOf(var1);
            Object var4 = this.f.get(var3);
            long var5 = p0.e.longValue();
            if (var4 != null) {
                long var6 = var4.longValue();
                if (var4 <= 0) { break; }
            }
            Long var7 = Long.valueOf((var5 / 1000L), r7);
            Object var8 = this.f.put(var3, var7);
        }
        if (p0.f != null) {
            Integer var9 = Integer.valueOf(var1);
            Object var10 = this.g.get(var9);
            if (var10 == null) {
                ArrayList var11 = new ArrayList();
                Object var12 = this.g.put(var9, var11);
            }
            boolean var13 = p0.b();
            if (var13) {
                var11.clear();
            }
            jc.a();
            boolean var14 = this.h.q.Z.s(this.a, a1.G0);
            if (var14) {
                boolean var15 = p0.c();
                if (var15) {
                    var11.clear();
                }
            }
            jc.a();
            boolean var16 = this.h.q.Z.s(this.a, a1.G0);
            if (var16) {
                long var17 = p0.f.longValue();
                Long var18 = Long.valueOf((var17 / 1000L), var15);
                boolean var19 = var11.contains(var18);
                if (var19) { break; }
                boolean var20 = var11.add(var18);
                return;
            }
            long var21 = p0.f.longValue();
            Long var22 = Long.valueOf((var21 / 1000L), var15);
            boolean var23 = var11.add(var22);
        }
        return;
    }

    public final a5 b(int p0) {
        z4 var1 = a5.x();
        var1.g();
        var1.X.y(p0);
        var1.g();
        var1.X.B(this.b);
        if (this.c != null) {
            var1.g();
            var1.X.A(this.c);
        }
        y5 var2 = z5.y();
        ArrayList var3 = e9.L(this.d);
        var2.g();
        var2.X.C(var3);
        ArrayList var4 = e9.L(this.e);
        var2.g();
        var2.X.A(var4);
        ArrayList var5 = new ArrayList(this.f.Y);
        Set var6 = this.f.keySet();
        Iterator var7 = var6.iterator();
        boolean var8 = var7.hasNext();
        if (var8) {
            Object var9 = var7.next();
            int var10 = var9.intValue();
            Object var11 = this.f.get(var9);
            if (var11 == null) { continue; }
            h5 var12 = i5.u();
            var12.g();
            var12.X.v(var10);
            long var13 = var11.longValue();
            var12.g();
            var12.X.w(var13, var10);
            g9 var14 = var12.i();
            boolean var15 = var5.add(var14);
            continue;
        }
        var2.g();
        var2.X.E(var5);
        if (this.g == null) {
        } else {
            ArrayList var16 = new ArrayList(this.g.Y);
            Set var17 = this.g.keySet();
            Iterator var18 = var17.iterator();
            boolean var19 = var18.hasNext();
            if (var19) {
                Object var20 = var18.next();
                a6 var21 = b6.v();
                int var22 = var20.intValue();
                var21.g();
                var21.X.w(var22);
                Object var23 = this.g.get(var20);
                if (var23 != null) {
                    Collections.sort(var23);
                    var21.g();
                    var21.X.x(var23);
                }
                g9 var24 = var21.i();
                boolean var25 = var16.add(var24);
                continue;
            }
        }
        var2.g();
        var2.X.G(var16);
        var1.g();
        g9 var26 = var2.i();
        var1.X.z(var26);
        g9 var27 = var1.i();
        return var27;
    }
}
