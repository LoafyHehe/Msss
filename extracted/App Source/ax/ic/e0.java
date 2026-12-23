// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.e0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Bundle;
import ax.fc.c;

public abstract class e0 extends p0 {

    public final int d;
    public final Bundle e;
    public final b f;

    public e0(b p0, int p1, Bundle p2) {
        this.f = p0;
        new p0(p0);
        new p0(p0).d = p1;
        new p0(p0).e = p2;
        return;
    }

    public final void a(Object p0) {
        if (this.d != null && this.d != 0) {
            // jump to target [offset 22]
        }
        boolean var4 = this.e();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 15]
        }
        this.f.D(1, 0);
        new c(8, 0);
        this.d(new c(8, 0));
        return;
        8.D(new c(8, 0), 0);
        if (this.e == null || this.e == 0) {
            // jump to target [offset 11]
        }
        Parcelable var16 = this.e.getParcelable("pendingIntent");
        new c(var4, var16);
        this.d(new c(var4, var16));
        return;
    }

    public abstract void d(c p0);

    public abstract boolean e();
}
