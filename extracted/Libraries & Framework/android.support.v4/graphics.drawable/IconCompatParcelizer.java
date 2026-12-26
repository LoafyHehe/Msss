// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: android.support.v4.graphics.drawable.IconCompatParcelizer (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package android.support.v4.graphics.drawable;

import androidx.core.graphics.drawable.IconCompat;
import androidx.core.graphics.drawable.IconCompatParcelizer;
import androidx.versionedparcelable.VersionedParcel;

public final class IconCompatParcelizer extends IconCompatParcelizer {

    public IconCompatParcelizer() {
        super();
        return;
    }

    public static IconCompat read(VersionedParcel p0) {
        IconCompat var1 = IconCompatParcelizer.read(p0);
        return var1;
    }

    public static void write(IconCompat p0, VersionedParcel p1) {
        IconCompatParcelizer.write(p0, p1);
        return;
    }
}
