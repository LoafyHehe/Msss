// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.o3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.wc.r;
import java.util.concurrent.atomic.AtomicReference;

public final class o3 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public o3(z5 p0, AtomicReference p1) {
        this.q = 1;
        new Object();
        new Object().X = p1;
        Object var4 = Objects.requireNonNull(p0);
        new Object().Y = p0;
        return;
    }

    public o3(r p0, String p1) {
        this.q = 4;
        new Object();
        new Object().X = p0;
        new Object().Y = p1;
        return;
    }

    public o3(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p1;
        this.Y = p0;
        new Object();
        return;
    }

    private final void a() {
        if (b0.a != null && b0.a != 0) {
            // jump to target [offset 18]
        }
        this.X.evaluateJavascript("(function(){})()", 0);
        b0.a = Boolean.TRUE;
        b0.a = Boolean.FALSE;
        boolean var7 = Boolean.FALSE.booleanValue();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 6]
        }
        this.X.evaluateJavascript(this.Y, 0);
        String var12 = "javascript:".concat(this.Y);
        this.X.loadUrl(var12);
        return;
        throw this.X;
    }

    public final void run() {
        g var1 = g.e();
        new StringBuilder("Scheduling work ");
        StringBuilder var3 = new StringBuilder("Scheduling work ").append(this.X.a);
        String var4 = new StringBuilder("Scheduling work ").toString();
        var1.a(a.d, var4);
        array[idx] = this.X;
        this.Y.a.c(new z[1]);
        return;
        this.a();
        return;
        boolean var11 = this.X.X.k();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 121]
        }
        k.g(this.X.Y);
        boolean var16 = this.X.Y.Y.k();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 33]
        }
        String var20 = String.valueOf(this.X.Y.Y);
        new Exception();
        String var22 = "Sign-in succeeded with resolve account failure: ".concat(var20);
        int var23 = Log.wtf("SignInCoordinator", var22, new Exception());
        this.Y.k.b(this.X.Y.Y);
        this.Y.j.b();
        if (new Exception().X != null && new Exception().X != 0) {
            // jump to target [offset 3]
        }
        IInterface var29 = new Exception().X.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        if ((var29 instanceof h) == null || (var29 instanceof h) == 0) {
            // jump to target [offset 6]
        }
        new a(new Exception().X, var29);
        Class var34 = this.Y.j.k.getClass();
        if (new a(new Exception().X, var29) == null || new a(new Exception().X, var29) == 0) {
            // jump to target [offset 19]
        }
        if (this.Y.j.h != null && this.Y.j.h != 0) {
            // jump to target [offset 3]
        }
        this.Y.j.k.c = new a(new Exception().X, var29);
        this.Y.j.k.d = this.Y.j.h;
        if (this.Y.j.k.e == null || this.Y.j.k.e == 0) {
            // jump to target [offset 35]
        }
        this.Y.j.k.a.j(new a(new Exception().X, var29), this.Y.j.h);
        new Exception();
        int var48 = Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
        new c(4);
        this.Y.j.k.a.b(new c(4));
        this.Y.j.k.b(this.Y.j.k.a);
        this.Y.j.j.b();
        return;
        if (this.Y.Z != null && this.Y.Z != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.r0.a("Failed to send app backgrounded");
        this.Y.Z.e0(this.X);
        this.Y.q.o0.r0.v();
        d3.m("Failed to send app backgrounded".o0);
        "Failed to send app backgrounded".o0.o0.b(this.Y.q.o0.r0, "Failed to send app backgrounded to the service");
        return;
        l1 var64 = this.Y.q.q();
        String var65 = var64.o();
        boolean var66 = this.Y.q.Z.s(var65, a1.b0);
        Boolean var67 = Boolean.valueOf(var66);
        this.X.set(var67);
        this.X.notify();
        return;
        this.X.notify();
        throw this.X;
        throw this.X;
        this.Y.e.A();
        if (this.Y.e.H0 == null || this.Y.e.H0 == 0) {
            // jump to target [offset 14]
        }
        new ArrayList();
        this.Y.e.I0 = new ArrayList();
        boolean var80 = new ArrayList().addAll(this.Y.e.H0);
        b9.T(this.Y.e.Y);
        k.g(this.X.q);
        k.d(this.X.q);
        this.Y.e.Y.i();
        this.Y.e.Y.j();
        SQLiteDatabase var86 = this.Y.e.Y.Z();
        int var87 = var86.delete("apps", "app_id=?", var86);
        int var88 = var86.delete("events", "app_id=?", var86);
        int var89 = var86.delete("events_snapshot", "app_id=?", var86);
        int var90 = var86.delete("user_attributes", "app_id=?", var86);
        int var91 = var86.delete("conditional_properties", "app_id=?", var86);
        int var92 = var86.delete("raw_events", "app_id=?", var86);
        int var93 = var86.delete("raw_events_metadata", "app_id=?", var86);
        int var94 = var86.delete("queue", "app_id=?", var86);
        int var95 = var86.delete("audience_filter_values", "app_id=?", var86);
        int var96 = var86.delete("main_event_params", "app_id=?", var86);
        int var97 = var86.delete("default_event_params", "app_id=?", var86);
        int var98 = var86.delete("trigger_uris", "app_id=?", var86);
        int var99 = var86.delete("upload_queue", "app_id=?", var86);
        Object var100 = dc.X.q.get();
        Class var101 = var100.getClass();
        boolean var102 = this.Y.e.Y.q.Z.s(this.X, a1.j1);
        if (var102 == null || var102 == 0) {
            // jump to target [offset 12]
        }
        int var106 = var86.delete("no_data_mode_events", "app_id=?", var86);
        if (var87 <= 0) {
            // jump to target [offset 35]
        }
        d3.m(this.Y.e.Y.q.o0);
        Integer var111 = Integer.valueOf(var87);
        this.Y.e.Y.q.o0.w0.c("Reset analytics data. app, records", this.X.q, var111);
        d3.m(this.Y.e.Y.q.o0);
        v1 var114 = w1.m(this.X.q);
        this.Y.e.Y.q.o0.o0.c("Error resetting analytics data. appId, error", var114, this.Y.e.Y.q.o0.w0);
        if (this.X.q0 == null || this.X.q0 == 0) {
            // jump to target [offset 5]
        }
        this.Y.e.X(this.X);
        return;
        // ... (2 additional opcodes)
    }
}
