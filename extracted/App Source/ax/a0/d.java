// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

public final class d {

    public int[] a;
    public int b;
    public int c;
    public int d;

    public d() {
        new Object();
        int var2 = Integer.bitCount(8);
        if (var2 == 1) {
            // jump to target [offset 8]
        }
        int var6 = Integer.highestOneBit(7);
        new Object().d = var2;
        new Object().a = new int[var6];
        return;
    }

    public final void a(int p0) {
        array[idx] = p0;
        this.c = this.d;
        if (this.d != this.b) {
            // jump to target [offset 38]
        }
        if (r3 < 0) {
            // jump to target [offset 26]
        }
        o0.b(0, this.b, this.d, this.a, new int[r3]);
        o0.b(r2, 0, this.b, this.a, new int[r3]);
        this.a = new int[r3];
        this.b = 0;
        this.c = this.d;
        this.d = r3;
        return;
        u.p("Max array capacity exceeded");
        return;
    }
}
