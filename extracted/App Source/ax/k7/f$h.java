// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.f$h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

enum f$h {

    public static f$h X;
    public static f$h Y;
    public static f$h Z;
    private static final f$h[] n0;
    public static f$h q;

    static {
        new f$h("NO_DISCOVERY", 0);
        f$h.q = new f$h("NO_DISCOVERY", 0);
        new f$h("DISCOVERY_STARTING", 1);
        f$h.X = new f$h("DISCOVERY_STARTING", 1);
        new f$h("DISCOVERY_STARTED", 2);
        f$h.Y = new f$h("DISCOVERY_STARTED", 2);
        new f$h("DISCOVERY_STOPPING", 3);
        f$h.Z = new f$h("DISCOVERY_STOPPING", 3);
        f$h[] var9 = f$h.c();
        f$h.n0 = var9;
        return;
    }

    private f$h(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    private static f$h[] c() {
        array[idx] = f$h.q;
        array[idx] = f$h.X;
        array[idx] = f$h.Y;
        array[idx] = f$h.Z;
        return new f$h[4];
    }

    public static f$h valueOf(String p0) {
        Enum var1 = Enum.valueOf(f$h.class, p0);
        return var1;
    }

    public static f$h[] values() {
        Object var1 = f$h.n0.clone();
        return var1;
    }
}
