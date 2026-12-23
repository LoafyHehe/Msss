// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l2.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l2;

import android.os.Bundle;

public final class f implements e {

    private static final String c;
    private static final String d;
    public final String a;
    public final int b;

    static {
        String var1 = l0.G0(0);
        f.c = var1;
        String var3 = l0.G0(1);
        f.d = var3;
        return;
    }

    public f(String p0, int p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public static f a(Bundle p0) {
        String var1 = p0.getString(f.c);
        Object var2 = a.e(var1);
        int var3 = p0.getInt(f.d);
        new f(var2, var3);
        return new f(var2, var3);
    }

    public Bundle b() {
        new Bundle();
        new Bundle().putString(f.c, this.a);
        new Bundle().putInt(f.d, this.b);
        return new Bundle();
    }
}
