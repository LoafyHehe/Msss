// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.f$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

class f$g implements Runnable {

    final f$i X;
    final g Y;
    final f Z;
    final NsdManager$DiscoveryListener q;

    public f$g(f p0, NsdManager$DiscoveryListener p1, f$i p2, g p3) {
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p0;
        new Object();
        return;
    }

    public void run() {
        boolean var1 = f.r(this.Z, this.q);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        this.X.a(this.Y);
        return;
    }
}
