// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h4.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h4;

import androidx.media3.decoder.a;
import ax.p2.f;
import ax.p2.g;
import ax.p2.h;

public abstract class i extends h implements k {

    private final String o;

    public i(String p0) {
        new h(new n[2], new o[2]);
        new h(new n[2], new o[2]).o = p0;
        new h(new n[2], new o[2]).x(1024);
        return;
    }

    public static void y(i p0, a p1) {
        p0.u(p1);
        return;
    }

    public final o A() {
        new i$a(this);
        return new i$a(this);
    }

    public final l B(Throwable p0) {
        new l("Unexpected decode error", p0);
        return new l("Unexpected decode error", p0);
    }

    public abstract j C(byte[] p0, int p1, boolean p2);

    public final l D(n p0, o p1, boolean p2) {
        Object var1 = a.e(p0.Z);
        byte[] var2 = var1.array();
        int var3 = var1.limit();
        j var4 = this.C(var2, var3, p2);
        p1.u(p0.o0, r4, var4, p0.s0, r7);
        p1.Z = 0;
        return 0;
        return var3;
    }

    public void e(long p0) {
        return;
    }

    public final String getName() {
        return this.o;
    }

    public g j() {
        n var1 = this.z();
        return var1;
    }

    public a k() {
        o var1 = this.A();
        return var1;
    }

    public f l(Throwable p0) {
        l var1 = this.B(p0);
        return var1;
    }

    public f m(g p0, a p1, boolean p2) {
        l var1 = this.D(p0, p1, p2);
        return var1;
    }

    public final n z() {
        new n();
        return new n();
    }
}
