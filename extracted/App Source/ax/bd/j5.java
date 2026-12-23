// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.j5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.atomic.AtomicReference;

public final class j5 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public j5(z5 p0, AtomicReference p1) {
        this.q = 0;
        super();
        this.Y = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.X = p0;
        return;
    }

    public j5(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        this.X.e.A();
        Object var1 = this.Y.Y.k();
        if (var1 == null) {
            Class var2 = this.X.e.getClass();
            k.g(this.Y.q);
            l9 var3 = this.X.e.O(this.Y.q);
            if (var3 == null) { break; }
            this.X.e.Z(this.Y, var3);
        } else {
            Class var4 = this.X.e.getClass();
            k.g(this.Y.q);
            l9 var5 = this.X.e.O(this.Y.q);
            if (var5 != null) {
                this.X.e.Y(this.Y, var5);
            }
        }
        return;
        k7 var6 = this.X.q.o();
        new i6[1][0] = i6.n0;
        j8 var7 = j8.k(new i6[1]);
        var6.i();
        var6.j();
        l9 var8 = var6.y(false);
        g5 var9 = new g5(var6, this.Y, var8, var7);
        var6.w(var9);
        return;
        l1 var10 = this.X.q.q();
        String var11 = var10.o();
        int var12 = this.X.q.Z.q(var11, a1.e0);
        Integer var13 = Integer.valueOf(var12);
        this.Y.set(var13);
        this.Y.notify();
        return;
        this.Y.notify();
        throw var15;
        throw var14;
    }
}
