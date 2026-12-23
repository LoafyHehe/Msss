// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ka.d$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ka;

class d$b {

    private final byte[] a;

    public d$b() {
        new Object();
        new Object().a = new byte[32];
        return;
    }

    private int c(Object p0) {
        int var1 = p0.hashCode();
        return var1;
    }

    public void a(String p0, int p1) {
        int var1 = this.c(p0);
        if (p1 >= 255) {
            // jump to target [offset 8]
        }
        array[idx] = p1;
        return;
        array[idx] = 0;
        return;
    }

    public int b(Object p0) {
        int var1 = this.c(p0);
        return this.a[idx];
    }
}
