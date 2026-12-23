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
        super();
        int var1 = Integer.bitCount(8);
        if (var1 != 1) {
            int var2 = Integer.highestOneBit(7);
        }
        this.d = (var1 + (var2 << 1));
        this.a = new int[(var2 << 1)];
        return;
    }

    public final void a(int p0) {
        this.a[this.c] = p0;
        this.c = (this.d & (this.c + this.c));
        if ((this.d & (this.c + this.c)) == this.b) {
            if ((r3 << this.a.length) >= 0) {
                o0.b(0, this.b, this.a.length, this.a, new int[(r3 << this.a.length)]);
                o0.b((this.a.length - this.b), 0, this.b, this.a, new int[(r3 << this.a.length)]);
                this.a = new int[(r3 << this.a.length)];
                this.b = 0;
                this.c = this.a.length;
                this.d = ((r3 << this.a.length) + (r3 << this.a.length));
                return;
            }
            u.p("Max array capacity exceeded");
        }
        return;
    }
}
