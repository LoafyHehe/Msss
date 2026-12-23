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
        new i0$b();
        p0.a(new i0$b());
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
        new i0$b().b = p1;
        new i0$b().a = p2;
        new i0$b().c = p3;
        return;
    }

    public void a(Object p0, boolean p1) {
        int var1 = this.b.b(p0);
        if (var1 >= 0) {
            // jump to target [offset 22]
        }
        new StringBuilder("Item change notification received for unknown item: ");
        StringBuilder var6 = new StringBuilder("Item change notification received for unknown item: ").append(p0);
        String var7 = new StringBuilder("Item change notification received for unknown item: ").toString();
        int var8 = Log.w("EventsRelays", var7);
        return;
        new h$a$a(this, "EventsRelays");
        this.c.accept(new h$a$a(this, "EventsRelays"));
        return;
    }
}
