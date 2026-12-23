// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.v$f$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.net.Uri;
import ax.nf.x;
import ax.nf.y;
import java.util.UUID;

public final class v$f$a {

    private UUID a;
    private Uri b;
    private y c;
    private boolean d;
    private boolean e;
    private boolean f;
    private x g;
    private byte[] h;

    @Deprecated
    private v$f$a() {
        new Object();
        y var2 = y.k();
        new Object().c = var2;
        new Object().e = 1;
        x var5 = x.z();
        new Object().g = var5;
        return;
    }

    public v$f$a(v$a p0) {
        new v$f$a();
        return;
    }

    private v$f$a(v$f p0) {
        new Object();
        new Object().a = p0.a;
        new Object().b = p0.c;
        new Object().c = p0.e;
        new Object().d = p0.f;
        new Object().e = p0.g;
        new Object().f = p0.h;
        new Object().g = p0.j;
        byte[] var9 = v$f.a(p0);
        new Object().h = var9;
        return;
    }

    public v$f$a(v$f p0, v$a p1) {
        new v$f$a(p0);
        return;
    }

    public static boolean a(v$f$a p0) {
        return p0.d;
    }

    public static boolean b(v$f$a p0) {
        return p0.e;
    }

    public static x c(v$f$a p0) {
        return p0.g;
    }

    public static byte[] d(v$f$a p0) {
        return p0.h;
    }

    public static Uri e(v$f$a p0) {
        return p0.b;
    }

    public static UUID f(v$f$a p0) {
        return p0.a;
    }

    public static boolean g(v$f$a p0) {
        return p0.f;
    }

    public static y h(v$f$a p0) {
        return p0.c;
    }

    public v$f i() {
        new v$f(this, 0);
        return new v$f(this, 0);
    }
}
