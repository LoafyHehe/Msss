// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j8.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j8;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;

public class g extends j {

    public g(ContentResolver p0, Uri p1) {
        new j(p0, p1);
        return;
    }

    public Class a() {
        return ParcelFileDescriptor.class;
    }

    public void c(Object p0) {
        this.g(p0);
        return;
    }

    public Object f(Uri p0, ContentResolver p1) {
        ParcelFileDescriptor var1 = this.h(p0, p1);
        return var1;
    }

    public void g(ParcelFileDescriptor p0) {
        p0.close();
        return;
    }

    public ParcelFileDescriptor h(Uri p0, ContentResolver p1) {
        AssetFileDescriptor var1 = p1.openAssetFileDescriptor(p0, "r");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        ParcelFileDescriptor var5 = var1.getParcelFileDescriptor();
        return var5;
        l.h(var5, "FileDescriptor is null for: ");
        return 0;
    }
}
