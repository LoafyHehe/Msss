// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.h$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import ax.x0.b;

final class h$a extends i0$b {

    final RecyclerView$f a;
    private final p b;
    private final b c;

    public h$a(i0 p0, p p1, RecyclerView$f p2, b p3) {
        super();
        p0.a(this);
        if (p1 != null) {
        } else {
        }
        t0.b(false);
        if (p2 != null) {
        } else {
        }
        t0.b(false);
        if (p3 != null) {
        }
        t0.b(true);
        this.b = p1;
        this.a = p2;
        this.c = p3;
        return;
    }

    public void a(Object p0, boolean p1) {
        int var1 = this.b.b(p0);
        if (var1 < 0) {
            StringBuilder var2 = new StringBuilder("Item change notification received for unknown item: ");
            var2.append(p0);
            String var3 = var2.toString();
            int var4 = Log.w("EventsRelays", var3);
            return;
        }
        h$a$a var5 = new h$a$a(this, var1);
        this.c.accept(var5);
        return;
    }
}
