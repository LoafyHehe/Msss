// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.b1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Looper;
import ax.fc.c;
import ax.mc.a;
import ax.vc.f;
import java.util.HashMap;
import java.util.concurrent.Executor;

public final class b1 extends g {

    public final HashMap d;
    public final Context e;
    public f f;
    public final a g;
    public final short h;
    public final int i;

    public b1(Context p0, Looper p1) {
        new Object();
        new HashMap();
        new Object().d = new HashMap();
        new a1(new Object());
        Context var5 = p0.getApplicationContext();
        new Object().e = var5;
        new Handler(p1, new a1(new Object()));
        Looper var8 = Looper.getMainLooper();
        new Object().f = new Handler(p1, new a1(new Object()));
        a var10 = a.a();
        new Object().g = var10;
        new Object().h = 5000;
        new Object().i = 300000;
        return;
    }

    public final c c(y0 p0, ServiceConnection p1, String p2, Executor p3) {
        Object var1 = this.d.get(p0);
        if (p3 != null && p3 != 0) {
            // jump to target [offset 3]
        }
        if (var1 != null && var1 != 0) {
            // jump to target [offset 24]
        }
        new z0(this, p0);
        Object var9 = new z0(this, p0).q.put(p1, p1);
        c var10 = z0.a(new z0(this, p0), p2, 0);
        Object var11 = this.d.put(p0, new z0(this, p0));
        this.f.removeMessages(0, p0);
        boolean var13 = new z0(this, p0).q.containsKey(this.d);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 46]
        }
        Object var17 = new z0(this, p0).q.put(this.d, this.d);
        if (new z0(this, p0).X == 1) {
            // jump to target [offset 11]
        }
        if (new z0(this, p0).X == 2) {
            // jump to target [offset 3]
        }
        c var24 = z0.a(new z0(this, p0), p2, 0);
        2.onServiceConnected(new z0(this, p0).o0, new z0(this, p0).Z);
        if (new z0(this, p0).Y == null || new z0(this, p0).Y == 0) {
            // jump to target [offset 6]
        }
        return c.n0;
        if (var24 != null && var24 != 0) {
            // jump to target [offset 8]
        }
        new c(-1);
        return new c(-1);
        String var35 = -1.toString();
        new StringBuilder(1);
        StringBuilder var37 = new StringBuilder(1).append(var35);
        String var38 = new StringBuilder(1).toString();
        new IllegalStateException(var38);
        throw new IllegalStateException(var38);
        throw var38;
    }

    public final void d(y0 p0, ServiceConnection p1) {
        k.h(p1, "ServiceConnection must not be null");
        Object var2 = this.d.get(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 65]
        }
        boolean var6 = var2.q.containsKey(p1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 35]
        }
        Object var10 = var2.q.remove(p1);
        boolean var11 = var2.q.isEmpty();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 20]
        }
        Message var15 = this.f.obtainMessage(0, p0);
        boolean var16 = this.f.sendMessageDelayed(var15, this.h, var6);
        return;
        String var18 = var15.toString();
        new StringBuilder(this.h);
        StringBuilder var20 = new StringBuilder(this.h).append(var18);
        String var21 = new StringBuilder(this.h).toString();
        new IllegalStateException(var21);
        throw new IllegalStateException(var21);
        String var24 = var21.toString();
        new StringBuilder(new StringBuilder(this.h));
        StringBuilder var26 = new StringBuilder(new StringBuilder(this.h)).append(var24);
        String var27 = new StringBuilder(new StringBuilder(this.h)).toString();
        new IllegalStateException(var27);
        throw new IllegalStateException(var27);
        throw var27;
    }
}
