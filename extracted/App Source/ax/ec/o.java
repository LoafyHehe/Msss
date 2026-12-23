// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ec.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ec;

import android.os.Parcel;
import ax.tc.c;

public abstract class o extends c {

    public final boolean n(int p0, Parcel p1, Parcel p2) {
        if (p0 == 1) {
            // jump to target [offset 22]
        }
        if (p0 == 2) {
            // jump to target [offset 3]
        }
        return 0;
        this.r();
        n var9 = n.a(this.e);
        var9.b();
        return 1;
        this.r();
        b var13 = b.a(this.e);
        GoogleSignInAccount var14 = var13.b();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 35]
        }
        String var18 = var13.d("defaultGoogleSignInAccount");
        boolean var19 = TextUtils.isEmpty(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        String var23 = b.f("googleSignInOptions", var18);
        String var24 = var13.d(var23);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 9]
        }
        GoogleSignInOptions var28 = GoogleSignInOptions.k(var24);
        k.g(0);
        new o0(7);
        Looper var31 = Looper.getMainLooper();
        new c$a(new o0(7), var31);
        new c(this.e, a.a, 0, new c$a(new o0(7), var31));
        if (var14 == null || var14 == 0) {
            // jump to target [offset 118]
        }
        int var37 = new c(this.e, a.a, 0, new c$a(new o0(7), var31)).c();
        if (var37 != 3) {
            // jump to target [offset 4]
        }
        if (m.a.c > 3) {
            // jump to target [offset 13]
        }
        String var44 = m.a.a("Revoking access", new Object[0]);
        int var45 = Log.d(m.a.a, var44);
        b var46 = b.a(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).a);
        String var47 = var46.d("refreshToken");
        m.a(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).a);
        if (0 == null || 0 == 0) {
            // jump to target [offset 48]
        }
        if (var47 != null && var47 != 0) {
            // jump to target [offset 30]
        }
        new Status(4, 0, 0, 0);
        if (new Status(4, 0, 0, 0).q > 0) {
            // jump to target [offset 3]
        }
        k.b(1, "Status code must not be SUCCESS");
        new k(new Status(4, 0, 0, 0));
        new k(new Status(4, 0, 0, 0)).e(new Status(4, 0, 0, 0));
        new e("Status code must not be SUCCESS");
        new Thread(new e("Status code must not be SUCCESS"));
        new Thread(new e("Status code must not be SUCCESS")).start();
        new l(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h);
        a var66 = new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h.c(new l(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h));
        new m0(10);
        new j();
        new z(new l(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h), new j(), new m0(10));
        new l(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h).a(new z(new l(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h), new j(), new m0(10)));
        int var71 = new m0(10).c();
        if (var71 != "refreshToken") {
            // jump to target [offset 4]
        }
        if (m.a.c > "refreshToken") {
            // jump to target [offset 13]
        }
        String var78 = m.a.a("Signing out", new Object[new l(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h)]);
        int var79 = Log.d(m.a.a, var78);
        m.a(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).a);
        if (0 == null || 0 == 0) {
            // jump to target [offset 18]
        }
        k.h(Status.n0, "Result must not be null");
        new BasePendingResult(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h);
        new BasePendingResult(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h).e(Status.n0);
        new l(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h);
        a var88 = new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h.c(new l(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h));
        new m0(new j());
        new j();
        new z(new l(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h), new j(), new m0(new j()));
        new l(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h).a(new z(new l(new c(this.e, a.a, 0, new c$a(new o0(7), var31)).h), new j(), new m0(new j())));
        return 1;
    }
}
