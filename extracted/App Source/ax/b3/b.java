// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b3.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b3;

import android.net.Uri;
import java.io.InputStream;
import java.util.List;

public final class b implements n$a {

    private final n$a a;
    private final List b;

    public b(n$a p0, List p1) {
        super();
        this.a = p0;
        this.b = p1;
        return;
    }

    public Object a(Uri p0, InputStream p1) {
        a var1 = this.b(p0, p1);
        return var1;
    }

    public a b(Uri p0, InputStream p1) {
        Object var1 = this.a.a(p0, p1);
        if (this.b != null) {
            boolean var2 = this.b.isEmpty();
            if (var2) {
            } else {
                Object var3 = var1.a(this.b);
            }
        }
        return var3;
    }
}
