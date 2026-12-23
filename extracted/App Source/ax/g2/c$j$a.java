// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.c$j$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.content.Context;
import android.os.Bundle;

public final class c$j$a extends c$i$a {

    public final c$j Y;

    public c$j$a(c$j p0, Context p1) {
        this.Y = p0;
        new c$i$a(p0, p1);
        return;
    }

    public final void onLoadChildren(String p0, MediaBrowserService$Result p1, Bundle p2) {
        MediaSessionCompat.a(p2);
        new c$m(p1);
        new g(this.Y, p0, new c$m(p1), p2);
        this.Y.f.o0 = this.Y.f.Y;
        this.Y.f.p(p0, new g(this.Y, p0, new c$m(p1), p2), p2);
        this.Y.f.o0 = 0;
        this.Y.f.o0 = 0;
        return;
    }
}
