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
        super();
        this.X = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.Y = p0;
        return;
    }

    public o3(r p0, String p1) {
        this.q = 4;
        super();
        this.X = p0;
        this.Y = p1;
        return;
    }

    public o3(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p1;
        this.Y = p0;
        super();
        return;
    }

    private final void a() {
        if (b0.a == null) {
            this.X.evaluateJavascript("(function(){})()", null);
            b0.a = Boolean.TRUE;
            b0.a = Boolean.FALSE;
        }
        boolean var2 = b0.a.booleanValue();
        if (var2) {
            this.X.evaluateJavascript(this.Y, null);
        } else {
            String var3 = "javascript:".concat(this.Y);
            this.X.loadUrl(var3);
        }
        return;
        throw var1;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        g var1 = g.e();
        StringBuilder var2 = new StringBuilder("Scheduling work ");
        var2.append(this.X.a);
        String var3 = var2.toString();
        var1.a(a.d, var3);
        new z[1][0] = this.X;
        this.Y.a.c(new z[1]);
        return;
        this.a();
        return;
        boolean var4 = this.X.X.k();
        if (var4) {
            k.g(this.X.Y);
            boolean var5 = this.X.Y.Y.k();
            if (!var5) {
                String var6 = String.valueOf(this.X.Y.Y);
                Exception var7 = new Exception();
                String var8 = "Sign-in succeeded with resolve account failure: ".concat(var6);
                int var9 = Log.wtf("SignInCoordinator", var8, var7);
                this.Y.k.b(this.X.Y.Y);
                this.Y.j.b();
            } else {
                if (this.X.Y.X == null) {
                } else {
                    IInterface var10 = this.X.Y.X.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                    if ((var10 instanceof h)) {
                    } else {
                        a var11 = new a(this.X.Y.X, "com.google.android.gms.common.internal.IAccountAccessor");
                    }
                }
                Class var12 = this.Y.k.getClass();
                if (var11 != null) {
                    if (this.Y.h == null) {
                    } else {
                        this.Y.k.c = var11;
                        this.Y.k.d = this.Y.h;
                        if (!this.Y.k.e) { break; }
                        this.Y.k.a.j(var11, this.Y.h);
                    }
                }
                Exception var13 = new Exception();
                int var14 = Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", var13);
                c var15 = new c(4);
                this.Y.k.b(var15);
                this.Y.k.b(this.X.X);
                this.Y.j.b();
            }
        }
        return;
        if (this.Y.Z == null) {
            d3.m(this.Y.q.o0);
            this.Y.q.o0.r0.a("Failed to send app backgrounded");
        } else {
            this.Y.Z.e0(this.X);
            this.Y.v();
            d3.m(this.Y.q.o0);
            this.Y.q.o0.o0.b(var16, "Failed to send app backgrounded to the service");
        }
        return;
        l1 var17 = this.Y.q.q();
        String var18 = var17.o();
        boolean var19 = this.Y.q.Z.s(var18, a1.b0);
        Boolean var20 = Boolean.valueOf(var19);
        this.X.set(var20);
        this.X.notify();
        return;
        this.X.notify();
        throw var22;
        throw var21;
        this.Y.e.A();
        if (this.Y.e.H0 != null) {
            ArrayList var23 = new ArrayList();
            this.Y.e.I0 = var23;
            boolean var24 = var23.addAll(this.Y.e.H0);
        }
        b9.T(this.Y.e.Y);
        k.g(this.X.q);
        k.d(this.X.q);
        this.Y.e.Y.i();
        this.Y.e.Y.j();
        SQLiteDatabase var25 = this.Y.e.Y.Z();
        int var26 = var25.delete("apps", "app_id=?", var25);
        int var27 = var25.delete("events", "app_id=?", var25);
        int var28 = var25.delete("events_snapshot", "app_id=?", var25);
        int var29 = var25.delete("user_attributes", "app_id=?", var25);
        int var30 = var25.delete("conditional_properties", "app_id=?", var25);
        int var31 = var25.delete("raw_events", "app_id=?", var25);
        int var32 = var25.delete("raw_events_metadata", "app_id=?", var25);
        int var33 = var25.delete("queue", "app_id=?", var25);
        int var34 = var25.delete("audience_filter_values", "app_id=?", var25);
        int var35 = var25.delete("main_event_params", "app_id=?", var25);
        int var36 = var25.delete("default_event_params", "app_id=?", var25);
        int var37 = var25.delete("trigger_uris", "app_id=?", var25);
        int var38 = var25.delete("upload_queue", "app_id=?", var25);
        Object var39 = dc.X.q.get();
        Class var40 = var39.getClass();
        boolean var41 = this.Y.e.Y.q.Z.s(var21, a1.j1);
        if (var41) {
            int var42 = var25.delete("no_data_mode_events", "app_id=?", var25);
        } else {
            if (((((((((((((var26 + var27) + var28) + var29) + var30) + var31) + var32) + var33) + var34) + var35) + var36) + var37) + var38) <= 0) { break; }
            d3.m(this.Y.e.Y.q.o0);
            Integer var44 = Integer.valueOf(((((((((((((var26 + var27) + var28) + var29) + var30) + var31) + var32) + var33) + var34) + var35) + var36) + var37) + var38));
            this.Y.e.Y.q.o0.w0.c("Reset analytics data. app, records", this.X.q, var44);
        }
        d3.m(this.Y.e.Y.q.o0);
        v1 var45 = w1.m(this.X.q);
        this.Y.e.Y.q.o0.o0.c("Error resetting analytics data. appId, error", var45, var43);
        if (this.X.q0) {
            this.Y.e.X(this.X);
        }
        return;
    }
}
