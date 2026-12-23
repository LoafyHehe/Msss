// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j8.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j8;

import android.content.res.AssetManager;
import android.os.ParcelFileDescriptor;

public class f extends a {

    public f(AssetManager p0, String p1) {
        new a(p0, p1);
        return;
    }

    public Class a() {
        return ParcelFileDescriptor.class;
    }

    public void c(Object p0) {
        this.g(p0);
        return;
    }

    public Object f(AssetManager p0, String p1) {
        ParcelFileDescriptor var1 = this.h(p0, p1);
        return var1;
    }

    public void g(ParcelFileDescriptor p0) {
        p0.close();
        return;
    }

    public ParcelFileDescriptor h(AssetManager p0, String p1) {
        AssetFileDescriptor var1 = p0.openFd(p1);
        ParcelFileDescriptor var2 = var1.getParcelFileDescriptor();
        return var2;
    }
}
