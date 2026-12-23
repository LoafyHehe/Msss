// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

import ax.e5.d;
import ax.i5.f;

public final class v extends d {

    public final String b() {
        return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
    }

    public final void d(f p0, Object p1) {
        p0.j0(1);
        byte[] var2 = b.b(0);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 6]
        }
        p0.j0(2);
        return;
        p0.P(2, var2);
        return;
    }
}
