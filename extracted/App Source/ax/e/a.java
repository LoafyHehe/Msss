// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e;

import android.app.Notification;
import android.os.IInterface;

public interface a extends IInterface {

    public static final String c;

    static {
        String var1 = "android$support$v4$app$INotificationSideChannel".replace(36, 46);
        a.c = var1;
        return;
    }

    public abstract void u1(String p0, int p1, String p2, Notification p3);
}
