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
        StringBuilder var2 = var1.append(p0);
        StringBuilder var3 = var1.append(p3);
        StringBuilder var4 = var1.append(p1);
        String var5 = var1.toString();
        return var5;
    }

    public static String k(String p0, String p1, String p2, String p3, String p4) {
        StringBuilder var1 = new StringBuilder(p0);
        StringBuilder var2 = var1.append(p1);
        StringBuilder var3 = var1.append(p2);
        StringBuilder var4 = var1.append(p3);
        StringBuilder var5 = var1.append(p4);
        String var6 = var1.toString();
        return var6;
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
        StringBuilder var2 = var1.append(p0);
        String var3 = var1.toString();
        IOException var4 = new IOException(var3);
        throw var4;
    }

    public static void p(String p0, Object p1, Object p2) {
        StringBuilder var1 = new StringBuilder(p0);
        StringBuilder var2 = var1.append(p1);
        StringBuilder var3 = var1.append(p2);
        String var4 = var1.toString();
        IllegalStateException var5 = new IllegalStateException(var4);
        throw var5;
    }

    public static void q(String p0, Object p1, Object p2, Object p3) {
        StringBuilder var1 = new StringBuilder(p0);
        StringBuilder var2 = var1.append(p1);
        StringBuilder var3 = var1.append(p2);
        StringBuilder var4 = var1.append(p3);
        String var5 = var1.toString();
        IOException var6 = new IOException(var5);
        throw var6;
    }

    public static void r(String p0, Object[] p1) {
        String var1 = String.format(p0, p1);
        IllegalArgumentException var2 = new IllegalArgumentException(var1);
        throw var2;
    }

    public static boolean s(Object p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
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
        boolean var2 = p0.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 95]
        }
        String var6 = p0.nextName();
        Class var7 = var6.getClass();
        int var8 = var6.hashCode();
        boolean var9 = var6.equals("importance");
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        boolean var13 = var9.equals("name");
        if (var13 != null && var13 != 0) {
            // jump to target [offset 13]
        }
        boolean var17 = var13.equals("frames");
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        p0.skipValue();
        int var22 = p0.nextInt();
        String var23 = p0.nextString();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        g.i("Null name");
        return 0;
        Object var29 = new Object();
        List var30 = a.b("Null name", var29);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 3]
        }
        g.i("Null frames");
        return 0;
        "Null frames".endObject();
        if (0 != 0) {
            // jump to target [offset 13]
        }
        if (var23 == null || var23 == 0) {
            // jump to target [offset 11]
        }
        if (var30 != null && var30 != 0) {
            // jump to target [offset 3]
        }
        r var46 = new r(var23, var22, var30);
        return var46;
        StringBuilder var48 = new StringBuilder();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 7]
        }
        StringBuilder var52 = var48.append(" name");
        if (" name" != null && " name" != 0) {
            // jump to target [offset 7]
        }
        StringBuilder var56 = var48.append(" importance");
        if (var30 != null && var30 != 0) {
            // jump to target [offset 7]
        }
        StringBuilder var60 = var48.append(" frames");
        String var61 = a.e(var48, "Missing required properties:");
        d.u(var61);
        return 0;
    }

    public String f(Context p0) {
        PackageManager var1 = p0.getPackageManager();
        boolean var2 = var1.hasSystemFeature("android.hardware.type.television");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        return "tv";
        PackageManager var7 = "tv".getPackageManager();
        boolean var8 = var7.hasSystemFeature("android.hardware.type.watch");
        if (var8 == null || var8 == 0) {
            // jump to target [offset 5]
        }
        return "watch";
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 17]
        }
        PackageManager var16 = "watch".getPackageManager();
        boolean var17 = var16.hasSystemFeature("android.hardware.type.automotive");
        if (var17 == null || var17 == 0) {
            // jump to target [offset 5]
        }
        return "auto";
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 17]
        }
        PackageManager var25 = "auto".getPackageManager();
        boolean var26 = var25.hasSystemFeature("android.hardware.type.embedded");
        if (var26 == null || var26 == 0) {
            // jump to target [offset 5]
        }
        return "embedded";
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
