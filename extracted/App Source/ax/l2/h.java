// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l2.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l2;

import android.os.Bundle;

public final class h implements e {

    private static final String d;
    private static final String e;
    private static final String f;
    public int a;
    public int b;
    public final int c;

    static {
        String var1 = l0.G0(0);
        h.d = var1;
        String var3 = l0.G0(1);
        h.e = var3;
        String var5 = l0.G0(2);
        h.f = var5;
        return;
    }

    public h(int p0, int p1, int p2) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        return;
    }

    public static h a(Bundle p0) {
        int var1 = p0.getInt(h.d);
        int var2 = p0.getInt(h.e);
        int var3 = p0.getInt(h.f);
        new h(var1, var2, var3);
        return new h(var1, var2, var3);
    }

    public Bundle b() {
        new Bundle();
        new Bundle().putInt(h.d, this.a);
        new Bundle().putInt(h.e, this.b);
        new Bundle().putInt(h.f, this.c);
        return new Bundle();
    }
}
