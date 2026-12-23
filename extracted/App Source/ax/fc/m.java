// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.m;

public class m extends m {

    public Dialog B1;
    public DialogInterface$OnCancelListener C1;
    public AlertDialog D1;

    public m() {
        new m();
        return;
    }

    public final Dialog W2(Bundle p0) {
        if (this.B1 != null && this.B1 != 0) {
            // jump to target [offset 28]
        }
        this.c3(0);
        if (this.D1 != null && this.D1 != 0) {
            // jump to target [offset 20]
        }
        Context var8 = this.a();
        k.g(var8);
        new AlertDialog$Builder(var8);
        AlertDialog var11 = new AlertDialog$Builder(var8).create();
        this.D1 = var11;
        return var11;
    }

    public final void onCancel(DialogInterface p0) {
        if (this.C1 == null || this.C1 == 0) {
            // jump to target [offset 5]
        }
        this.C1.onCancel(p0);
        return;
    }
}
