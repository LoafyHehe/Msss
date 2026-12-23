// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.s0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Bundle;
import android.os.IBinder;
import ax.fc.c;

public final class s0 extends e0 {

    public final IBinder g;
    public final b h;

    public s0(b p0, int p1, IBinder p2, Bundle p3) {
        this.h = p0;
        new e0(p0, p1, p3);
        new e0(p0, p1, p3).g = p2;
        return;
    }

    public final void d(c p0) {
        if (this.h.p == null || this.h.p == 0) {
            // jump to target [offset 5]
        }
        this.h.p.r(p0);
        long var5 = System.currentTimeMillis();
        return;
    }

    public final boolean e() {
        k.g(this.g);
        String var2 = this.g.getInterfaceDescriptor();
        String var3 = this.h.x();
        boolean var4 = var3.equals(var2);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 32]
        }
        String var8 = this.h.x();
        new StringBuilder("service descriptor mismatch: ");
        StringBuilder var10 = new StringBuilder("service descriptor mismatch: ").append(var8);
        StringBuilder var11 = new StringBuilder("service descriptor mismatch: ").append(" vs. ");
        StringBuilder var12 = new StringBuilder("service descriptor mismatch: ").append(var2);
        String var13 = new StringBuilder("service descriptor mismatch: ").toString();
        int var14 = Log.w("GmsClient", var13);
        return 0;
        IInterface var16 = new StringBuilder("service descriptor mismatch: ").r(var13);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 29]
        }
        boolean var20 = b.C(new StringBuilder("service descriptor mismatch: "), 2, 4, var16);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 9]
        }
        boolean var24 = b.C(new StringBuilder("service descriptor mismatch: "), 3, 4, var16);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 14]
        }
        new StringBuilder("service descriptor mismatch: ").t = 0;
        if (new StringBuilder("service descriptor mismatch: ").o == null || new StringBuilder("service descriptor mismatch: ").o == 0) {
            // jump to target [offset 5]
        }
        new StringBuilder("service descriptor mismatch: ").o.n();
        return 1;
        return 0;
        int var35 = Log.w(1, "service probably died");
        return 0;
    }
}
