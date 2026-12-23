// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f0.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f0;

import ax.g0.o;
import java.util.ArrayList;

public class i extends e {

    public e[] r0;
    public int s0;

    public i() {
        new e();
        new e().r0 = new e[4];
        new e().s0 = 0;
        return;
    }

    public final void R(int p0, o p1, ArrayList p2) {
        if (0 >= this.s0) {
            // jump to target [offset 21]
        }
        boolean var4 = p1.a.contains(this.r0[idx]);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        boolean var8 = p1.a.add(this.r0[idx]);
        if (0 >= this.s0) {
            // jump to target [offset 12]
        }
        o var12 = i.a(this.r0[idx], p0, p2, p1);
        return;
    }

    public void S() {
        return;
    }
}
