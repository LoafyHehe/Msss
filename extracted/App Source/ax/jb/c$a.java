// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.jb.c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.jb;

public enum c$a {

    public static c$a X;
    private static final c$a[] Y;
    public static c$a q;

    static {
        new c$a("USB_REQUEST_ASYNC", 0);
        c$a.q = new c$a("USB_REQUEST_ASYNC", 0);
        new c$a("DEVICE_CONNECTION_SYNC", 1);
        c$a.X = new c$a("DEVICE_CONNECTION_SYNC", 1);
        c$a[] var5 = c$a.c();
        c$a.Y = var5;
        return;
    }

    private c$a(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    private static c$a[] c() {
        array[idx] = c$a.q;
        array[idx] = c$a.X;
        return new c$a[2];
    }

    public static c$a valueOf(String p0) {
        Enum var1 = Enum.valueOf(c$a.class, p0);
        return var1;
    }

    public static c$a[] values() {
        Object var1 = c$a.Y.clone();
        return var1;
    }
}
