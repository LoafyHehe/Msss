// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import android.os.Looper;
import ax.ec.l;
import ax.gc.c;
import com.google.android.gms.common.api.internal.a;

public final class z extends p {

    public final c b;

    public z(c p0) {
        new d();
        new d().b = p0;
        return;
    }

    public final Looper b() {
        return this.b.f;
    }

    public final a c(l p0) {
        Class var1 = this.b.getClass();
        if (p0.i != null && p0.i != 0) {
            // jump to target [offset 18]
        }
        Object var5 = BasePendingResult.j.get();
        boolean var6 = var5.booleanValue();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        p0.i = 0;
        Class var11 = this.b.j.getClass();
        new l0(p0);
        int var13 = this.b.j.r0.get();
        new e0(new l0(p0), var13, this.b);
        Message var15 = this.b.j.v0.obtainMessage(4, new e0(new l0(p0), var13, this.b));
        boolean var16 = this.b.j.v0.sendMessage(var15);
        return p0;
    }
}
