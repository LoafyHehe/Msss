// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k;

import ax.l.a;

public final class h extends c {

    public final e a;
    public final String b;
    public final a c;

    public h(e p0, String p1, a p2) {
        this.a = p0;
        this.b = p1;
        this.c = p2;
        new c();
        return;
    }

    public final void a(Object p0) {
        Object var1 = this.a.b.get(this.b);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 20]
        }
        int var5 = var1.intValue();
        boolean var6 = this.a.d.add(this.b);
        this.a.b(var5, this.c, p0);
        return;
        boolean var9 = this.a.d.remove(this.b);
        throw p0;
        i.l("Attempting to launch an unregistered ActivityResultLauncher with contract ", this.c, " and input ", p0, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        return;
    }
}
