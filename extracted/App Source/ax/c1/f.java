// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c1.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c1;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;

public final class f extends InputConnectionWrapper {

    public final d a;

    public f(InputConnection p0, d p1) {
        this.a = p1;
        new InputConnectionWrapper(p0, 0);
        return;
    }

    public final boolean performPrivateCommand(String p0, Bundle p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 4]
        }
        boolean var4 = TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        boolean var8 = TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 110]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 8]
        }
        Parcelable var15 = p1.getParcelable("androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER");
        if (1 == null || 1 == 0) {
            // jump to target [offset 7]
        }
        Parcelable var19 = p1.getParcelable("androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI");
        if (1 == null || 1 == 0) {
            // jump to target [offset 5]
        }
        Parcelable var23 = p1.getParcelable("androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION");
        if (1 == null || 1 == 0) {
            // jump to target [offset 5]
        }
        Parcelable var27 = p1.getParcelable("androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI");
        if (1 == null || 1 == 0) {
            // jump to target [offset 5]
        }
        int var31 = p1.getInt("androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS");
        if (1 == null || 1 == 0) {
            // jump to target [offset 5]
        }
        Parcelable var35 = p1.getParcelable("androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS");
        if (var19 == null || var19 == 0) {
            // jump to target [offset 13]
        }
        if (var23 == null || var23 == 0) {
            // jump to target [offset 11]
        }
        new g(var19, var23, var27);
        boolean var43 = this.a.b(new g(var19, var23, var27), var31, var35);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 12]
        }
        var15.send(var43, 0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 5]
        }
        var15.send(var43, 0);
        throw p0;
        if (var43 == null || var43 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var57 = super.performPrivateCommand(p0, p1);
        return var57;
    }
}
