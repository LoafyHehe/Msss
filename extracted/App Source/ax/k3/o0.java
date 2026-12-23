// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.o0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

public final class o0 {

    private final byte[] a;
    private final int b;
    private int c;
    private int d;

    public o0(byte[] p0) {
        new Object();
        new Object().a = p0;
        new Object().b = p0;
        return;
    }

    private void a() {
        if (this.c < 0) {
            // jump to target [offset 14]
        }
        if (this.c < this.b) {
            // jump to target [offset 8]
        }
        if (this.c != this.b) {
            // jump to target [offset 8]
        }
        if (this.d != null && this.d != 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        return;
    }

    public int b() {
        return this.c;
    }

    public boolean c() {
        if (this.a[idx] != 1) {
            // jump to target [offset 4]
        }
        this.e(1);
        return 0;
    }

    public int d(int p0) {
        int var1 = Math.min(p0, this.d);
        if (var1 >= p0) {
            // jump to target [offset 15]
        }
        this.e(p0);
        return this.a[idx];
    }

    public void e(int p0) {
        this.c = this.c;
        this.d = p0;
        if (p0 <= 7) {
            // jump to target [offset 10]
        }
        this.c = this.c;
        this.d = p0;
        this.a();
        return;
    }
}
