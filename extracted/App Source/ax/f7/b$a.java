// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f7.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f7;

import android.content.DialogInterface;

class b$a implements DialogInterface$OnCancelListener {

    final b$d q;

    public b$a(b$d p0) {
        this.q = p0;
        new Object();
        return;
    }

    public void onCancel(DialogInterface p0) {
        this.q.onCancel();
        return;
    }
}
