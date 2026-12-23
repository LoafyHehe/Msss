// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j8.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j8;

import android.content.res.AssetManager;
import java.io.InputStream;

public class k extends a {

    public k(AssetManager p0, String p1) {
        new a(p0, p1);
        return;
    }

    public Class a() {
        return InputStream.class;
    }

    public void c(Object p0) {
        this.g(p0);
        return;
    }

    public Object f(AssetManager p0, String p1) {
        InputStream var1 = this.h(p0, p1);
        return var1;
    }

    public void g(InputStream p0) {
        p0.close();
        return;
    }

    public InputStream h(AssetManager p0, String p1) {
        InputStream var1 = p0.open(p1);
        return var1;
    }
}
