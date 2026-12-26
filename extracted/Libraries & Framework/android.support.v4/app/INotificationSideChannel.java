// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: android.support.v4.app.INotificationSideChannel (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package android.support.v4.app;

import android.app.Notification;
import android.os.IInterface;

public interface INotificationSideChannel extends IInterface {

    public abstract void cancel(String p0, int p1, String p2);

    public abstract void cancelAll(String p0);

    public abstract void notify(String p0, int p1, String p2, Notification p3);
}
