// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e2.c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e2;

import android.database.ContentObserver;

public final class c$a extends ContentObserver {

    public final b a;

    public c$a(b p0) {
        this.a = p0;
        new Handler();
        new ContentObserver(new Handler());
        return;
    }

    public final boolean deliverSelfNotifications() {
        return 1;
    }

    public final void onChange(boolean p0) {
        this.a.q();
        return;
    }
}
