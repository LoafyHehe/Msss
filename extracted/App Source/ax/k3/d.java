// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import ax.m2.a0;
import java.util.List;

public final class d {

    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final float k;
    public final String l;

    private d(List p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, float p10, String p11) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        new Object().f = p5;
        new Object().g = p6;
        new Object().h = p7;
        new Object().i = p8;
        new Object().j = p9;
        new Object().k = p10;
        new Object().l = p11;
        return;
    }

    private static byte[] a(a0 p0) {
        int var1 = p0.U();
        int var2 = p0.g();
        p0.c0(var1);
        byte[] var4 = p0.f();
        byte[] var5 = g.j(var4, var2, var1);
        return var5;
    }

    public static d b(a0 p0) {
        p0.c0(4);
        int var2 = p0.M();
        if (r4 == 3) {
            // jump to target [offset 133]
        }
        new ArrayList();
        int var7 = p0.M();
        if (0 >= var7) {
            // jump to target [offset 12]
        }
        byte[] var11 = d.a(p0);
        boolean var12 = new ArrayList().add(var11);
        int var13 = p0.M();
        if (0 >= var13) {
            // jump to target [offset 12]
        }
        byte[] var17 = d.a(p0);
        boolean var18 = new ArrayList().add(var17);
        if (var7 <= 0) {
            // jump to target [offset 65]
        }
        Object var22 = new ArrayList().get(0);
        Object var23 = new ArrayList().get(0);
        g$m var24 = g.C(var23, g.a, var22);
        String var25 = g.f(var24.a, var24.b, var24.c);
        new d(new ArrayList(), r4, -1, -1, -1, -1, -1, -1, -1, 16, 1065353216, var25);
        return new d(new ArrayList(), r4, -1, -1, -1, -1, -1, -1, -1, 16, 1065353216, var25);
        new IllegalStateException();
        throw new IllegalStateException();
        a0 var30 = a0.a("Error parsing AVC config", -1);
        throw var30;
    }
}
