// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.view.MenuItem;

public final class p implements MenuItem$OnMenuItemClickListener {

    public final x X;
    public final r q;

    public p(r p0, x p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    public final boolean onMenuItemClick(MenuItem p0) {
        boolean var1 = r.B(this.q, this.X, p0);
        return var1;
    }
}
