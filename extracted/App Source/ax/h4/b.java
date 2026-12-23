// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h4.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h4;

public final class b {

    public b() {
        new Object();
        return;
    }

    public d a(long p0, byte[] p1, int p2, int p3) {
        Parcel var1 = Parcel.obtain();
        var1.unmarshall(p1, p2, p3);
        var1.setDataPosition(0);
        ClassLoader var4 = Bundle.class.getClassLoader();
        Bundle var5 = var1.readBundle(var4);
        var1.recycle();
        ArrayList var7 = var5.getParcelableArrayList("c");
        Object var8 = a.e(var7);
        new a(0);
        x var10 = e.b(new a(0), var8);
        long var11 = var5.getLong("d");
        new d(var10, p0, r3, var11, r5);
        return new d(var10, p0, r3, var11, r5);
    }
}
