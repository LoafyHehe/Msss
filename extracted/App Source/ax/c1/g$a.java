// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c1.g$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c1;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

public final class g$a implements g$c {

    public final InputContentInfo a;

    public g$a(Uri p0, ClipDescription p1, Uri p2) {
        new Object();
        new InputContentInfo(p0, p1, p2);
        new Object().a = new InputContentInfo(p0, p1, p2);
        return;
    }

    public g$a(Object p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final Uri a() {
        Uri var1 = this.a.getContentUri();
        return var1;
    }

    public final void b() {
        this.a.requestPermission();
        return;
    }

    public final ClipDescription c() {
        ClipDescription var1 = this.a.getDescription();
        return var1;
    }

    public final Uri d() {
        Uri var1 = this.a.getLinkUri();
        return var1;
    }

    public final Object e() {
        return this.a;
    }
}
