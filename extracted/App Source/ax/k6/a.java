// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k6.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k6;

import android.content.Context;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;

public class a {

    private static final Logger a;

    static {
        Logger var1 = Logger.getLogger("FileManager.FfmpegExtensionLoader");
        a.a = var1;
        return;
    }

    private static boolean a(String p0) {
        List var1 = a.l();
        new HashSet();
        new FileInputStream(p0);
        new BufferedInputStream(new FileInputStream(p0));
        new ZipInputStream(new BufferedInputStream(new FileInputStream(p0)));
        ZipEntry var6 = new ZipInputStream(new BufferedInputStream(new FileInputStream(p0))).getNextEntry();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 27]
        }
        String var10 = var6.getName();
        boolean var11 = var1.contains(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 12]
        }
        boolean var15 = new HashSet().add(var10);
        ZipEntry var16 = new ZipInputStream(new BufferedInputStream(new FileInputStream(p0))).getNextEntry();
        new ZipInputStream(new BufferedInputStream(new FileInputStream(p0))).closeEntry();
        new ZipInputStream(new BufferedInputStream(new FileInputStream(p0))).close();
        int var19 = new HashSet().size();
        int var20 = var1.size();
        if (var19 != var20) {
            // jump to target [offset 7]
        }
        new ZipInputStream(new BufferedInputStream(new FileInputStream(p0))).close();
        return 1;
        new StringBuilder();
        StringBuilder var27 = new StringBuilder().append("custom codec file is not valid :");
        int var28 = new HashSet().size();
        StringBuilder var29 = new StringBuilder().append(var28);
        StringBuilder var30 = new StringBuilder().append(" != ");
        int var31 = var1.size();
        StringBuilder var32 = new StringBuilder().append(var31);
        String var33 = new StringBuilder().toString();
        a.a.severe(var33);
        new ZipInputStream(new BufferedInputStream(new FileInputStream(p0))).close();
        return 0;
        if (new StringBuilder() == null || new StringBuilder() == 0) {
            // jump to target [offset 5]
        }
        new StringBuilder().close();
        throw a.a;
        if (new StringBuilder() == null || new StringBuilder() == 0) {
            // jump to target [offset 5]
        }
        new StringBuilder().close();
        return 0;
    }

    public static void b() {
        b.k(0);
        return;
    }

    public static int c(Context p0) {
        boolean var1 = b.g();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        int var5 = b.a();
        return var5;
        String var7 = a.k();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        File var12 = a.e(var5);
        boolean var13 = var12.exists();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 4]
        }
        return 3;
        File var18 = a.g(3);
        boolean var19 = var18.exists();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 4]
        }
        return 2;
        File var24 = a.f(2);
        boolean var25 = var24.exists();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static File d(Context p0, String p1, String p2) {
        File var1 = a.j(p0);
        new File(var1, p1);
        new File(new File(var1, p1), p2);
        return new File(new File(var1, p1), p2);
    }

    public static File e(Context p0) {
        File var1 = a.j(p0);
        new File(var1, "libffmpeg.exo-v3.so");
        return new File(var1, "libffmpeg.exo-v3.so");
    }

    private static File f(Context p0) {
        File var1 = a.j(p0);
        new File(var1, "libffmpeg.exo-v1.so");
        return new File(var1, "libffmpeg.exo-v1.so");
    }

    private static File g(Context p0) {
        File var1 = a.j(p0);
        new File(var1, "libffmpeg.exo-v2.so");
        return new File(var1, "libffmpeg.exo-v2.so");
    }

    private static File h(Context p0) {
        File var1 = p0.getFilesDir();
        new File(var1, "libs");
        boolean var3 = new File(var1, "libs").exists();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 5]
        }
        boolean var7 = new File(var1, "libs").mkdirs();
        return new File(var1, "libs");
    }

    private static File i(Context p0, String p1, String p2) {
        File var1 = a.h(p0);
        new File(var1, p1);
        new File(new File(var1, p1), p2);
        return new File(new File(var1, p1), p2);
    }

    private static File j(Context p0) {
        File var1 = p0.getFilesDir();
        new File(var1, "codec");
        boolean var3 = new File(var1, "codec").exists();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 5]
        }
        boolean var7 = new File(var1, "codec").mkdirs();
        return new File(var1, "codec");
    }

    public static String k() {
        if (0 >= r1) {
            // jump to target [offset 14]
        }
        boolean var4 = a.u(Build.SUPPORTED_ABIS[idx]);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return Build.SUPPORTED_ABIS[idx];
        return 0;
    }

    private static List l() {
        List var1 = Arrays.asList(tmp);
        return var1;
    }

    public static boolean m(Context p0) {
        boolean var1 = b.f();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        String var6 = a.k();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        File var11 = a.i(p0, var6, "libex.ffmpeg.exo.so");
        boolean var12 = var11.exists();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 9]
        }
        boolean var16 = a.p(p0, var6);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var21 = a.r(p0);
        if (var21 != null && var21 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        File var26 = a.d(p0, var6, "libavutil.so");
        String var27 = var26.getAbsolutePath();
        System.load(var27);
        File var29 = a.d(p0, var6, "libavresample.so");
        String var30 = var29.getAbsolutePath();
        System.load(var30);
        File var32 = a.d(p0, var6, "libavcodec.so");
        String var33 = var32.getAbsolutePath();
        System.load(var33);
        String var35 = var11.getAbsolutePath();
        System.load(var35);
        b.k(1);
        a.a.fine("custom codec loaded");
        return 1;
        a.a.printStackTrace();
        a.a.severe("custom codec load error");
        return 0;
    }

    public static boolean n(Context p0) {
        boolean var1 = b.g();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        String var6 = a.k();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        File var11 = a.e(p0);
        boolean var12 = var11.exists();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 10]
        }
        boolean var16 = a.v(var11, 3);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        File var21 = a.g(p0);
        boolean var22 = var21.exists();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 10]
        }
        boolean var26 = a.v(var21, 2);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var31 = a.w(p0, var6);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static boolean o(Context p0, String p1) {
        String var1 = a.k();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = a.t(p0, var1);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 9]
        }
        boolean var10 = a.p(p0, var1);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var15 = a.a(p1);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        File var20 = a.j(p0);
        new FileInputStream(p1);
        String var22 = var20.getAbsolutePath();
        boolean var23 = a.x(new FileInputStream(p1), var22, var1);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 16]
        }
        a.a.fine("custom codec installed");
        a.a.fine("custom codec not installed");
        new FileInputStream(p1).close();
        return var23;
        a.a.fine("custom codec not installed");
        var23.printStackTrace();
        if (new FileInputStream(p1) == null || new FileInputStream(p1) == 0) {
            // jump to target [offset 5]
        }
        new FileInputStream(p1).close();
        return 0;
        if (new FileInputStream(p1) == null || new FileInputStream(p1) == 0) {
            // jump to target [offset 5]
        }
        new FileInputStream(p1).close();
        throw var23;
    }

    public static boolean p(Context p0, String p1) {
        AssetManager var1 = p0.getAssets();
        InputStream var2 = var1.open("exolibs.zip");
        File var3 = a.h(p0);
        String var4 = var3.getAbsolutePath();
        boolean var5 = a.x(var2, var4, p1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var2.close();
        return var5;
        var5.printStackTrace();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var2.close();
        return 0;
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var2.close();
        throw 0;
    }

    public static boolean q(String p0) {
        boolean var1 = b.d(p0);
        return var1;
    }

    public static boolean r(Context p0) {
        String var1 = a.k();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        File var6 = a.d(p0, var1, "libavutil.so");
        boolean var7 = var6.exists();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        File var12 = a.d(p0, var1, "libavresample.so");
        boolean var13 = var12.exists();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        File var18 = a.d(p0, var1, "libavcodec.so");
        boolean var19 = var18.exists();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean s(Context p0) {
        File var1 = a.e(p0);
        boolean var2 = var1.exists();
        return var2;
    }

    public static boolean t(Context p0, String p1) {
        File var1 = a.i(p0, p1, "libfm.ffmpeg.exo.so");
        boolean var2 = var1.exists();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        File var7 = a.i(p0, p1, "libex.ffmpeg.exo.so");
        boolean var8 = var7.exists();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static boolean u(String p0) {
        boolean var1 = "armeabi-v7a".equals(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 29]
        }
        boolean var5 = "x86".equals(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 21]
        }
        boolean var9 = "arm64-v8a".equals(p0);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 13]
        }
        boolean var13 = "x86_64".equals(p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static boolean v(File p0, int p1) {
        String var1 = p0.getAbsolutePath();
        System.load(var1);
        b.l(1);
        b.m(p1);
        new StringBuilder("default external codec v");
        StringBuilder var6 = new StringBuilder("default external codec v").append(p1);
        StringBuilder var7 = new StringBuilder("default external codec v").append(" loaded");
        String var8 = new StringBuilder("default external codec v").toString();
        a.a.fine(var8);
        return 1;
        1.printStackTrace();
        a.a.severe("default external codec load error");
        return 0;
    }

    private static boolean w(Context p0, String p1) {
        File var1 = a.f(p0);
        boolean var2 = var1.exists();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 61]
        }
        File var6 = a.i(p0, p1, "libfm.ffmpeg.exo.so");
        boolean var7 = var6.exists();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 9]
        }
        boolean var11 = a.p(p0, p1);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var16 = var1.getAbsolutePath();
        System.load(var16);
        String var18 = var6.getAbsolutePath();
        System.load(var18);
        b.l(1);
        b.m(1);
        a.a.fine("default external codec v1 loaded");
        return 1;
        1.printStackTrace();
        a.a.severe("default external codec load error");
        return 0;
    }

    private static boolean x(InputStream p0, String p1, String p2) {
        new File(p1);
        boolean var2 = new File(p1).exists();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 5]
        }
        boolean var6 = new File(p1).mkdirs();
        String var7 = new File(p1).getCanonicalPath();
        new BufferedInputStream(p0);
        new ZipInputStream(new BufferedInputStream(p0));
        ZipEntry var10 = new ZipInputStream(new BufferedInputStream(p0)).getNextEntry();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 139]
        }
        String var14 = var10.getName();
        new File(p1, var14);
        String var16 = new File(p1, var14).getCanonicalPath();
        boolean var17 = var16.startsWith(var7);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 112]
        }
        boolean var21 = var14.contains(p2);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 97]
        }
        new StringBuilder();
        StringBuilder var26 = new StringBuilder().append("Unzipping to ");
        String var27 = new File(p1, var14).getAbsolutePath();
        StringBuilder var28 = new StringBuilder().append(var27);
        String var29 = new StringBuilder().toString();
        a.a.fine(var29);
        String var31 = new File(p1, var14).getParent();
        new File(var31);
        boolean var33 = new File(var31).mkdirs();
        boolean var34 = var10.isDirectory();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 15]
        }
        boolean var38 = new File(p1, var14).mkdir();
        boolean var39 = new File(p1, var14).exists();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 5]
        }
        boolean var43 = new File(p1, var14).delete();
        new FileOutputStream(new File(p1, var14));
        int var45 = new ZipInputStream(new BufferedInputStream(p0)).read(new byte[1024]);
        if (var45 <= 0) {
            // jump to target [offset 16]
        }
        new FileOutputStream(new File(p1, var14)).write(new byte[1024], 0, var45);
        new FileOutputStream(new File(p1, var14)).close();
        new ZipInputStream(new BufferedInputStream(p0)).closeEntry();
        ZipEntry var52 = new ZipInputStream(new BufferedInputStream(p0)).getNextEntry();
        new IOException("Zip Path Traversal Vulnerability found");
        throw new IOException("Zip Path Traversal Vulnerability found");
        new ZipInputStream(new BufferedInputStream(p0)).closeEntry();
        new ZipInputStream(new BufferedInputStream(p0)).close();
        if (new FileOutputStream(new File(p1, var14)) == null || new FileOutputStream(new File(p1, var14)) == 0) {
            // jump to target [offset 5]
        }
        new FileOutputStream(new File(p1, var14)).close();
        return 1;
        1.printStackTrace();
        if (new FileOutputStream(new File(p1, var14)) == null || new FileOutputStream(new File(p1, var14)) == 0) {
            // jump to target [offset 7]
        }
        new FileOutputStream(new File(p1, var14)).close();
        if (new FileOutputStream(new File(p1, var14)) == null || new FileOutputStream(new File(p1, var14)) == 0) {
            // jump to target [offset 5]
        }
        new FileOutputStream(new File(p1, var14)).close();
        return 0;
        if (new FileOutputStream(new File(p1, var14)) == null || new FileOutputStream(new File(p1, var14)) == 0) {
            // jump to target [offset 7]
        }
        new FileOutputStream(new File(p1, var14)).close();
        if (new FileOutputStream(new File(p1, var14)) == null || new FileOutputStream(new File(p1, var14)) == 0) {
            // jump to target [offset 5]
        }
        new FileOutputStream(new File(p1, var14)).close();
        throw 1;
    }
}
