// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.t4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class t4 extends y {

    public final z5 e;

    public t4(z5 p0, h4 p1) {
        Object var1 = Objects.requireNonNull(p0);
        this.e = p0;
        super(p1);
        return;
    }

    public final void a() {
        d3.l(this.e.q.v0);
        s4 var2 = new s4(this.e.q.v0);
        Thread var3 = new Thread(var2);
        var3.start();
        return;
    }
}
