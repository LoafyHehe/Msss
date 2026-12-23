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
        super(p0, false);
        return;
    }

    public final boolean commitContent(InputContentInfo p0, int p1, Bundle p2) {
        if (p0 == null) {
        } else {
            if (Build$VERSION.SDK_INT < 25) {
            } else {
                g$a var1 = new g$a(p0);
                g var2 = new g(var1);
            }
        }
        boolean var3 = this.a.b(var2, p1, p2);
        if (var3) {
            return true;
        }
        boolean var4 = super.commitContent(p0, p1, p2);
        return var4;
    }
}
