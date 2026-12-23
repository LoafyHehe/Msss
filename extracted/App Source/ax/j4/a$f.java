// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j4.a$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j4;

import android.util.SparseArray;

final class a$f {

    public final int a;
    public final boolean b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final SparseArray k;

    public a$f(int p0, boolean p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, SparseArray p10) {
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
        return;
    }

    public void a(a$f p0) {
        int var1 = p0.k.size();
        if (0 >= var1) {
            // jump to target [offset 20]
        }
        int var5 = p0.k.keyAt(0);
        Object var6 = p0.k.valueAt(0);
        this.k.put(var5, var6);
        return;
    }
}
