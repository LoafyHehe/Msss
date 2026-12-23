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
        if (p1 == null || p1 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 3]
        }
        t0.b(1);
        this.b = p1;
        this.a = p2;
        this.c = p3;
        return;
    }

    public void a(Object p0, boolean p1) {
        int var1 = this.b.b(p0);
        if (var1 >= 0) {
            // jump to target [offset 22]
        }
        StringBuilder var5 = new StringBuilder("Item change notification received for unknown item: ");
        StringBuilder var6 = var5.append(p0);
        String var7 = var5.toString();
        int var8 = Log.w("EventsRelays", var7);
        return;
        h$a$a var10 = new h$a$a(this, "EventsRelays");
        this.c.accept(var10);
        return;
    }
}
