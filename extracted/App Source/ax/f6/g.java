// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

import ax.e5.d;
import ax.i5.f;

public final class g extends d {

    public final String b() {
        return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
    }

    public final void d(f p0, Object p1) {
        p0.u(1, p1.a);
        long var2 = p1.b.longValue();
        p0.L(2, var2, p1.a);
        return;
    }
}
