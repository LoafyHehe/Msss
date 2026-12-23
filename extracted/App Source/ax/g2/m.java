// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.os.Bundle;

public final class m implements Runnable {

    public final int X;
    public final String Y;
    public final int Z;
    public final c$n n0;
    public final c$p q;

    public m(int p0, int p1, Bundle p2, c$n p3, c$p p4, String p5) {
        new Object();
        new Object().n0 = p3;
        new Object().q = p4;
        new Object().X = p0;
        new Object().Y = p5;
        new Object().Z = p1;
        return;
    }

    public final void run() {
        IBinder var1 = this.q.a.getBinder();
        Object var2 = this.n0.a.n0.remove(var1);
        Iterator var3 = this.n0.a.Z.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 44]
        }
        Object var8 = var3.next();
        if (var8.c != this.X) {
            // jump to target [offset -17]
        }
        boolean var12 = TextUtils.isEmpty(this.Y);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 6]
        }
        if (this.Z > 0) {
            // jump to target [offset 17]
        }
        new c$f(this.n0.a, var8.a, var8.b, var8.c, this.q);
        var3.remove();
        if (new c$f(this.n0.a, var8.a, var8.b, var8.c, this.q) != null && new c$f(this.n0.a, var8.a, var8.b, var8.c, this.q) != 0) {
            // jump to target [offset 14]
        }
        new c$f(this.n0.a, this.Y, this.Z, this.X, this.q);
        Object var25 = this.n0.a.n0.put(var1, new c$f(this.n0.a, this.Y, this.Z, this.X, this.q));
        var1.linkToDeath(new c$f(this.n0.a, this.Y, this.Z, this.X, this.q), 0);
        return;
        int var28 = Log.w("MBServiceCompat", "IBinder is already dead.");
        return;
    }
}
