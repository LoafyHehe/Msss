// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.o0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Looper;
import android.os.Message;
import ax.vc.f;

public final class o0 extends f {

    public final b a;

    public o0(b p0, Looper p1) {
        this.a = p0;
        new Handler(p1);
        Looper var3 = Looper.getMainLooper();
        return;
    }

    public final void handleMessage(Message p0) {
        int var1 = this.a.w.get();
        if (var1 == p0.arg1) {
            // jump to target [offset 21]
        }
        if (p0.what == 2) {
            // jump to target [offset 8]
        }
        if (p0.what == 1) {
            // jump to target [offset 6]
        }
        if (p0.what != 7) {
            // jump to target [offset 3]
        }
        return;
        Class var15 = p0.obj.getClass();
        p0.obj.c();
        return;
        if (p0.what == 1) {
            // jump to target [offset 9]
        }
        if (p0.what == 7) {
            // jump to target [offset 7]
        }
        if (p0.what != 4) {
            // jump to target [offset 3]
        }
        if (p0.what != 5) {
            // jump to target [offset 10]
        }
        boolean var30 = this.a.f();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 280]
        }
        if (p0.obj.what != 4) {
            // jump to target [offset 80]
        }
        new c(p0.obj.arg2);
        this.a.t = new c(p0.obj.arg2);
        if (this.a.u == null || this.a.u == 0) {
            // jump to target [offset 3]
        }
        String var42 = this.a.x();
        boolean var43 = TextUtils.isEmpty(var42);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 3]
        }
        boolean var47 = TextUtils.isEmpty(0);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 3]
        }
        String var51 = this.a.x();
        Class var52 = Class.forName(var51);
        if (this.a.u == null || this.a.u == 0) {
            // jump to target [offset 3]
        }
        this.a.D(3, 0);
        return;
        if (this.a.t == null || this.a.t == 0) {
            // jump to target [offset 3]
        }
        new c(8);
        this.a.j.a(new c(8));
        long var63 = System.currentTimeMillis();
        return;
        if (p0.obj.what != new c(p0.obj.arg2)) {
            // jump to target [offset 25]
        }
        if (this.a.t == null || this.a.t == 0) {
            // jump to target [offset 3]
        }
        new c(8);
        this.a.j.a(new c(8));
        long var73 = System.currentTimeMillis();
        return;
        if (p0.obj.what != 3) {
            // jump to target [offset 29]
        }
        if ((new c(8).obj instanceof PendingIntent) == null || (new c(8).obj instanceof PendingIntent) == 0) {
            // jump to target [offset 5]
        }
        new c(new c(8).arg2, new c(8).obj);
        this.a.j.a(new c(new c(8).arg2, new c(8).obj));
        long var83 = System.currentTimeMillis();
        return;
        if (p0.obj.what != 6) {
            // jump to target [offset 27]
        }
        this.a.D((new c(8).obj instanceof PendingIntent), new c(8).obj);
        if (this.a.o == null || this.a.o == 0) {
            // jump to target [offset 7]
        }
        this.a.o.w(this.a.j.arg2);
        long var93 = System.currentTimeMillis();
        boolean var94 = b.C(this.a, (new c(8).obj instanceof PendingIntent), 1, new c(8).obj);
        return;
        if (p0.obj.what != 2) {
            // jump to target [offset 22]
        }
        boolean var99 = this.a.a();
        if (var99 == null || var99 == 0) {
            // jump to target [offset 3]
        }
        Class var103 = this.a.obj.getClass();
        this.a.obj.c();
        return;
        if (this.a.obj.what == 2) {
            // jump to target [offset 24]
        }
        if (this.a.obj.what == 1) {
            // jump to target [offset 22]
        }
        if (this.a.obj.what != 7) {
            // jump to target [offset 3]
        }
        String var115 = d.c(this.a.obj.what, "Don't know how to handle message: ");
        new Exception();
        int var117 = Log.wtf("GmsClient", var115, new Exception());
        return;
        if (var115.obj.b == null || var115.obj.b == 0) {
            // jump to target [offset 31]
        }
        // ... (32 additional opcodes)
    }
}
