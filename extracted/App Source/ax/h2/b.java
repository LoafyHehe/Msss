// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h2.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h2;

import android.app.PendingIntent;

public final class b {

    public static Notification$MediaStyle a(Notification$MediaStyle p0, CharSequence p1, int p2, PendingIntent p3, Boolean p4) {
        boolean var1 = p4.booleanValue();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        Notification$MediaStyle var5 = p0.setRemotePlaybackInfo(p1, p2, p3);
        return p0;
    }
}
