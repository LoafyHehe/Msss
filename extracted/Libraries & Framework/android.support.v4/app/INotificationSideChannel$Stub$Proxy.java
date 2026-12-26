// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: android.support.v4.app.INotificationSideChannel$Stub$Proxy (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package android.support.v4.app;

import android.app.Notification;
import android.os.IBinder;

class INotificationSideChannel$Stub$Proxy implements INotificationSideChannel {

    public static INotificationSideChannel sDefaultImpl;
    private IBinder mRemote;

    INotificationSideChannel$Stub$Proxy(IBinder p0) {
        super();
        this.mRemote = p0;
        return;
    }

    public IBinder asBinder() {
        return this.mRemote;
    }

    public void cancel(String p0, int p1, String p2) {
        Parcel var1 = Parcel.obtain();
        var1.writeInterfaceToken("android.support.v4.app.INotificationSideChannel");
        var1.writeString(p0);
        var1.writeInt(p1);
        var1.writeString(p2);
        boolean var2 = this.mRemote.transact(2, var1, null, 1);
        if (!var2) {
            INotificationSideChannel var3 = INotificationSideChannel$Stub.getDefaultImpl();
            if (var3 != null) {
                INotificationSideChannel var4 = INotificationSideChannel$Stub.getDefaultImpl();
                var4.cancel(p0, p1, p2);
                var1.recycle();
                return;
            }
        }
        var1.recycle();
        return;
        var1.recycle();
        throw var5;
    }

    public void cancelAll(String p0) {
        Parcel var1 = Parcel.obtain();
        var1.writeInterfaceToken("android.support.v4.app.INotificationSideChannel");
        var1.writeString(p0);
        boolean var2 = this.mRemote.transact(3, var1, null, 1);
        if (!var2) {
            INotificationSideChannel var3 = INotificationSideChannel$Stub.getDefaultImpl();
            if (var3 != null) {
                INotificationSideChannel var4 = INotificationSideChannel$Stub.getDefaultImpl();
                var4.cancelAll(p0);
                var1.recycle();
                return;
            }
        }
        var1.recycle();
        return;
        var1.recycle();
        throw var5;
    }

    public String getInterfaceDescriptor() {
        return "android.support.v4.app.INotificationSideChannel";
    }

    public void notify(String p0, int p1, String p2, Notification p3) {
        Parcel var1 = Parcel.obtain();
        var1.writeInterfaceToken("android.support.v4.app.INotificationSideChannel");
        var1.writeString(p0);
        var1.writeInt(p1);
        var1.writeString(p2);
        if (p3 != null) {
            var1.writeInt(1);
            p3.writeToParcel(var1, 0);
        } else {
            var1.writeInt(0);
        }
        boolean var2 = this.mRemote.transact(1, var1, null, 1);
        if (!var2) {
            INotificationSideChannel var3 = INotificationSideChannel$Stub.getDefaultImpl();
            if (var3 != null) {
                INotificationSideChannel var4 = INotificationSideChannel$Stub.getDefaultImpl();
                var4.notify(p0, p1, p2, p3);
                var1.recycle();
                return;
            }
        }
        var1.recycle();
        return;
        var1.recycle();
        throw var5;
    }
}
