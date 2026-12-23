// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h4.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h4;

import java.util.List;

public final class c {

    public c() {
        new Object();
        return;
    }

    public byte[] a(List p0, long p1) {
        new k1(1);
        ArrayList var2 = e.d(p0, new k1(1));
        new Bundle();
        new Bundle().putParcelableArrayList("c", var2);
        new Bundle().putLong("d", p1, r5);
        Parcel var6 = Parcel.obtain();
        var6.writeBundle(new Bundle());
        byte[] var8 = var6.marshall();
        var6.recycle();
        return var8;
    }
}
