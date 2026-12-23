// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.p$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.content.Context;
import ax.j2.g;
import ax.j2.i;
import ax.j2.r0;
import java.util.concurrent.Executor;

final class p$g implements r0$a {

    private final q0$b a;

    public p$g(boolean p0) {
        new Object();
        new p$f(p0);
        new Object().a = new p$f(p0);
        return;
    }

    public r0 a(Context p0, g p1, i p2, r0$b p3, Executor p4, long p5, boolean p6) {
        Class var1 = Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory");
        array[idx] = q0$b.class;
        Constructor var3 = var1.getConstructor(new Class[1]);
        array[idx] = this.a;
        Object var5 = var3.newInstance(new Object[1]);
        r0 var6 = var5.a(p0, p1, p2, p3, p4, p5, r8, p6);
        return var6;
        a.l(var5);
        return 0;
    }
}
