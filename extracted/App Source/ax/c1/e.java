// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c1.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c1;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

public final class e extends InputConnectionWrapper {

    public final d a;

    public e(InputConnection p0, d p1) {
        this.a = p1;
        new InputConnectionWrapper(p0, 0);
        return;
    }

    public final boolean commitContent(InputContentInfo p0, int p1, Bundle p2) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        if (Build$VERSION.SDK_INT >= 25) {
            // jump to target [offset 3]
        }
        new g$a(p0);
        new g(new g$a(p0));
        boolean var9 = this.a.b(new g(new g$a(p0)), p1, p2);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        boolean var14 = super.commitContent(1, p1, p2);
        return var14;
    }
}
