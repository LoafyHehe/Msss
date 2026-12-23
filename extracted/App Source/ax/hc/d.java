// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import ax.a0.b;
import ax.fc.c;
import ax.fc.f;
import ax.gc.c;
import ax.ic.n;
import ax.ic.x;
import ax.kc.d;
import ax.uc.i;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.atomic.AtomicInteger;

public final class d implements Handler$Callback {

    public static d A0;
    public static final Status x0;
    public static final Status y0;
    public static final Object z0;
    public boolean X;
    public n Y;
    public d Z;
    public final Context n0;
    public final f o0;
    public final x p0;
    public long q;
    public final AtomicInteger q0;
    public final AtomicInteger r0;
    public final ConcurrentHashMap s0;
    public final b t0;
    public final b u0;
    public final i v0;
    public boolean w0;

    static {
        new Status(4, "Sign-out occurred while this API call was in progress.", 0, 0);
        d.x0 = new Status(4, "Sign-out occurred while this API call was in progress.", 0, 0);
        new Status(4, "The user must be signed in to make this API call.", 0, 0);
        d.y0 = new Status(4, "The user must be signed in to make this API call.", 0, 0);
        new Object();
        d.z0 = new Object();
        return;
    }

    public d(Context p0, Looper p1, f p2) {
        new Object();
        new Object().q = 10000L;
        new Object().X = 0;
        new AtomicInteger(1);
        new Object().q0 = new AtomicInteger(1);
        new AtomicInteger(0);
        new Object().r0 = new AtomicInteger(0);
        new ConcurrentHashMap(5, 1061158912, 1);
        new Object().s0 = new ConcurrentHashMap(5, 1061158912, 1);
        new b(0);
        new Object().t0 = new b(0);
        new b(0);
        new Object().u0 = new b(0);
        new Object().w0 = 1;
        new Object().n0 = p0;
        new Handler(p1, new Object());
        Looper var17 = Looper.getMainLooper();
        new Object().v0 = new Handler(p1, new Object());
        new Object().o0 = p2;
        new x(p2);
        new Object().p0 = new x(p2);
        PackageManager var22 = p0.getPackageManager();
        if (s0.v0 != null && s0.v0 != 0) {
            // jump to target [offset 24]
        }
        boolean var26 = e.a();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 11]
        }
        boolean var30 = var22.hasSystemFeature("android.hardware.type.automotive");
        if (var30 == null || var30 == 0) {
            // jump to target [offset 3]
        }
        Boolean var34 = Boolean.valueOf(0);
        s0.v0 = var34;
        boolean var36 = var34.booleanValue();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 4]
        }
        new Object().w0 = 0;
        Message var41 = new Handler(p1, new Object()).obtainMessage(6);
        boolean var42 = new Handler(p1, new Object()).sendMessage(var41);
        return;
    }

    public static Status c(a p0, c p1) {
        String var1 = String.valueOf(p1);
        String var2 = y5.k("API: ", p0.b.b, " is not available on this device. Connection failed with: ", var1);
        new Status(17, var2, p1.Y, p1);
        return new Status(17, var2, p1.Y, p1);
    }

    @ResultIgnorabilityUnspecified
    public static d e(Context p0) {
        if (d.A0 != null && d.A0 != 0) {
            // jump to target [offset 27]
        }
        HandlerThread var4 = g.b();
        Looper var5 = var4.getLooper();
        Context var6 = p0.getApplicationContext();
        new d(var6, var5, f.d);
        d.A0 = new d(var6, var5, f.d);
        return new d(var6, var5, f.d);
        throw var6;
    }

    public final boolean a() {
        if (this.X == null || this.X == 0) {
            // jump to target [offset 3]
        }
        l var4 = l.a();
        if (var4.a == null || var4.a == 0) {
            // jump to target [offset 6]
        }
        if (var4.a.X == null || var4.a.X == 0) {
            // jump to target [offset 19]
        }
        int var11 = this.p0.a.get(203400000, -1);
        if (var11 == -1) {
            // jump to target [offset 7]
        }
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    @ResultIgnorabilityUnspecified
    public final boolean b(c p0, int p1) {
        Class var1 = this.o0.getClass();
        boolean var2 = a.a(this.n0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        if (p0.X == null || p0.X == 0) {
            // jump to target [offset 6]
        }
        if (p0.Y == null || p0.Y == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        Intent var15 = this.o0.a(this.n0, p0.X, 0);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 5]
        }
        PendingIntent var22 = PendingIntent.getActivity(this.n0, 0, var15, 134217728);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 37]
        }
        new Intent(this.n0, GoogleApiActivity.class);
        Intent var27 = new Intent(this.n0, GoogleApiActivity.class).putExtra("pending_intent", var22);
        Intent var28 = new Intent(this.n0, GoogleApiActivity.class).putExtra("failing_client_id", p1);
        Intent var29 = new Intent(this.n0, GoogleApiActivity.class).putExtra("notify_manager", 1);
        PendingIntent var30 = PendingIntent.getActivity(this.n0, 0, new Intent(this.n0, GoogleApiActivity.class), h.a);
        this.o0.f(this.n0, p0.X, var30);
        return 1;
        return 0;
    }

    @ResultIgnorabilityUnspecified
    public final v d(c p0) {
        Object var1 = this.s0.get(p0.e);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 10]
        }
        new v(this, p0);
        Object var6 = this.s0.put(p0.e, new v(this, p0));
        boolean var7 = new v(this, p0).f.o();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        boolean var11 = this.u0.add(p0.e);
        new v(this, p0).k();
        return new v(this, p0);
    }

    public final void f(c p0, int p1) {
        boolean var1 = this.b(p0, p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 13]
        }
        Message var5 = this.v0.obtainMessage(5, p1, 0, p0);
        boolean var6 = this.v0.sendMessage(var5);
        return;
    }

    public final boolean handleMessage(Message p0) {
        new StringBuilder("Unknown message id: ");
        StringBuilder var2 = new StringBuilder("Unknown message id: ").append(p0.what);
        String var3 = new StringBuilder("Unknown message id: ").toString();
        int var4 = Log.w("GoogleApiManager", var3);
        return 0;
        this.X = 0;
        return 1;
        if (r13 != null && r13 != 0) {
            // jump to target [offset 34]
        }
        array[idx] = var3.obj.a;
        List var12 = Arrays.asList(new i[1]);
        new n(var3.obj.b, var12);
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 13]
        }
        new c(this.n0, d.k, "Unknown message id: ", c$a.c);
        this.Z = new c(this.n0, d.k, "Unknown message id: ", c$a.c);
        c0 var19 = new c(this.n0, d.k, "Unknown message id: ", c$a.c).c(new n(var3.obj.b, var12));
        return 1;
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 73]
        }
        if (this.Y.q != var3.obj.b) {
            // jump to target [offset 30]
        }
        if (this.Y.X == null || this.Y.X == 0) {
            // jump to target [offset 11]
        }
        int var30 = this.Y.X.size();
        if (var30 < new n(var3.obj.b, var12).d) {
            // jump to target [offset 3]
        }
        if (this.Y.X != null && this.Y.X != 0) {
            // jump to target [offset 9]
        }
        new ArrayList();
        this.Y.X = new ArrayList();
        boolean var39 = new ArrayList().add(new c(this.n0, d.k, "Unknown message id: ", c$a.c));
        this.v0.removeMessages(17);
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 32]
        }
        if (this.Y.q > 0) {
            // jump to target [offset 8]
        }
        boolean var47 = this.a();
        if (var47 == null || var47 == 0) {
            // jump to target [offset 20]
        }
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 13]
        }
        new c(this.n0, d.k, this.Y, c$a.c);
        this.Z = new c(this.n0, d.k, this.Y, c$a.c);
        c0 var56 = new c(this.n0, d.k, this.Y, c$a.c).c(this.Y);
        this.Y = 0;
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 778]
        }
        new ArrayList();
        boolean var62 = new ArrayList().add(new c(this.n0, d.k, "Unknown message id: ", c$a.c));
        new n(var3.obj.b, new ArrayList());
        this.Y = new n(var3.obj.b, new ArrayList());
        Message var65 = this.v0.obtainMessage(17);
        boolean var66 = this.v0.sendMessageDelayed(var65, new n(var3.obj.b, var12).c, this.Y);
        return 1;
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 749]
        }
        if (this.Y.q > 0) {
            // jump to target [offset 8]
        }
        boolean var74 = this.a();
        if (var74 == null || var74 == 0) {
            // jump to target [offset 20]
        }
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 13]
        }
        new c(this.n0, d.k, new n(var3.obj.b, var12).c, c$a.c);
        this.Z = new c(this.n0, d.k, new n(var3.obj.b, var12).c, c$a.c);
        c0 var83 = new c(this.n0, d.k, new n(var3.obj.b, var12).c, c$a.c).c(this.Y);
        this.Y = 0;
        return 1;
        boolean var86 = c$a.c.containsKey(this.Y.obj.a);
        if (var86 == null || var86 == 0) {
            // jump to target [offset 706]
        }
        Object var90 = c$a.c.get(this.Y.obj.a);
        boolean var91 = var90.n.remove(this.Y.obj);
        if (var91 == null || var91 == 0) {
            // jump to target [offset 684]
        }
        var90.q.v0.removeMessages(15, this.Y.obj);
        var90.q.v0.removeMessages(16, this.Y.obj);
        int var97 = var90.e.size();
        new ArrayList(var97);
        Iterator var99 = var90.e.iterator();
        boolean var100 = var99.hasNext();
        if (var100 == null || var100 == 0) {
            // jump to target [offset 42]
        }
        Object var104 = var99.next();
        if ((var104 instanceof b0) == null || (var104 instanceof b0) == 0) {
            // jump to target [offset -14]
        }
        e[] var108 = var104.g(var90);
        if (var108 == null || var108 == 0) {
            // jump to target [offset -23]
        }
        if (0 >= 17) {
            // jump to target [offset -27]
        }
        boolean var115 = j.a(var108[idx], this.Y.obj.b);
        if (var115 == null || var115 == 0) {
            // jump to target [offset 8]
        }
        if (0 < 0) {
            // jump to target [offset -37]
        }
        // ... (304 additional opcodes)
    }
}
