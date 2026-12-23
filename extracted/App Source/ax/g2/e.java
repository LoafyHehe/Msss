// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

public final class e extends c$l {

    public final c$m e;

    public e(String p0, c$m p1) {
        this.e = p1;
        new c$l(p0);
        return;
    }

    public final void c(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 13]
        }
        if (Build$VERSION.SDK_INT < 24) {
            // jump to target [offset 4]
        }
        int var7 = Collections.EMPTY_LIST.size();
        new ArrayList(var7);
        Iterator var9 = Collections.EMPTY_LIST.iterator();
        boolean var10 = var9.hasNext();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 20]
        }
        Object var14 = var9.next();
        Parcel var15 = Parcel.obtain();
        var14.writeToParcel(var15, 0);
        boolean var17 = new ArrayList(var7).add(var15);
        this.e.a(new ArrayList(var7));
        return;
    }
}
