// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.h0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import android.content.Context;
import android.os.Handler;
import ax.dd.b;
import ax.dd.f;
import ax.ed.d;
import ax.fc.c;
import ax.ic.c;
import ax.uc.i;
import java.util.Set;

public final class h0 extends d implements d$a, d$b {

    public static final b l;
    public final Context e;
    public final Handler f;
    public final b g;
    public final Set h;
    public final c i;
    public f j;
    public y k;

    static {
        h0.l = e.a;
        return;
    }

    public h0(Context p0, i p1, c p2) {
        new b("com.google.android.gms.signin.internal.ISignInCallbacks");
        new b("com.google.android.gms.signin.internal.ISignInCallbacks").e = p0;
        new b("com.google.android.gms.signin.internal.ISignInCallbacks").f = p1;
        new b("com.google.android.gms.signin.internal.ISignInCallbacks").i = p2;
        new b("com.google.android.gms.signin.internal.ISignInCallbacks").h = p2.b;
        new b("com.google.android.gms.signin.internal.ISignInCallbacks").g = h0.l;
        return;
    }

    public final void n() {
        this.j.n(this);
        return;
    }

    public final void r(c p0) {
        this.k.b(p0);
        return;
    }

    public final void w(int p0) {
        Object var1 = this.k.f.s0.get(this.k.b);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 20]
        }
        if (var1.m == null || var1.m == 0) {
            // jump to target [offset 13]
        }
        new c(17);
        var1.o(new c(17));
        return;
        var1.w(new c(17));
        return;
    }
}
