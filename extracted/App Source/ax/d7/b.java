// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import java.io.File;
import java.io.Reader;
import java.io.Writer;
import java.util.List;

public final class b {

    private static void a(String p0) {
        int var1 = p0.indexOf(10);
        if (var1 >= 0) {
            // jump to target [offset 11]
        }
        int var5 = p0.indexOf(13);
        if (var5 >= 0) {
            // jump to target [offset 3]
        }
        return;
        e.g("Invalid playlist line");
        return;
    }

    public static List b(Reader p0, File p1, x$a p2) {
        new BufferedReader(p0);
        new ArrayList();
        String var3 = new BufferedReader(p0).readLine();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 165]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 14]
        }
        boolean var10 = var3.startsWith("﻿");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 6]
        }
        String var14 = var3.substring(1);
        boolean var15 = var14.startsWith("#EXTINF:");
        if (var15 == null || var15 == 0) {
            // jump to target [offset 65]
        }
        int var19 = var14.indexOf(44);
        if (var19 < 0) {
            // jump to target [offset 55]
        }
        String var23 = var14.substring(0);
        String var24 = var14.substring(8, var19);
        double var25 = Double.parseDouble(var24);
        boolean var26 = Double.isNaN(var25, r9);
        if (var26 != null && var26 != 0) {
            // jump to target [offset 29]
        }
        boolean var30 = Double.isInfinite(var25, r9);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 23]
        }
        if (var30 >= 0) {
            // jump to target [offset 3]
        }
        long var37 = Math.round(var25, r9);
        boolean var38 = 4652007308841189376L.startsWith("#FM-CONNECTION:");
        if (var38 == null || var38 == 0) {
            // jump to target [offset 9]
        }
        String var42 = 4652007308841189376L.substring(15);
        boolean var43 = 4652007308841189376L.startsWith("#FM-MODIFIED:");
        if (var43 == null || var43 == 0) {
            // jump to target [offset 16]
        }
        String var47 = 4652007308841189376L.substring(13);
        long var48 = Long.parseLong(var47);
        boolean var49 = 4652007308841189376L.isEmpty();
        if (var49 != null && var49 != 0) {
            // jump to target [offset -43]
        }
        boolean var53 = 4652007308841189376L.startsWith("#");
        if (var53 != null && var53 != 0) {
            // jump to target [offset -51]
        }
        if (var23 != null && var23 != 0) {
            // jump to target [offset 8]
        }
        x var60 = x.a(p1, p2, 4652007308841189376L, var23, -1L, r13, var42, -1L, r16);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 5]
        }
        boolean var64 = new ArrayList().add(var60);
        return new ArrayList();
    }

    public static b$b c(Reader p0) {
        new BufferedReader(p0);
        String var2 = new BufferedReader(p0).readLine();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 88]
        }
        boolean var6 = var2.startsWith("﻿");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 6]
        }
        String var10 = var2.substring(1);
        boolean var11 = "#FM-PLAYLIST".equals(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        boolean var15 = var10.startsWith("#FM-PLAYLIST:");
        if (var15 == null || var15 == 0) {
            // jump to target [offset 19]
        }
        String var19 = var10.substring(13);
        boolean var20 = var19.isEmpty();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 4]
        }
        boolean var24 = var10.startsWith("#PLAYLIST:");
        if (var24 == null || var24 == 0) {
            // jump to target [offset 9]
        }
        String var28 = var10.substring(10);
        boolean var29 = var10.startsWith("#EXTINF:");
        if (var29 != null && var29 != 0) {
            // jump to target [offset 16]
        }
        boolean var33 = var10.isEmpty();
        if (var33 != null && var33 != 0) {
            // jump to target [offset -82]
        }
        boolean var37 = var10.startsWith("#");
        if (var37 != null && var37 != 0) {
            // jump to target [offset -90]
        }
        new b$b(var28, var19, 1, 0);
        return new b$b(var28, var19, 1, 0);
    }

    public static String d(File p0, File p1) {
        String var1 = p0.getCanonicalPath();
        String var2 = p1.getCanonicalPath();
        boolean var3 = var1.endsWith(File.separator);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 3]
        }
        String var7 = e.a(var1, File.separator);
        boolean var8 = var2.startsWith(var7);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var13 = var7.length();
        String var14 = var2.substring(var13);
        boolean var15 = var14.isEmpty();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var20 = var14.indexOf(47);
        int var21 = var14.indexOf(58);
        boolean var22 = var14.startsWith("#");
        if (var22 != null && var22 != 0) {
            // jump to target [offset 10]
        }
        if (var21 < 0) {
            // jump to target [offset 7]
        }
        if (var20 < 0) {
            // jump to target [offset 6]
        }
        if (var21 >= var20) {
            // jump to target [offset 3]
        }
        return var14;
        String var36 = "./".concat(var14);
        return var36;
    }

    private static String e(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 5]
        }
        return "";
        String var5 = "".replace(13, 32);
        String var6 = var5.replace(10, 32);
        return var6;
    }

    public static void f(Writer p0, List p1, b$b p2, File p3) {
        p0.write("#EXTM3U\n");
        if (p2 == null || p2 == 0) {
            // jump to target [offset 32]
        }
        if (p2.a == null || p2.a == 0) {
            // jump to target [offset 28]
        }
        new StringBuilder("#PLAYLIST:");
        String var9 = b.e(p2.a);
        StringBuilder var10 = new StringBuilder("#PLAYLIST:").append(var9);
        StringBuilder var11 = new StringBuilder("#PLAYLIST:").append("\n");
        String var12 = new StringBuilder("#PLAYLIST:").toString();
        p0.write(var12);
        p0.write("#FM-PLAYLIST");
        if (p2 == null || p2 == 0) {
            // jump to target [offset 36]
        }
        if (p2.b == null || p2.b == 0) {
            // jump to target [offset 32]
        }
        boolean var21 = p2.b.isEmpty();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 26]
        }
        b.a(p2.b);
        new StringBuilder(":");
        StringBuilder var27 = new StringBuilder(":").append(p2.b);
        String var28 = new StringBuilder(":").toString();
        p0.write(var28);
        p0.write("\n");
        Iterator var31 = p1.iterator();
        boolean var32 = var31.hasNext();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 202]
        }
        Object var36 = var31.next();
        String var37 = var36.f.toString();
        b.a(var37);
        i var39 = var36.f.c();
        boolean var40 = i.b0(var39);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 37]
        }
        String var44 = var36.f.f();
        if (var44 == null || var44 == 0) {
            // jump to target [offset 25]
        }
        boolean var48 = var44.startsWith("/");
        if (var48 == null || var48 == 0) {
            // jump to target [offset 17]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 21]
        }
        new File(var44);
        String var56 = b.d(p3, new File(var44));
        if (var56 == null || var56 == 0) {
            // jump to target [offset 10]
        }
        e.g("Invalid playlist path");
        return;
        b.a(var56);
        new StringBuilder("#EXTINF:");
        if (r7 >= 0) {
            // jump to target [offset 9]
        }
        String var67 = Long.toString(-1L, r4);
        String var68 = Double.toString(var67, r4);
        StringBuilder var69 = new StringBuilder("#EXTINF:").append(var68);
        StringBuilder var70 = new StringBuilder("#EXTINF:").append(",");
        String var71 = b.e(var36.b);
        StringBuilder var72 = new StringBuilder("#EXTINF:").append(var71);
        StringBuilder var73 = new StringBuilder("#EXTINF:").append("\n");
        String var74 = new StringBuilder("#EXTINF:").toString();
        "Invalid playlist path".write(var74);
        if (var36.d == null || var36.d == 0) {
            // jump to target [offset 27]
        }
        b.a(var36.d);
        new StringBuilder("#FM-CONNECTION:");
        StringBuilder var81 = new StringBuilder("#FM-CONNECTION:").append(var36.d);
        StringBuilder var82 = new StringBuilder("#FM-CONNECTION:").append("\n");
        String var83 = new StringBuilder("#FM-CONNECTION:").toString();
        "Invalid playlist path".write(var83);
        if (var83 < 0) {
            // jump to target [offset 24]
        }
        new StringBuilder("#FM-MODIFIED:");
        StringBuilder var89 = new StringBuilder("#FM-MODIFIED:").append(var36.e, r4);
        StringBuilder var90 = new StringBuilder("#FM-MODIFIED:").append("\n");
        String var91 = new StringBuilder("#FM-MODIFIED:").toString();
        "Invalid playlist path".write(var91);
        new StringBuilder();
        StringBuilder var94 = new StringBuilder().append(var56);
        StringBuilder var95 = new StringBuilder().append("\n");
        String var96 = new StringBuilder().toString();
        "Invalid playlist path".write(var96);
        return;
    }
}
