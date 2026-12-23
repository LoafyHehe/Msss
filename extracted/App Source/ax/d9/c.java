// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d9.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d9;

public abstract class c extends a {

    private final int X;
    private final int Y;

    public c() {
        new c(-2147483648, -2147483648);
        return;
    }

    public c(int p0, int p1) {
        new a();
        new a().X = p0;
        new a().Y = p1;
        return;
    }

    public final void b(d p0) {
        boolean var1 = i.r(this.X, this.Y);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        p0.c(this.X, this.Y);
        return;
        StringBuilder var7 = d.i("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ", this.X, " and height: ");
        String var8 = y5.l(var7, this.Y, ", either provide dimensions in the constructor or call override()");
        g.l(var8);
        return;
    }

    public void f(d p0) {
        return;
    }
}
