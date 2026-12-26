// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: android.support.v4.os.ResultReceiver (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package android.support.v4.os;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;

public class ResultReceiver implements Parcelable {

    public static final Parcelable$Creator CREATOR;
    final Handler mHandler;
    final boolean mLocal;
    IResultReceiver mReceiver;

    static {
        ResultReceiver$1 var1 = new ResultReceiver$1();
        ResultReceiver.CREATOR = var1;
        return;
    }

    public ResultReceiver(Handler p0) {
        super();
        this.mLocal = true;
        this.mHandler = p0;
        return;
    }

    ResultReceiver(Parcel p0) {
        super();
        this.mLocal = false;
        this.mHandler = null;
        IBinder var1 = p0.readStrongBinder();
        IResultReceiver var2 = IResultReceiver$Stub.asInterface(var1);
        this.mReceiver = var2;
        return;
    }

    public int describeContents() {
        return 0;
    }

    protected void onReceiveResult(int p0, Bundle p1) {
        return;
    }

    public void send(int p0, Bundle p1) {
        if (this.mLocal) {
            if (this.mHandler != null) {
                ResultReceiver$MyRunnable var1 = new ResultReceiver$MyRunnable(this, p0, p1);
                boolean var2 = this.mHandler.post(var1);
            } else {
                this.onReceiveResult(p0, p1);
            }
            return;
        }
        if (this.mReceiver != null) {
            this.mReceiver.send(p0, p1);
        }
        return;
    }

    public void writeToParcel(Parcel p0, int p1) {
        if (this.mReceiver == null) {
            ResultReceiver$MyResultReceiver var1 = new ResultReceiver$MyResultReceiver(this);
            this.mReceiver = var1;
        }
        IBinder var2 = this.mReceiver.asBinder();
        p0.writeStrongBinder(var2);
        return;
        throw var3;
    }
}
