// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.jc.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.jc;

import android.os.Parcel;

public final class b$a extends RuntimeException {

    public b$a(String p0, Parcel p1) {
        int var1 = p1.dataPosition();
        int var2 = p1.dataSize();
        new StringBuilder(p0);
        StringBuilder var4 = new StringBuilder(p0).append(" Parcel: pos=");
        StringBuilder var5 = new StringBuilder(p0).append(var1);
        StringBuilder var6 = new StringBuilder(p0).append(" size=");
        StringBuilder var7 = new StringBuilder(p0).append(var2);
        String var8 = new StringBuilder(p0).toString();
        new RuntimeException(var8);
        return;
    }
}
