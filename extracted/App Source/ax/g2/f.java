// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

public final class f extends c$l {

    public final c$m e;

    public f(String p0, c$m p1) {
        this.e = p1;
        new c$l(p0);
        return;
    }

    public final void c(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 7]
        }
        this.e.a(0);
        return;
        Parcel var6 = Parcel.obtain();
        0.writeToParcel(var6, 0);
        this.e.a(var6);
        return;
    }
}
