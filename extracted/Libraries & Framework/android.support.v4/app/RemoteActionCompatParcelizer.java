// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: android.support.v4.app.RemoteActionCompatParcelizer (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package android.support.v4.app;

import androidx.core.app.RemoteActionCompat;
import androidx.core.app.RemoteActionCompatParcelizer;
import androidx.versionedparcelable.VersionedParcel;

public final class RemoteActionCompatParcelizer extends RemoteActionCompatParcelizer {

    public RemoteActionCompatParcelizer() {
        super();
        return;
    }

    public static RemoteActionCompat read(VersionedParcel p0) {
        RemoteActionCompat var1 = RemoteActionCompatParcelizer.read(p0);
        return var1;
    }

    public static void write(RemoteActionCompat p0, VersionedParcel p1) {
        RemoteActionCompatParcelizer.write(p0, p1);
        return;
    }
}
