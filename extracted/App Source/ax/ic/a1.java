// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.a1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Message;

public final class a1 implements Handler$Callback {

    public final b1 q;

    public a1(b1 p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final boolean handleMessage(Message p0) {
        if (p0.what == null || p0.what == 0) {
            // jump to target [offset 79]
        }
        if (p0.what == 1) {
            // jump to target [offset 3]
        }
        return 0;
        Object var8 = this.q.d.get(p0.obj);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 51]
        }
        if (var8.X != 3) {
            // jump to target [offset 46]
        }
        String var15 = String.valueOf(p0.obj);
        String var16 = "Timeout waiting for ServiceConnection callback ".concat(var15);
        new Exception();
        int var18 = Log.e("GmsClientSupervisor", var16, new Exception());
        if (var8.o0 != null && var8.o0 != 0) {
            // jump to target [offset 7]
        }
        if (p0.obj.c != null && p0.obj.c != 0) {
            // jump to target [offset 14]
        }
        k.g(p0.obj.b);
        new ComponentName(p0.obj.b, "unknown");
        var8.onServiceDisconnected(new ComponentName(p0.obj.b, "unknown"));
        return 1;
        throw p0.obj.b;
        Object var30 = this.q.d.get(p0.obj.b.obj);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 47]
        }
        boolean var34 = var30.q.isEmpty();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 39]
        }
        if (var30.Y == null || var30.Y == 0) {
            // jump to target [offset 25]
        }
        var30.p0.f.removeMessages(1, var30.n0);
        var30.p0.g.b(var30.p0.e, var30);
        var30.Y = var8;
        var30.X = 2;
        Object var45 = this.q.d.remove(p0.obj.b.obj);
        return 1;
        throw p0.obj.b.obj;
    }
}
