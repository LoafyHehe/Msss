// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: android.support.v4.app.INotificationSideChannel$Stub (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package android.support.v4.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

public abstract class INotificationSideChannel$Stub extends Binder implements INotificationSideChannel {

    private static final String DESCRIPTOR = "android.support.v4.app.INotificationSideChannel";
    static final int TRANSACTION_cancel = 2;
    static final int TRANSACTION_cancelAll = 3;
    static final int TRANSACTION_notify = 1;

    public INotificationSideChannel$Stub() {
        super();
        this.attachInterface(this, "android.support.v4.app.INotificationSideChannel");
        return;
    }

    public static INotificationSideChannel asInterface(IBinder p0) {
        if (p0 == null) {
            return null;
        }
        IInterface var1 = p0.queryLocalInterface("android.support.v4.app.INotificationSideChannel");
        if (var1 != null) {
            if ((var1 instanceof INotificationSideChannel)) {
                return var1;
            }
        }
        INotificationSideChannel$Stub$Proxy var2 = new INotificationSideChannel$Stub$Proxy(p0);
        return var2;
    }

    public static INotificationSideChannel getDefaultImpl() {
        return INotificationSideChannel$Stub$Proxy.sDefaultImpl;
    }

    public static boolean setDefaultImpl(INotificationSideChannel p0) {
        if (INotificationSideChannel$Stub$Proxy.sDefaultImpl == null) {
            if (p0 != null) {
                INotificationSideChannel$Stub$Proxy.sDefaultImpl = p0;
                return true;
            }
            return false;
        }
        IllegalStateException var1 = new IllegalStateException("setDefaultImpl() called twice");
        throw var1;
    }

    public IBinder asBinder() {
        return this;
    }

    public boolean onTransact(int p0, Parcel p1, Parcel p2, int p3) {
        if (p0 != 1) {
            if (p0 != 2) {
                if (p0 != 3) {
                    if (p0 != 1598968902) {
                        boolean var1 = super.onTransact(p0, p1, p2, p3);
                        return var1;
                    }
                    p2.writeString("android.support.v4.app.INotificationSideChannel");
                    return true;
                }
                p1.enforceInterface("android.support.v4.app.INotificationSideChannel");
                String var2 = p1.readString();
                this.cancelAll(var2);
                return true;
            }
            p1.enforceInterface("android.support.v4.app.INotificationSideChannel");
            String var3 = p1.readString();
            int var4 = p1.readInt();
            String var5 = p1.readString();
            this.cancel(var3, var4, var5);
            return true;
        }
        p1.enforceInterface("android.support.v4.app.INotificationSideChannel");
        String var6 = p1.readString();
        int var7 = p1.readInt();
        String var8 = p1.readString();
        int var9 = p1.readInt();
        if (var9 != 0) {
            Object var10 = Notification.CREATOR.createFromParcel(p1);
        }
        this.notify(var6, var7, var8, null);
        return true;
    }
}
