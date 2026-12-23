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
        super();
        this.q = p0;
        this.X = p1;
        return;
    }

    public final void run() {
        this.q.i();
        if (Build$VERSION.SDK_INT < 30) {
            return;
        }
        d3.k(this.q.q.n0);
        SparseArray var1 = this.q.q.n0.o();
        Iterator var2 = this.X.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            boolean var5 = var1.contains(var4.Y);
            if (var5) {
                Object var6 = var1.get(var4.Y);
                long var7 = var6.longValue();
                if (Long.compare(var7, var4.X) >= 0) { continue; }
            }
            PriorityQueue var8 = this.q.F();
            boolean var9 = var8.add(var4);
            continue;
        }
        this.q.G();
        return;
    }
}
