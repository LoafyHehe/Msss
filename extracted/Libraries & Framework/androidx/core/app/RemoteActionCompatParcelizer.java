// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.core.app.RemoteActionCompatParcelizer (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.core.app;

import androidx.versionedparcelable.VersionedParcel;

public class RemoteActionCompatParcelizer {

    public RemoteActionCompatParcelizer() {
        super();
        return;
    }

    public static RemoteActionCompat read(VersionedParcel p0) {
        RemoteActionCompat var1 = new RemoteActionCompat();
        VersionedParcelable var2 = p0.readVersionedParcelable(var1.mIcon, 1);
        var1.mIcon = var2;
        CharSequence var3 = p0.readCharSequence(var1.mTitle, 2);
        var1.mTitle = var3;
        CharSequence var4 = p0.readCharSequence(var1.mContentDescription, 3);
        var1.mContentDescription = var4;
        Parcelable var5 = p0.readParcelable(var1.mActionIntent, 4);
        var1.mActionIntent = var5;
        boolean var6 = p0.readBoolean(var1.mEnabled, 5);
        var1.mEnabled = var6;
        boolean var7 = p0.readBoolean(var1.mShouldShowIcon, 6);
        var1.mShouldShowIcon = var7;
        return var1;
    }

    public static void write(RemoteActionCompat p0, VersionedParcel p1) {
        p1.setSerializationFlags(false, false);
        p1.writeVersionedParcelable(p0.mIcon, 1);
        p1.writeCharSequence(p0.mTitle, 2);
        p1.writeCharSequence(p0.mContentDescription, 3);
        p1.writeParcelable(p0.mActionIntent, 4);
        p1.writeBoolean(p0.mEnabled, 5);
        p1.writeBoolean(p0.mShouldShowIcon, 6);
        return;
    }
}
