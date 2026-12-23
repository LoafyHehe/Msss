// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.j7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import ax.fc.c;

public final class j7 implements ServiceConnection, b$a, b$b {

    public q1 X;
    public final k7 Y;
    public boolean q;

    public j7(k7 p0) {
        new Object();
        new Object().Y = p0;
        return;
    }

    public final void a() {
        this.Y.i();
        if (this.q == null || this.q == 0) {
            // jump to target [offset 24]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.w0.a("Connection attempt already in progress");
        return;
        if (this.X == null || this.X == 0) {
            // jump to target [offset 38]
        }
        boolean var11 = this.X.f();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 10]
        }
        boolean var15 = this.X.a();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 22]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.w0.a("Already awaiting connection attempt");
        return;
        Looper var22 = Looper.getMainLooper();
        b1 var23 = g.a(this.Y.q.q);
        new b(this.Y.q.q, var22, var23, g.b, 93, this, this, 0);
        this.X = new b(this.Y.q.q, var22, var23, g.b, 93, this, this, 0);
        d3.m(this.Y.q.o0);
        this.Y.q.o0.w0.a("Connecting to remote service");
        this.q = 1;
        k.g(this.X);
        this.X.q();
        return;
        throw this.X;
    }

    public final void n() {
        d3.m(this.Y.q.p0);
        this.Y.q.p0.n();
        k.g(this.X);
        IInterface var4 = this.X.w();
        d3.m(this.Y.q.p0);
        new d4(this, var4);
        this.Y.q.p0.r(new d4(this, var4));
        this.X = 0;
        this.q = 0;
        return;
        throw 0;
    }

    public final void onServiceConnected(ComponentName p0, IBinder p1) {
        d3.m(this.Y.q.p0);
        this.Y.q.p0.n();
        if (p1 != null && p1 != 0) {
            // jump to target [offset 27]
        }
        this.q = 0;
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.a("Service connected with null binder");
        return;
        String var10 = "Service connected with null binder".getInterfaceDescriptor();
        boolean var11 = "com.google.android.gms.measurement.internal.IMeasurementService".equals(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 41]
        }
        IInterface var15 = "Service connected with null binder".queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        if ((var15 instanceof e1) == null || (var15 instanceof e1) == 0) {
            // jump to target [offset 6]
        }
        new b1("Service connected with null binder");
        d3.m(this.Y.q.o0);
        this.Y.q.o0.w0.a("Bound to IMeasurementService interface");
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.b("Bound to IMeasurementService interface", "Got binder with a wrong descriptor");
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.a("Service connect failed to get IMeasurementService");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 22]
        }
        this.q = this.Y.q.o0.o0;
        a var30 = a.a();
        var30.b(this.Y.q.q, this.Y.Y);
        d3.m(this.Y.q.p0);
        new x(this, this.Y.q.q, 3);
        this.Y.q.p0.r(new x(this, this.Y.q.q, 3));
        return;
        throw this.Y.q.p0;
    }

    public final void onServiceDisconnected(ComponentName p0) {
        d3.m(this.Y.q.p0);
        this.Y.q.p0.n();
        d3.m(this.Y.q.o0);
        this.Y.q.o0.v0.a("Service disconnected");
        d3.m(this.Y.q.p0);
        new l5(this, p0, 1);
        this.Y.q.p0.r(new l5(this, p0, 1));
        return;
    }

    public final void r(c p0) {
        d3.m(this.Y.q.p0);
        this.Y.q.p0.n();
        if (this.Y.q.o0 == null || this.Y.q.o0 == 0) {
            // jump to target [offset 7]
        }
        if (this.Y.q.o0.X == null || this.Y.q.o0.X == 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        0.w0.b(p0, "Service connection failed");
        this.q = 0;
        this.X = 0;
        d3.m(this.Y.q.p0);
        new i7(this, p0);
        this.Y.q.p0.r(new i7(this, p0));
        return;
        throw p0;
    }

    public final void w(int p0) {
        d3.m(this.Y.q.p0);
        this.Y.q.p0.n();
        d3.m(this.Y.q.o0);
        this.Y.q.o0.v0.a("Service connection suspended");
        d3.m(this.Y.q.p0);
        new f7(this, 0);
        this.Y.q.p0.r(new f7(this, 0));
        return;
    }
}
