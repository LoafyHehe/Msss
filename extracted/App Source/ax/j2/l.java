// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.content.res.Configuration;
import android.system.StructTimespec;
import ax.jm.b;
import ax.ls.i;
import ax.m2.j;

public final class l implements i, j {

    public static int a(int p0, int p1, int p2, int p3, int p4) {
        int var1 = Math.max(p0, p4);
        return var1;
    }

    public static int b(int p0, int p1, String p2) {
        int var1 = p2.hashCode();
        return var1;
    }

    public static long c(StructTimespec p0) {
        return p0.tv_sec;
    }

    public static b d(String p0) {
        b var1 = c.h();
        b var2 = var1.f();
        b var3 = var2.b(p0);
        return var3;
    }

    public static a$b e(String p0, String p1, String p2, String p3) {
        a var1 = a.i();
        a$b var2 = var1.m(p0, p1);
        a$b var3 = var2.c(p2, p3);
        return var3;
    }

    public static void f(Configuration p0, int p1) {
        p0.colorMode = p1;
        return;
    }

    public static void g(AutoCloseable p0) {
        if ((p0 instanceof AutoCloseable) == null || (p0 instanceof AutoCloseable) == 0) {
            // jump to target [offset 6]
        }
        p0.close();
        return;
        if ((p0 instanceof ExecutorService) == null || (p0 instanceof ExecutorService) == 0) {
            // jump to target [offset 8]
        }
        i0.a(p0);
        return;
        if ((p0 instanceof TypedArray) == null || (p0 instanceof TypedArray) == 0) {
            // jump to target [offset 8]
        }
        p0.recycle();
        return;
        if ((p0 instanceof MediaMetadataRetriever) == null || (p0 instanceof MediaMetadataRetriever) == 0) {
            // jump to target [offset 8]
        }
        p0.release();
        return;
        if ((p0 instanceof MediaDrm) == null || (p0 instanceof MediaDrm) == 0) {
            // jump to target [offset 8]
        }
        p0.release();
        return;
        if ((p0 instanceof DrmManagerClient) == null || (p0 instanceof DrmManagerClient) == 0) {
            // jump to target [offset 8]
        }
        p0.release();
        return;
        if ((p0 instanceof ContentProviderClient) == null || (p0 instanceof ContentProviderClient) == 0) {
            // jump to target [offset 8]
        }
        boolean var34 = p0.release();
        return;
        l.n();
        return;
    }

    public static void h(Object p0, String p1) {
        new StringBuilder(p1);
        StringBuilder var2 = new StringBuilder(p1).append(p0);
        String var3 = new StringBuilder(p1).toString();
        new FileNotFoundException(var3);
        throw new FileNotFoundException(var3);
    }

    public static void i(Throwable p0) {
        String var1 = p0.toString();
        new JSchException(var1, p0);
        throw new JSchException(var1, p0);
    }

    public void accept(Object p0) {
        p0.i();
        return;
    }
}
