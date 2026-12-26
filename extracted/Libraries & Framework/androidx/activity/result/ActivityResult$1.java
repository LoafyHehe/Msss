// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.result.ActivityResult$1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity.result;

import android.os.Parcel;

class ActivityResult$1 implements Parcelable$Creator {

    ActivityResult$1() {
        super();
        return;
    }

    public ActivityResult createFromParcel(Parcel p0) {
        ActivityResult var1 = new ActivityResult(p0);
        return var1;
    }

    public Object createFromParcel(Parcel p0) {
        ActivityResult var1 = this.createFromParcel(p0);
        return var1;
    }

    public ActivityResult[] newArray(int p0) {
        return new ActivityResult[p0];
    }

    public Object[] newArray(int p0) {
        ActivityResult[] var1 = this.newArray(p0);
        return var1;
    }
}
