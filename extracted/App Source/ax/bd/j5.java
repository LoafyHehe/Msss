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
        new Object();
        new Object().Y = p1;
        Object var4 = Objects.requireNonNull(p0);
        new Object().X = p0;
        return;
    }

    public j5(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        new Object();
        return;
    }

    public final void run() {
        this.X.e.A();
        Object var2 = this.Y.Y.k();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 20]
        }
        Class var6 = this.X.e.getClass();
        k.g(this.Y.q);
        l9 var8 = this.X.e.O(this.Y.q);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 23]
        }
        this.X.e.Z(this.Y, var8);
        Class var13 = this.X.e.getClass();
        k.g(this.Y.q);
        l9 var15 = this.X.e.O(this.Y.q);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 5]
        }
        this.X.e.Y(this.Y, var15);
        return;
        k7 var21 = this.X.q.o();
        array[idx] = i6.n0;
        j8 var23 = j8.k(new i6[1]);
        var21.i();
        var21.j();
        l9 var26 = var21.y(0);
        new g5(var21, this.Y, var26, var23);
        var21.w(new g5(var21, this.Y, var26, var23));
        return;
        l1 var30 = this.X.q.q();
        String var31 = var30.o();
        int var32 = this.X.q.Z.q(var31, a1.e0);
        Integer var33 = Integer.valueOf(var32);
        this.Y.set(var33);
        this.Y.notify();
        return;
        this.Y.notify();
        throw this.Y;
        throw this.Y;
    }
}
