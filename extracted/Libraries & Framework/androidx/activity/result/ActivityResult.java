// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.result.ActivityResult (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity.result;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

public final class ActivityResult implements Parcelable {

    public static final Parcelable$Creator CREATOR;
    private final Intent mData;
    private final int mResultCode;

    static {
        ActivityResult$1 var1 = new ActivityResult$1();
        ActivityResult.CREATOR = var1;
        return;
    }

    public ActivityResult(int p0, Intent p1) {
        super();
        this.mResultCode = p0;
        this.mData = p1;
        return;
    }

    ActivityResult(Parcel p0) {
        super();
        int var1 = p0.readInt();
        this.mResultCode = var1;
        int var2 = p0.readInt();
        if (var2 != 0) {
            Object var3 = Intent.CREATOR.createFromParcel(p0);
        }
        this.mData = var3;
        return;
    }

    public static String resultCodeToString(int p0) {
        if (p0 != -1) {
            if (p0 != 0) {
                String var1 = String.valueOf(p0);
                return var1;
            }
            return "RESULT_CANCELED";
        }
        return "RESULT_OK";
    }

    public int describeContents() {
        return 0;
    }

    public Intent getData() {
        return this.mData;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public String toString() {
        StringBuilder var1 = new StringBuilder("ActivityResult{resultCode=");
        String var2 = ActivityResult.resultCodeToString(this.mResultCode);
        var1.append(var2);
        var1.append(", data=");
        var1.append(this.mData);
        var1.append(125);
        String var3 = var1.toString();
        return var3;
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.writeInt(this.mResultCode);
        if (this.mData != null) {
        }
        p0.writeInt(1);
        if (this.mData != null) {
            this.mData.writeToParcel(p0, p1);
        }
        return;
    }
}
