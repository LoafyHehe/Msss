// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.core.graphics.drawable.IconCompatParcelizer (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.core.graphics.drawable;

import androidx.versionedparcelable.VersionedParcel;

public class IconCompatParcelizer {

    public IconCompatParcelizer() {
        super();
        return;
    }

    public static IconCompat read(VersionedParcel p0) {
        IconCompat var1 = new IconCompat();
        int var2 = p0.readInt(var1.mType, 1);
        var1.mType = var2;
        byte[] var3 = p0.readByteArray(var1.mData, 2);
        var1.mData = var3;
        Parcelable var4 = p0.readParcelable(var1.mParcelable, 3);
        var1.mParcelable = var4;
        int var5 = p0.readInt(var1.mInt1, 4);
        var1.mInt1 = var5;
        int var6 = p0.readInt(var1.mInt2, 5);
        var1.mInt2 = var6;
        Parcelable var7 = p0.readParcelable(var1.mTintList, 6);
        var1.mTintList = var7;
        String var8 = p0.readString(var1.mTintModeStr, 7);
        var1.mTintModeStr = var8;
        String var9 = p0.readString(var1.mString1, 8);
        var1.mString1 = var9;
        var1.onPostParceling();
        return var1;
    }

    public static void write(IconCompat p0, VersionedParcel p1) {
        p1.setSerializationFlags(true, true);
        boolean var1 = p1.isStream();
        p0.onPreParceling(var1);
        if (-1 != p0.mType) {
            p1.writeInt(p0.mType, 1);
        }
        if (p0.mData != null) {
            p1.writeByteArray(p0.mData, 2);
        }
        if (p0.mParcelable != null) {
            p1.writeParcelable(p0.mParcelable, 3);
        }
        if (p0.mInt1 != 0) {
            p1.writeInt(p0.mInt1, 4);
        }
        if (p0.mInt2 != 0) {
            p1.writeInt(p0.mInt2, 5);
        }
        if (p0.mTintList != null) {
            p1.writeParcelable(p0.mTintList, 6);
        }
        if (p0.mTintModeStr != null) {
            p1.writeString(p0.mTintModeStr, 7);
        }
        if (p0.mString1 != null) {
            p1.writeString(p0.mString1, 8);
        }
        return;
    }
}
