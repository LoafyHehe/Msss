// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

public class d extends DialogFragment {

    public DialogInterface$OnCancelListener X;
    public AlertDialog Y;
    public Dialog q;

    public d() {
        new DialogFragment();
        return;
    }

    public final void onCancel(DialogInterface p0) {
        if (this.X == null || this.X == 0) {
            // jump to target [offset 5]
        }
        this.X.onCancel(p0);
        return;
    }

    public final Dialog onCreateDialog(Bundle p0) {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 28]
        }
        this.setShowsDialog(0);
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 20]
        }
        Activity var8 = this.getActivity();
        k.g(var8);
        new AlertDialog$Builder(var8);
        AlertDialog var11 = new AlertDialog$Builder(var8).create();
        this.Y = var11;
        return var11;
    }
}
