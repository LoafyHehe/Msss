// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.f$h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

enum f$h {

    public static f$h X;
    public static f$h Y;
    public static f$h Z;
    public static f$h n0;
    public static f$h o0;
    private static final f$h[] p0;
    public static f$h q;

    static {
        new f$h("INITIALIZE", 0);
        f$h.q = new f$h("INITIALIZE", 0);
        new f$h("RESOURCE_CACHE", 1);
        f$h.X = new f$h("RESOURCE_CACHE", 1);
        new f$h("DATA_CACHE", 2);
        f$h.Y = new f$h("DATA_CACHE", 2);
        new f$h("SOURCE", 3);
        f$h.Z = new f$h("SOURCE", 3);
        new f$h("ENCODE", 4);
        f$h.n0 = new f$h("ENCODE", 4);
        new f$h("FINISHED", 5);
        f$h.o0 = new f$h("FINISHED", 5);
        array[idx] = new f$h("INITIALIZE", 0);
        array[idx] = new f$h("RESOURCE_CACHE", 1);
        array[idx] = new f$h("DATA_CACHE", 2);
        array[idx] = new f$h("SOURCE", 3);
        array[idx] = new f$h("ENCODE", 4);
        array[idx] = new f$h("FINISHED", 5);
        f$h.p0 = new f$h[6];
        return;
    }

    private f$h(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static f$h valueOf(String p0) {
        Enum var1 = Enum.valueOf(f$h.class, p0);
        return var1;
    }

    public static f$h[] values() {
        Object var1 = f$h.p0.clone();
        return var1;
    }
}
