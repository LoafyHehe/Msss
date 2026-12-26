// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: android.support.v4.os.ResultReceiver$1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package android.support.v4.os;

import android.os.Parcel;

class ResultReceiver$1 implements Parcelable$Creator {

    ResultReceiver$1() {
        super();
        return;
    }

    public ResultReceiver createFromParcel(Parcel p0) {
        ResultReceiver var1 = new ResultReceiver(p0);
        return var1;
    }

    public Object createFromParcel(Parcel p0) {
        ResultReceiver var1 = this.createFromParcel(p0);
        return var1;
    }

    public ResultReceiver[] newArray(int p0) {
        return new ResultReceiver[p0];
    }

    public Object[] newArray(int p0) {
        ResultReceiver[] var1 = this.newArray(p0);
        return var1;
    }
}
