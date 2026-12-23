// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import ax.a0.a;
import ax.h.b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public abstract class c extends Service {

    static final boolean r0;
    private final c$n X;
    final c$f Y;
    final ArrayList Z;
    final a n0;
    c$f o0;
    final c$q p0;
    private c$g q;
    MediaSessionCompat$Token q0;

    static {
        boolean var1 = Log.isLoggable("MBServiceCompat", 3);
        c.r0 = var1;
        return;
    }

    public c() {
        new Service();
        new c$n(new Service());
        new Service().X = new c$n(new Service());
        new c$f(new Service(), "android.media.session.MediaController", -1, -1, 0);
        new Service().Y = new c$f(new Service(), "android.media.session.MediaController", -1, -1, 0);
        new ArrayList();
        new Service().Z = new ArrayList();
        new a();
        new Service().n0 = new a();
        new Handler();
        new Handler().a = new Service();
        new Service().p0 = new Handler();
        return;
    }

    public void A(MediaSessionCompat$Token p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 31]
        }
        if (this.q0 != null && this.q0 != 0) {
            // jump to target [offset 21]
        }
        this.q0 = p0;
        new d(this.q, p0);
        this.q.d.p0.a(new d(this.q, p0));
        return;
        d.u("The session token has already been set");
        return;
        g.l("Session token may not be null");
        return;
    }

    public void dump(FileDescriptor p0, PrintWriter p1, String[] p2) {
        return;
    }

    public void f(String p0, c$f p1, IBinder p2, Bundle p3) {
        Object var1 = p1.e.get(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        new ArrayList();
        Iterator var6 = new ArrayList().iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 23]
        }
        Object var11 = var6.next();
        if (p2 != var11.a) {
            // jump to target [offset -14]
        }
        boolean var15 = q0.c(p3, var11.b);
        if (var15 == null || var15 == 0) {
            // jump to target [offset -24]
        }
        return;
        new c(p2, p3);
        boolean var21 = new ArrayList().add(new c(p2, p3));
        Object var22 = p1.e.put(p0, new ArrayList());
        this.w(p0, p1, p3, 0);
        this.o0 = p1;
        this.t(p0, p3);
        this.o0 = 0;
        return;
    }

    public List g(List p0, Bundle p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        int var5 = p1.getInt("android.media.browse.extra.PAGE", -1);
        int var6 = p1.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (var5 != -1) {
            // jump to target [offset 5]
        }
        if (var6 != -1) {
            // jump to target [offset 3]
        }
        return 0;
        if (var5 < 0) {
            // jump to target [offset 27]
        }
        if (var6 < 1) {
            // jump to target [offset 24]
        }
        int var20 = 0.size();
        if (-1 < var20) {
            // jump to target [offset 3]
        }
        int var24 = 0.size();
        if ("android.media.browse.extra.PAGE_SIZE" <= var24) {
            // jump to target [offset 6]
        }
        int var28 = 0.size();
        List var29 = 0.subList(-1, var28);
        return var29;
        return Collections.EMPTY_LIST;
    }

    public MediaSessionCompat$Token i() {
        return this.q0;
    }

    public void j(Message p0) {
        Bundle var1 = p0.getData();
        new StringBuilder("Unhandled message: ");
        StringBuilder var3 = new StringBuilder("Unhandled message: ").append(p0);
        StringBuilder var4 = new StringBuilder("Unhandled message: ").append("\n  Service version: 2\n  Client version: ");
        StringBuilder var5 = new StringBuilder("Unhandled message: ").append(p0.arg1);
        String var6 = new StringBuilder("Unhandled message: ").toString();
        int var7 = Log.w("MBServiceCompat", var6);
        return;
        Bundle var9 = "MBServiceCompat".getBundle("data_custom_action_extras");
        MediaSessionCompat.a(var9);
        String var11 = "MBServiceCompat".getString("data_custom_action");
        Parcelable var12 = "MBServiceCompat".getParcelable("data_result_receiver");
        new c$p(var6.replyTo);
        Class var14 = this.X.getClass();
        boolean var15 = TextUtils.isEmpty(var11);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 181]
        }
        if (var12 != null && var12 != 0) {
            // jump to target [offset 4]
        }
        new p(this.X, new c$p(var6.replyTo), var11, var9, var12);
        this.X.a.p0.a(new p(this.X, new c$p(var6.replyTo), var11, var9, var12));
        return;
        Bundle var25 = var12.getBundle("data_search_extras");
        MediaSessionCompat.a(var25);
        String var27 = var12.getString("data_search_query");
        Parcelable var28 = var12.getParcelable("data_result_receiver");
        new c$p(this.X.a.p0.replyTo);
        Class var30 = this.X.getClass();
        boolean var31 = TextUtils.isEmpty(var27);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 124]
        }
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        new o(this.X, new c$p(this.X.a.p0.replyTo), var27, var25, var28);
        this.X.a.p0.a(new o(this.X, new c$p(this.X.a.p0.replyTo), var27, var25, var28));
        return;
        new c$p(this.X.a.p0.replyTo);
        new n(this.X, new c$p(this.X.a.p0.replyTo));
        this.X.a.p0.a(new n(this.X, new c$p(this.X.a.p0.replyTo)));
        return;
        Bundle var45 = this.X.getBundle(var25);
        MediaSessionCompat.a(var45);
        new c$p(this.X.a.p0.replyTo);
        String var48 = this.X.getString(var27);
        int var49 = this.X.getInt(new c$p(this.X.a.p0.replyTo));
        int var50 = this.X.getInt(this.X);
        new m(var50, var49, var45, this.X, new c$p(this.X.a.p0.replyTo), var48);
        this.X.a.p0.a(new m(var50, var49, var45, this.X, new c$p(this.X.a.p0.replyTo), var48));
        return;
        String var54 = this.X.getString(this.X);
        Parcelable var55 = this.X.getParcelable(new c$p(this.X.a.p0.replyTo));
        new c$p(this.X.a.p0.replyTo);
        Class var57 = this.X.getClass();
        boolean var58 = TextUtils.isEmpty(var54);
        if (var58 != null && var58 != 0) {
            // jump to target [offset 17]
        }
        if (var55 != null && var55 != 0) {
            // jump to target [offset 3]
        }
        new l(this.X, new c$p(this.X.a.p0.replyTo), var54, var55);
        this.X.a.p0.a(new l(this.X, new c$p(this.X.a.p0.replyTo), var54, var55));
        return;
        String var68 = var55.getString(this.X);
        IBinder var69 = var55.getBinder(var54);
        new c$p(this.X.a.p0.replyTo);
        new k(this.X, new c$p(this.X.a.p0.replyTo), var68, var69);
        this.X.a.p0.a(new k(this.X, new c$p(this.X.a.p0.replyTo), var68, var69));
        return;
        Bundle var74 = var69.getBundle("data_options");
        MediaSessionCompat.a(var74);
        String var76 = var69.getString(this.X);
        IBinder var77 = var69.getBinder(new c$p(this.X.a.p0.replyTo));
        new c$p(this.X.a.p0.replyTo);
        new j(this.X, new c$p(this.X.a.p0.replyTo), var76, var77, var74);
        this.X.a.p0.a(new j(this.X, new c$p(this.X.a.p0.replyTo), var76, var77, var74));
        return;
        new c$p(this.X.a.p0.replyTo);
        new i(this.X, new c$p(this.X.a.p0.replyTo));
        this.X.a.p0.a(new i(this.X, new c$p(this.X.a.p0.replyTo)));
        return;
        Bundle var86 = this.X.getBundle(var45);
        MediaSessionCompat.a(var86);
        String var88 = this.X.getString(var49);
        int var89 = this.X.getInt(new k(this.X, new c$p(this.X.a.p0.replyTo), var68, var69));
        int var90 = this.X.getInt(var68);
        new c$p(this.X.a.p0.replyTo);
        boolean var92 = this.X.a.l(var88, var90);
        if (var92 == null || var92 == 0) {
            // jump to target [offset 13]
        }
        new h(var89, var90, var86, this.X, new c$p(this.X.a.p0.replyTo), var88);
        this.X.a.p0.a(new h(var89, var90, var86, this.X, new c$p(this.X.a.p0.replyTo), var88));
        return;
        new StringBuilder("Package/uid mismatch: uid=");
        StringBuilder var100 = new StringBuilder("Package/uid mismatch: uid=").append(var90);
        StringBuilder var101 = new StringBuilder("Package/uid mismatch: uid=").append(" package=");
        StringBuilder var102 = new StringBuilder("Package/uid mismatch: uid=").append(var88);
        String var103 = new StringBuilder("Package/uid mismatch: uid=").toString();
        new IllegalArgumentException(var103);
        throw new IllegalArgumentException(var103);
    }

    public boolean l(String p0, int p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        PackageManager var5 = this.getPackageManager();
        String[] var6 = var5.getPackagesForUid(p1);
        if (0 >= var5) {
            // jump to target [offset 15]
        }
        boolean var10 = var6[idx].equals(p0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void m(String p0, Bundle p1, c$l p2) {
        if (p2.b != null && p2.b != 0) {
            // jump to target [offset 13]
        }
        if (p2.c != null && p2.c != 0) {
            // jump to target [offset 9]
        }
        p2.c = 1;
        p2.b();
        return;
        d.t(p2.a, "sendError() called when either sendResult() or sendError() had already been called for: ");
        return;
    }

    public abstract c$e n(String p0, int p1, Bundle p2);

    public abstract void o(String p0, c$l p1);

    public IBinder onBind(Intent p0) {
        IBinder var1 = this.q.b.onBind(p0);
        return var1;
    }

    public void onCreate() {
        super.onCreate();
        if (Build$VERSION.SDK_INT < 28) {
            // jump to target [offset 10]
        }
        new c$j(this);
        this.q = new c$j(this);
        if (new c$j(this) < 26) {
            // jump to target [offset 10]
        }
        new c$j(this);
        this.q = new c$j(this);
        if (new c$j(this) < 23) {
            // jump to target [offset 10]
        }
        new c$i(this);
        this.q = new c$i(this);
        new c$h(this);
        this.q = new c$h(this);
        new c$h(this).a();
        return;
    }

    public void onDestroy() {
        this.p0.a = 0;
        return;
    }

    public void p(String p0, c$l p1, Bundle p2) {
        p1.d = 1;
        this.o(p0, p1);
        return;
    }

    public void r(String p0, c$l p1) {
        p1.d = 2;
        p1.d(0);
        return;
    }

    public void s(String p0, Bundle p1, c$l p2) {
        p2.d = 4;
        p2.d(0);
        return;
    }

    public void t(String p0, Bundle p1) {
        return;
    }

    public void u(String p0) {
        return;
    }

    public void v(String p0, Bundle p1, c$f p2, b p3) {
        new c$d(p0, p3);
        this.o0 = p2;
        this.m(p0, p1, new c$d(p0, p3));
        this.o0 = 0;
        boolean var5 = new c$d(p0, p3).a();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return;
        y5.o("onCustomAction must call detach() or sendResult() or sendError() before returning for action=", p0, " extras=", p1);
        return;
    }

    public void w(String p0, c$f p1, Bundle p2, Bundle p3) {
        new c$a(this, p0, p1, p0, p2, p3);
        this.o0 = p1;
        if (p2 != null && p2 != 0) {
            // jump to target [offset 6]
        }
        this.o(p0, new c$a(this, p0, p1, p0, p2, p3));
        this.p(p0, new c$a(this, p0, p1, p0, p2, p3), p2);
        this.o0 = 0;
        boolean var9 = new c$a(this, p0, p1, p0, p2, p3).a();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return;
        new StringBuilder("onLoadChildren must call detach() or sendResult() before returning for package=");
        String var15 = a0.c(new StringBuilder("onLoadChildren must call detach() or sendResult() before returning for package="), p1.a, " id=", p0);
        d.u(var15);
        return;
    }

    public void x(String p0, c$f p1, b p2) {
        new c$b(p0, p2);
        this.o0 = p1;
        this.r(p0, new c$b(p0, p2));
        this.o0 = 0;
        boolean var5 = new c$b(p0, p2).a();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return;
        String var10 = e.a("onLoadItem must call detach() or sendResult() before returning for id=", p0);
        d.u(var10);
        return;
    }

    public void y(String p0, Bundle p1, c$f p2, b p3) {
        new c$c(p0, p3);
        this.o0 = p2;
        this.s(p0, p1, new c$c(p0, p3));
        this.o0 = 0;
        boolean var5 = new c$c(p0, p3).a();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return;
        String var10 = e.a("onSearch must call detach() or sendResult() before returning for query=", p0);
        d.u(var10);
        return;
    }

    public boolean z(String p0, c$f p1, IBinder p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 21]
        }
        Object var4 = p1.e.remove(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        this.o0 = p1;
        this.u(p0);
        this.o0 = 0;
        return 1;
        Object var12 = p1.e.get(p0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset -18]
        }
        Iterator var16 = var12.iterator();
        boolean var17 = var16.hasNext();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 17]
        }
        Object var21 = var16.next();
        if (var4 != var21.a) {
            // jump to target [offset -14]
        }
        var16.remove();
        int var26 = var12.size();
        if (var26 != null && var26 != 0) {
            // jump to target [offset -49]
        }
        Object var30 = p1.e.remove(p0);
        this.o0 = p1;
        this.u(p0);
        this.o0 = 0;
        throw p1.e;
    }
}
