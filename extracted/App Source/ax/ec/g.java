// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ec.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ec;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import ax.hc.v;
import ax.ic.c;
import ax.ic.f;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

public final class g extends f {

    public final GoogleSignInOptions B;

    public g(Context p0, Looper p1, c p2, GoogleSignInOptions p3, v p4, v p5) {
        new f(p0, p1, 91, p2, p4, p5);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 67]
        }
        new Object();
        new HashSet();
        new Object().a = new HashSet();
        new HashMap();
        new Object().h = new HashMap();
        new HashSet(p3.X);
        new Object().a = new HashSet(p3.X);
        new Object().b = p3.n0;
        new Object().c = p3.o0;
        new Object().d = p3.Z;
        new Object().e = p3.p0;
        new Object().f = p3.Y;
        new Object().g = p3.q0;
        HashMap var18 = GoogleSignInOptions.l(p3.r0);
        new Object().h = var18;
        new Object().i = p3.s0;
        new Object();
        new HashSet();
        new Object().a = new HashSet();
        new HashMap();
        new Object().h = new HashMap();
        b.a.nextBytes(new byte[16]);
        String var27 = Base64.encodeToString(new byte[16], 11);
        new Object().i = var27;
        boolean var29 = p2.c.isEmpty();
        if (var29 != null && var29 != 0) {
            // jump to target [offset 34]
        }
        Iterator var33 = p2.c.iterator();
        boolean var34 = var33.hasNext();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 24]
        }
        Object var38 = var33.next();
        boolean var39 = new Object().a.add(var38);
        List var40 = Arrays.asList(new Scope[0]);
        boolean var41 = new Object().a.addAll(var40);
        boolean var42 = new Object().a.contains(GoogleSignInOptions.w0);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 13]
        }
        boolean var46 = new Object().a.contains(GoogleSignInOptions.v0);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 5]
        }
        boolean var50 = new Object().a.remove(GoogleSignInOptions.v0);
        if (new Object().d == null || new Object().d == 0) {
            // jump to target [offset 17]
        }
        if (new Object().f == null || new Object().f == 0) {
            // jump to target [offset 8]
        }
        boolean var57 = new Object().a.isEmpty();
        if (var57 != null && var57 != 0) {
            // jump to target [offset 7]
        }
        boolean var61 = new Object().a.add(GoogleSignInOptions.u0);
        new ArrayList(new Object().a);
        new GoogleSignInOptions(3, new ArrayList(new Object().a), new Object().f, new Object().d, new Object().b, new Object().c, new Object().e, new Object().g, new Object().h, new Object().i);
        this.B = new GoogleSignInOptions(3, new ArrayList(new Object().a), new Object().f, new Object().d, new Object().b, new Object().c, new Object().e, new Object().g, new Object().h, new Object().i);
        return;
    }

    public final int i() {
        return 12451000;
    }

    public final IInterface r(IBinder p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        IInterface var5 = 0.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        if ((var5 instanceof r) == null || (var5 instanceof r) == 0) {
            // jump to target [offset 5]
        }
        return var5;
        new a(0, "com.google.android.gms.auth.api.signin.internal.ISignInService");
        return new a(0, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final String x() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    public final String y() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
