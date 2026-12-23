// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l2.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l2;

import android.os.Bundle;

public final class i {

    private static final String b;
    public final String a;

    static {
        String var1 = l0.G0(0);
        i.b = var1;
        return;
    }

    public i(String p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public static i a(Bundle p0) {
        String var1 = p0.getString(i.b);
        Object var2 = a.e(var1);
        new i(var2);
        return new i(var2);
    }

    public Bundle b() {
        new Bundle();
        new Bundle().putString(i.b, this.a);
        return new Bundle();
    }
}
