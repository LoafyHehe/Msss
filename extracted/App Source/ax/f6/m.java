// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

import ax.e5.i;
import ax.e5.m;

public final class m extends m {

    public final byte d;

    public m(i p0, byte p1) {
        this.d = p1;
        new m(p0);
        return;
    }

    public final String b() {
        return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
    }
}
