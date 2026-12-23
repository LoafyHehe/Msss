// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.b0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import java.util.List;

final class b0 {

    private final List a;
    private final RecyclerView$s b;
    private final i0$b c;

    public b0() {
        super();
        ArrayList var1 = new ArrayList();
        this.a = var1;
        b0$a var2 = new b0$a(this);
        this.b = var2;
        b0$b var3 = new b0$b(this);
        this.c = var3;
        return;
    }

    public void a(c0 p0) {
        boolean var1 = this.a.add(p0);
        return;
    }

    public void b() {
        Iterator var1 = this.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            boolean var4 = var3.b();
            if (!var4) { continue; }
            var3.reset();
            continue;
        }
        return;
    }

    public RecyclerView$s c() {
        return this.b;
    }

    public i0$b d() {
        return this.c;
    }
}
