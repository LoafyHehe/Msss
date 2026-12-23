// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f7.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f7;

import android.app.Activity;

public class a extends b {

    public a(Activity p0, String p1, String p2, b$d p3) {
        new b(p0, b$c.X, p1, 0, 0, 0, p2, p3);
        return;
    }

    public static a F(Activity p0, String p1, String p2, b$d p3) {
        new a(p0, p1, p2, p3);
        new a$a(p3);
        new a(p0, p1, p2, p3).setOnCancelListener(new a$a(p3));
        return new a(p0, p1, p2, p3);
    }
}
