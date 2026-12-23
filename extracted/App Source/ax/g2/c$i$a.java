// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.c$i$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.content.Context;

public class c$i$a extends c$h$a {

    public final c$i X;

    public c$i$a(c$i p0, Context p1) {
        this.X = p0;
        new c$h$a(p0, p1);
        return;
    }

    public final void onLoadItem(String p0, MediaBrowserService$Result p1) {
        new c$m(p1);
        new f(p0, new c$m(p1));
        this.X.e.o0 = this.X.e.Y;
        this.X.e.r(p0, new f(p0, new c$m(p1)));
        this.X.e.o0 = 0;
        return;
    }
}
