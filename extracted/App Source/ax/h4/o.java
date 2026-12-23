// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h4.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h4;

import androidx.media3.decoder.a;
import java.util.List;

public abstract class o extends a implements j {

    private j n0;
    private long o0;

    public o() {
        new a();
        return;
    }

    public int c(long p0) {
        Object var1 = a.e(this.n0);
        int var2 = var1.c(p0, r5);
        return var2;
    }

    public long f(int p0) {
        Object var1 = a.e(this.n0);
        long var2 = var1.f(p0);
        return var2;
    }

    public List g(long p0) {
        Object var1 = a.e(this.n0);
        List var2 = var1.g(p0, r5);
        return var2;
    }

    public int h() {
        Object var1 = a.e(this.n0);
        int var2 = var1.h();
        return var2;
    }

    public void j() {
        super.j();
        this.n0 = 0;
        return;
    }

    public void u(long p0, j p1, long p2) {
        this.X = p0;
        this.n0 = p1;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        this.o0 = p2;
        return;
    }
}
