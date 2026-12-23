// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h2.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h2;

public final class a {

    public static Notification$MediaStyle a() {
        new Notification$MediaStyle();
        return new Notification$MediaStyle();
    }

    public static Notification$MediaStyle b(Notification$MediaStyle p0, int[] p1, MediaSessionCompat$Token p2) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        a.e(p0, p1);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 11]
        }
        Object var8 = p2.e();
        a.c(p0, var8);
        return p0;
    }

    public static void c(Notification$MediaStyle p0, MediaSession$Token p1) {
        Notification$MediaStyle var1 = p0.setMediaSession(p1);
        return;
    }

    public static void d(Notification$Builder p0, Notification$MediaStyle p1) {
        Notification$Builder var1 = p0.setStyle(p1);
        return;
    }

    public static void e(Notification$MediaStyle p0, int[] p1) {
        Notification$MediaStyle var1 = p0.setShowActionsInCompactView(p1);
        return;
    }
}
