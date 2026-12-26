// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: android.support.v4.os.IResultReceiver$Stub (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package android.support.v4.os;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

public abstract class IResultReceiver$Stub extends Binder implements IResultReceiver {

    private static final String DESCRIPTOR = "android.support.v4.os.IResultReceiver";
    static final int TRANSACTION_send = 1;

    public IResultReceiver$Stub() {
        super();
        this.attachInterface(this, "android.support.v4.os.IResultReceiver");
        return;
    }

    public static IResultReceiver asInterface(IBinder p0) {
        if (p0 == null) {
            return null;
        }
        IInterface var1 = p0.queryLocalInterface("android.support.v4.os.IResultReceiver");
        if (var1 != null) {
            if ((var1 instanceof IResultReceiver)) {
                return var1;
            }
        }
        IResultReceiver$Stub$Proxy var2 = new IResultReceiver$Stub$Proxy(p0);
        return var2;
    }

    public static IResultReceiver getDefaultImpl() {
        return IResultReceiver$Stub$Proxy.sDefaultImpl;
    }

    public static boolean setDefaultImpl(IResultReceiver p0) {
        if (IResultReceiver$Stub$Proxy.sDefaultImpl == null) {
            if (p0 != null) {
                IResultReceiver$Stub$Proxy.sDefaultImpl = p0;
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
            if (p0 != 1598968902) {
                boolean var1 = super.onTransact(p0, p1, p2, p3);
                return var1;
            }
            p2.writeString("android.support.v4.os.IResultReceiver");
            return true;
        }
        p1.enforceInterface("android.support.v4.os.IResultReceiver");
        int var2 = p1.readInt();
        int var3 = p1.readInt();
        if (var3 != 0) {
            Object var4 = Bundle.CREATOR.createFromParcel(p1);
        }
        this.send(var2, null);
        return true;
    }
}
