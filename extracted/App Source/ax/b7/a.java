// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b7.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b7;

import android.content.Context;
import java.util.logging.Logger;

public class a {

    private static final Logger b;
    public static final String c;
    private static a d;
    private Context a;

    static {
        Logger var1 = j.a(a.class);
        a.b = var1;
        a.c = ProductCatalogImpl.CATEGORY_PREMIUM_BASIC;
        return;
    }

    public a(Context p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public static a b() {
        return a.d;
    }

    public static void d(Context p0) {
        if (a.d != null && a.d != 0) {
            // jump to target [offset 9]
        }
        new a(p0);
        a.d = new a(p0);
        return;
    }

    public String a(String p0) {
        return "";
    }

    public boolean c(String p0) {
        return 0;
    }

    public boolean e(String p0) {
        return 0;
    }
}
