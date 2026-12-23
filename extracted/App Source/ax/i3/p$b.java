// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.p$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.content.Context;
import ax.m2.f;

public final class p$b {

    private final Context a;
    private final w b;
    private r0$a c;
    private boolean d;
    private f e;
    private boolean f;
    private boolean g;

    public p$b(Context p0, w p1) {
        new Object();
        Context var2 = p0.getApplicationContext();
        new Object().a = var2;
        new Object().b = p1;
        new Object().e = f.a;
        return;
    }

    public static Context a(p$b p0) {
        return p0.a;
    }

    public static r0$a b(p$b p0) {
        return p0.c;
    }

    public static boolean c(p$b p0) {
        return p0.d;
    }

    public static f d(p$b p0) {
        return p0.e;
    }

    public static w e(p$b p0) {
        return p0.b;
    }

    public p f() {
        a.g(this.f);
        if (this.c != null && this.c != 0) {
            // jump to target [offset 11]
        }
        new p$g(this.g);
        this.c = new p$g(this.g);
        new p(this, 0);
        this.f = 1;
        return new p(this, 0);
    }

    public p$b g(f p0) {
        this.e = p0;
        return this;
    }

    public p$b h(boolean p0) {
        this.d = p0;
        return this;
    }
}
