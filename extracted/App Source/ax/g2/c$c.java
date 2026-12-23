// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.c$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import ax.h.b;

public final class c$c extends c$l {

    public final b e;

    public c$c(String p0, b p1) {
        this.e = p1;
        new c$l(p0);
        return;
    }

    public final void c(Object p0) {
        if (this.d != null && this.d != 0) {
            // jump to target [offset 28]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        new Bundle();
        Object[] var8 = p0.toArray(new MediaBrowserCompat$MediaItem[0]);
        new Bundle().putParcelableArray("search_results", var8);
        this.e.b(0, new Bundle());
        return;
        this.e.b(-1, 0);
        return;
    }
}
