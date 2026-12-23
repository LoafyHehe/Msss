// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a5.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a5;

import android.content.Context;
import android.net.Uri;
import android.util.JsonReader;
import ax.ag.b0;
import ax.ag.f;
import ax.k3.n;
import ax.k3.r;
import ax.p5.j;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.Map;

public final class e implements k$a$a, a$a, a$a, j$e, r, r$a, e$a, f {

    public static String i(int p0, int p1, String p2, String p3) {
        StringBuilder var1 = new StringBuilder(p2);
        var1.append(p0);
        var1.append(p3);
        var1.append(p1);
        String var2 = var1.toString();
        return var2;
    }

    public static String k(String p0, String p1, String p2, String p3, String p4) {
        StringBuilder var1 = new StringBuilder(p0);
        var1.append(p1);
        var1.append(p2);
        var1.append(p3);
        var1.append(p4);
        String var2 = var1.toString();
        return var2;
    }

    public static FileChannel l(FileOutputStream p0) {
        FileChannel var1 = p0.getChannel();
        FileChannel var2 = DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(var1);
        return var2;
    }

    public static FileChannel m(RandomAccessFile p0) {
        FileChannel var1 = p0.getChannel();
        FileChannel var2 = DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(var1);
        return var2;
    }

    public static void n() {
        t var1 = new t();
        throw var1;
    }

    public static void o(Object p0, String p1) {
        StringBuilder var1 = new StringBuilder(p1);
        var1.append(p0);
        String var2 = var1.toString();
        IOException var3 = new IOException(var2);
        throw var3;
    }

    public static void p(String p0, Object p1, Object p2) {
        StringBuilder var1 = new StringBuilder(p0);
        var1.append(p1);
        var1.append(p2);
        String var2 = var1.toString();
        IllegalStateException var3 = new IllegalStateException(var2);
        throw var3;
    }

    public static void q(String p0, Object p1, Object p2, Object p3) {
        StringBuilder var1 = new StringBuilder(p0);
        var1.append(p1);
        var1.append(p2);
        var1.append(p3);
        String var2 = var1.toString();
        IOException var3 = new IOException(var2);
        throw var3;
    }

    public static void r(String p0, Object[] p1) {
        String var1 = String.format(p0, p1);
        IllegalArgumentException var2 = new IllegalArgumentException(var1);
        throw var2;
    }

    public static boolean s(Object p0) {
        if (p0 != null) {
            return true;
        }
        return false;
    }

    public r a(q$a p0) {
        return this;
    }

    public r b(int p0) {
        return this;
    }

    public Constructor c() {
        Constructor var1 = k.c();
        return var1;
    }

    public Object d(b0 p0) {
        d var1 = FirebaseInstallationsRegistrar.a(p0);
        return var1;
    }

    public Object e(JsonReader p0) {
        p0.beginObject();
        boolean var1 = p0.hasNext();
        if (var1) {
            String var2 = p0.nextName();
            Class var3 = var2.getClass();
            int var4 = var2.hashCode();
            switch (var4) { /* cases omitted */ }
            boolean var5 = var2.equals("importance");
            if (!var5) {
                continue;
            }
            boolean var6 = var5.equals("name");
            if (!var6) {
                continue;
                boolean var7 = var6.equals("frames");
                if (!var7) {
                    continue;
                }
            }
            switch (0) { /* cases omitted */ }
            p0.skipValue();
            continue;
            int var8 = p0.nextInt();
            continue;
            String var9 = p0.nextString();
            if (var9 != null) {
                continue;
            }
            g.i("Null name");
            return null;
            Object var10 = new Object();
            List var11 = a.b("Null name", var10);
            if (var11 != null) {
                continue;
            }
            g.i("Null frames");
            return null;
        }
        p0.endObject();
        if (0 == 1) {
            if (0 != 0) {
                if (0 == 0) {
                } else {
                    r var12 = new r(null, 0, null);
                    return var12;
                }
            }
        }
        StringBuilder var13 = new StringBuilder();
        if (0 == 0) {
            var13.append(" name");
        }
        if ((" name" & 0) == 0) {
            var13.append(" importance");
        }
        if (0 == 0) {
            var13.append(" frames");
        }
        String var14 = a.e(var13, "Missing required properties:");
        d.u(var14);
        return null;
    }

    public String f(Context p0) {
        PackageManager var1 = p0.getPackageManager();
        boolean var2 = var1.hasSystemFeature("android.hardware.type.television");
        if (var2) {
            return "tv";
        }
        PackageManager var3 = p0.getPackageManager();
        boolean var4 = var3.hasSystemFeature("android.hardware.type.watch");
        if (var4) {
            return "watch";
        }
        if (Build$VERSION.SDK_INT >= 23) {
            PackageManager var5 = p0.getPackageManager();
            boolean var6 = var5.hasSystemFeature("android.hardware.type.automotive");
            if (var6) {
                return "auto";
            }
        }
        if (Build$VERSION.SDK_INT >= 26) {
            PackageManager var7 = p0.getPackageManager();
            boolean var8 = var7.hasSystemFeature("android.hardware.type.embedded");
            if (var8) {
                return "embedded";
            }
        }
        return "";
    }

    public r g(boolean p0) {
        return this;
    }

    public n[] h(Uri p0, Map p1) {
        n[] var1 = e.e();
        return var1;
    }

    public void invoke(Object p0) {
        p0.h0();
        return;
    }

    public void j(j$d p0, j p1) {
        p0.g(p1);
        return;
    }
}
