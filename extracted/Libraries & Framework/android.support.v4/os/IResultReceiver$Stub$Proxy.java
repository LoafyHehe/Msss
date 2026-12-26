// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: android.support.v4.os.IResultReceiver$Stub$Proxy (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package android.support.v4.os;

import android.os.Bundle;
import android.os.IBinder;

class IResultReceiver$Stub$Proxy implements IResultReceiver {

    public static IResultReceiver sDefaultImpl;
    private IBinder mRemote;

    IResultReceiver$Stub$Proxy(IBinder p0) {
        super();
        this.mRemote = p0;
        return;
    }

    public IBinder asBinder() {
        return this.mRemote;
    }

    public String getInterfaceDescriptor() {
        return "android.support.v4.os.IResultReceiver";
    }

    public void send(int p0, Bundle p1) {
        Parcel var1 = Parcel.obtain();
        var1.writeInterfaceToken("android.support.v4.os.IResultReceiver");
        var1.writeInt(p0);
        if (p1 != null) {
            var1.writeInt(1);
            p1.writeToParcel(var1, 0);
        } else {
            var1.writeInt(0);
        }
        boolean var2 = this.mRemote.transact(1, var1, null, 1);
        if (!var2) {
            IResultReceiver var3 = IResultReceiver$Stub.getDefaultImpl();
            if (var3 != null) {
                IResultReceiver var4 = IResultReceiver$Stub.getDefaultImpl();
                var4.send(p0, p1);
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
