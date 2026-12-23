// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

import ax.e5.d;
import ax.i5.f;

public final class l extends d {

    public final String b() {
        return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
    }

    public final void d(f p0, Object p1) {
        if (p1.a != null && p1.a != 0) {
            // jump to target [offset 6]
        }
        p0.j0(1);
        p0.u(1, p1.a);
        p0.L(2, p1.b, 1);
        p0.L(3, p1.b, 1);
        return;
    }
}
