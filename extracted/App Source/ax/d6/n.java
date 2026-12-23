// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d6.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d6;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import ax.i6.b;

public final class n extends f {

    public final ConnectivityManager g;

    public n(Context p0, b p1) {
        new f(p0, p1);
        Object var2 = new f(p0, p1).b.getSystemService("connectivity");
        Class var3 = var2.getClass();
        new f(p0, p1).g = var2;
        return;
    }

    public final Object a() {
        b var1 = m.a(this.g);
        return var1;
    }

    public final IntentFilter f() {
        new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        return new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
    }

    public final void g(Intent p0) {
        String var1 = p0.getAction();
        boolean var2 = j.a(var1, "android.net.conn.CONNECTIVITY_CHANGE");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 22]
        }
        g var6 = g.e();
        var6.a(m.a, "Network broadcast received");
        b var8 = m.a(this.g);
        this.c(var8);
        return;
    }
}
