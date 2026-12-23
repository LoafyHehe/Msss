// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c1.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c1;

import android.content.ClipDescription;
import android.net.Uri;

public final class g {

    public final g$c a;

    public g(Uri p0, ClipDescription p1, Uri p2) {
        super();
        if (Build$VERSION.SDK_INT >= 25) {
            g$a var1 = new g$a(p0, p1, p2);
            this.a = var1;
            return;
        }
        g$b var2 = new g$b(p0, p1, p2);
        this.a = var2;
        return;
    }

    public g(g$a p0) {
        super();
        this.a = p0;
        return;
    }
}
