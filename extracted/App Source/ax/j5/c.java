// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j5.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j5;

import android.content.Context;
import ax.i5.b;
import ax.i5.c;
import ax.jp.j;

public final class c implements c {

    public final String X;
    public final c$a Y;
    public final boolean Z;
    public final boolean n0;
    public final j o0;
    public boolean p0;
    public final Context q;

    public c(Context p0, String p1, c$a p2, boolean p3, boolean p4) {
        Class var1 = p2.getClass();
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        new Object().Z = p3;
        new Object().n0 = p4;
        new c$c(new Object());
        new j(new c$c(new Object()));
        new Object().o0 = new j(new c$c(new Object()));
        return;
    }

    public final b S() {
        Object var1 = this.o0.getValue();
        b var2 = var1.a(1);
        return var2;
    }

    public final void close() {
        if (this.o0.X == k.a) {
            // jump to target [offset 13]
        }
        Object var4 = this.o0.getValue();
        var4.close();
        return;
    }

    public final void setWriteAheadLoggingEnabled(boolean p0) {
        if (this.o0.X == k.a) {
            // jump to target [offset 16]
        }
        Object var4 = this.o0.getValue();
        Class var5 = var4.getClass();
        var4.setWriteAheadLoggingEnabled(p0);
        this.p0 = p0;
        return;
    }
}
