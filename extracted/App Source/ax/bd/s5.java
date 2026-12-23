// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.s5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.List;

public final class s5 implements Runnable {

    public final List X;
    public final z5 q;

    public s5(z5 p0, List p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    public final void run() {
        this.q.i();
        if (Build$VERSION.SDK_INT >= 30) {
            // jump to target [offset 3]
        }
        return;
        d3.k(this.q.q.n0);
        SparseArray var7 = this.q.q.n0.o();
        Iterator var8 = this.X.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 40]
        }
        Object var13 = var8.next();
        boolean var14 = var7.contains(var13.Y);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 18]
        }
        Object var18 = var7.get(var13.Y);
        long var19 = var18.longValue();
        if (r8 >= 0) {
            // jump to target [offset -34]
        }
        PriorityQueue var23 = this.q.F();
        boolean var24 = var23.add(var13);
        this.q.G();
        return;
    }
}
