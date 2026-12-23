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
        super(p0, false);
        return;
    }

    public final boolean performPrivateCommand(String p0, Bundle p1) {
        if (p1 == null) {
        } else {
            boolean var1 = TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", p0);
            if (var1) {
            } else {
                boolean var2 = TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", p0);
                if (!var2) { break; }
            }
            if (1 != 0) {
            } else {
                Parcelable var4 = p1.getParcelable("androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER");
                if (1 != 0) {
                } else {
                    Parcelable var6 = p1.getParcelable("androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI");
                    if (1 != 0) {
                    } else {
                    }
                    Parcelable var7 = p1.getParcelable("androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION");
                    if (1 != 0) {
                    } else {
                    }
                    Parcelable var8 = p1.getParcelable("androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI");
                    if (1 != 0) {
                    } else {
                    }
                    int var9 = p1.getInt("androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS");
                    if (1 != 0) {
                    } else {
                    }
                    Parcelable var10 = p1.getParcelable("androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS");
                    if (var6 != null) {
                        if (var7 != null) {
                            g var11 = new g(var6, var7, var8);
                            boolean var12 = this.a.b(var11, var9, var10);
                        }
                    }
                    if (var4 == null) { break; }
                    var4.send(var12, null);
                }
            }
            if (0 != 0) {
                0.send(0, null);
            }
            throw var3;
        }
        if (0 != 0) {
            return true;
        }
        boolean var13 = super.performPrivateCommand(p0, p1);
        return var13;
    }
}
