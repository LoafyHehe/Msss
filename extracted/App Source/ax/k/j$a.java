// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k.j$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k;

import android.os.Parcel;

public final class j$a implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        Class var1 = p0.getClass();
        ClassLoader var2 = IntentSender.class.getClassLoader();
        Parcelable var3 = p0.readParcelable(var2);
        Class var4 = var3.getClass();
        ClassLoader var5 = Intent.class.getClassLoader();
        Parcelable var6 = p0.readParcelable(var5);
        int var7 = p0.readInt();
        int var8 = p0.readInt();
        new j(var3, var6, var7, var8);
        return new j(var3, var6, var7, var8);
    }

    public final Object[] newArray(int p0) {
        return new j[p0];
    }
}
