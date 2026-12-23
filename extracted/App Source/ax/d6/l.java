// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d6.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d6;

import android.content.Context;
import android.net.ConnectivityManager;
import ax.i6.b;

public final class l extends i {

    public final ConnectivityManager f;
    public final k g;

    public l(Context p0, b p1) {
        new i(p0, p1);
        Object var2 = new i(p0, p1).b.getSystemService("connectivity");
        Class var3 = var2.getClass();
        new i(p0, p1).f = var2;
        new k(new i(p0, p1));
        new i(p0, p1).g = new k(new i(p0, p1));
        return;
    }

    public final Object a() {
        b var1 = m.a(this.f);
        return var1;
    }

    public final void d() {
        g var1 = g.e();
        var1.a(m.a, "Registering network callback");
        k.a(this.f, this.g);
        return;
        g var5 = g.e();
        var5.d(m.a, "Received exception while registering network callback", this.f);
        g var7 = g.e();
        var7.d(m.a, "Received exception while registering network callback", this.f);
        return;
    }

    public final void e() {
        g var1 = g.e();
        var1.a(m.a, "Unregistering network callback");
        i.c(this.f, this.g);
        return;
        g var5 = g.e();
        var5.d(m.a, "Received exception while unregistering network callback", this.f);
        g var7 = g.e();
        var7.d(m.a, "Received exception while unregistering network callback", this.f);
        return;
    }
}
