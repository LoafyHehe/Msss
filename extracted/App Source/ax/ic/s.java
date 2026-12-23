// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.app.Activity;
import android.content.Intent;

public final class s extends u {

    public final Activity X;
    public final short Y;
    public final Intent q;

    public s(Activity p0, Intent p1, int p2) {
        new Object();
        new Object().q = p1;
        new Object().X = p0;
        new Object().Y = p2;
        return;
    }

    public final void a() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 9]
        }
        this.X.startActivityForResult(this.q, this.Y);
        return;
    }
}
