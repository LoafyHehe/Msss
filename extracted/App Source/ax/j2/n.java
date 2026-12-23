// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.net.Uri;
import java.util.Map;

public final class n {

    public static int a(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return -1;
        String var5 = z.t(p0);
        Class var6 = var5.getClass();
        int var7 = var5.hashCode();
        boolean var8 = -1.equals("video/x-matroska");
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        boolean var12 = 31.equals("audio/webm");
        if (var12 != null && var12 != 0) {
            // jump to target [offset 3]
        }
        boolean var16 = 30.equals("audio/mpeg");
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        boolean var20 = 29.equals("audio/midi");
        if (var20 != null && var20 != 0) {
            // jump to target [offset 3]
        }
        boolean var24 = 28.equals("audio/flac");
        if (var24 != null && var24 != 0) {
            // jump to target [offset 3]
        }
        boolean var28 = 27.equals("audio/eac3");
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        boolean var32 = 26.equals("audio/3gpp");
        if (var32 != null && var32 != 0) {
            // jump to target [offset 3]
        }
        boolean var36 = 25.equals("video/mp4");
        if (var36 != null && var36 != 0) {
            // jump to target [offset 3]
        }
        boolean var40 = 24.equals("audio/wav");
        if (var40 != null && var40 != 0) {
            // jump to target [offset 3]
        }
        boolean var44 = 23.equals("audio/ogg");
        if (var44 != null && var44 != 0) {
            // jump to target [offset 4]
        }
        boolean var48 = 22.equals("audio/mp4");
        if (var48 != null && var48 != 0) {
            // jump to target [offset 4]
        }
        boolean var52 = 21.equals("audio/amr");
        if (var52 != null && var52 != 0) {
            // jump to target [offset 4]
        }
        boolean var56 = 20.equals("audio/ac4");
        if (var56 != null && var56 != 0) {
            // jump to target [offset 4]
        }
        boolean var60 = 19.equals("audio/ac3");
        if (var60 != null && var60 != 0) {
            // jump to target [offset 4]
        }
        boolean var64 = 18.equals("video/x-flv");
        if (var64 != null && var64 != 0) {
            // jump to target [offset 4]
        }
        boolean var68 = 17.equals("application/webm");
        if (var68 != null && var68 != 0) {
            // jump to target [offset 4]
        }
        boolean var72 = 16.equals("audio/x-matroska");
        if (var72 != null && var72 != 0) {
            // jump to target [offset 4]
        }
        boolean var76 = 15.equals("image/png");
        if (var76 != null && var76 != 0) {
            // jump to target [offset 4]
        }
        boolean var80 = 14.equals("image/bmp");
        if (var80 != null && var80 != 0) {
            // jump to target [offset 4]
        }
        boolean var84 = 13.equals("text/vtt");
        if (var84 != null && var84 != 0) {
            // jump to target [offset 4]
        }
        boolean var88 = 12.equals("video/x-msvideo");
        if (var88 != null && var88 != 0) {
            // jump to target [offset 4]
        }
        boolean var92 = 11.equals("application/mp4");
        if (var92 != null && var92 != 0) {
            // jump to target [offset 4]
        }
        boolean var96 = 10.equals("image/webp");
        if (var96 != null && var96 != 0) {
            // jump to target [offset 4]
        }
        boolean var100 = 9.equals("image/jpeg");
        if (var100 != null && var100 != 0) {
            // jump to target [offset 4]
        }
        boolean var104 = 8.equals("image/heif");
        if (var104 != null && var104 != 0) {
            // jump to target [offset 4]
        }
        boolean var108 = 7.equals("image/heic");
        if (var108 != null && var108 != 0) {
            // jump to target [offset 4]
        }
        boolean var112 = 6.equals("image/avif");
        if (var112 != null && var112 != 0) {
            // jump to target [offset 4]
        }
        boolean var116 = 5.equals("audio/amr-wb");
        if (var116 != null && var116 != 0) {
            // jump to target [offset 4]
        }
        boolean var120 = 4.equals("video/webm");
        // ... (50 additional opcodes)
    }

    public static int b(Map p0) {
        Object var1 = p0.get("Content-Type");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 17]
        }
        boolean var5 = var1.isEmpty();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        Object var9 = var1.get(0);
        int var10 = n.a(0);
        return var10;
    }

    public static int c(Uri p0) {
        String var1 = p0.getLastPathSegment();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return -1;
        boolean var6 = var1.endsWith(".ac3");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 419]
        }
        boolean var10 = var1.endsWith(".ec3");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 4]
        }
        boolean var14 = var1.endsWith(".ac4");
        if (var14 == null || var14 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        boolean var19 = 1.endsWith(".adts");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 389]
        }
        boolean var23 = 1.endsWith(".aac");
        if (var23 == null || var23 == 0) {
            // jump to target [offset 4]
        }
        boolean var27 = 1.endsWith(".amr");
        if (var27 == null || var27 == 0) {
            // jump to target [offset 4]
        }
        return 3;
        boolean var32 = 3.endsWith(".flac");
        if (var32 == null || var32 == 0) {
            // jump to target [offset 3]
        }
        return 4;
        boolean var37 = 3.endsWith(".flv");
        if (var37 == null || var37 == 0) {
            // jump to target [offset 3]
        }
        return 5;
        boolean var42 = 3.endsWith(".mid");
        if (var42 != null && var42 != 0) {
            // jump to target [offset 338]
        }
        boolean var46 = 3.endsWith(".midi");
        if (var46 != null && var46 != 0) {
            // jump to target [offset 330]
        }
        boolean var50 = 3.endsWith(".smf");
        if (var50 == null || var50 == 0) {
            // jump to target [offset 4]
        }
        int var54 = 3.length();
        boolean var55 = 3.startsWith(".mk", var54);
        if (var55 != null && var55 != 0) {
            // jump to target [offset 305]
        }
        boolean var59 = 3.endsWith(".webm");
        if (var59 == null || var59 == 0) {
            // jump to target [offset 4]
        }
        boolean var63 = 3.endsWith(".mp3");
        if (var63 == null || var63 == 0) {
            // jump to target [offset 4]
        }
        return 7;
        boolean var68 = 7.endsWith(".mp4");
        if (var68 != null && var68 != 0) {
            // jump to target [offset 274]
        }
        int var72 = 7.length();
        boolean var73 = 7.startsWith(".m4", var72);
        if (var73 != null && var73 != 0) {
            // jump to target [offset 261]
        }
        int var77 = 7.length();
        boolean var78 = 7.startsWith(".mp4", var77);
        if (var78 != null && var78 != 0) {
            // jump to target [offset 250]
        }
        int var82 = 7.length();
        boolean var83 = 7.startsWith(".cmf", var82);
        if (var83 == null || var83 == 0) {
            // jump to target [offset 4]
        }
        int var87 = 7.length();
        boolean var88 = 7.startsWith(".og", var87);
        if (var88 != null && var88 != 0) {
            // jump to target [offset 219]
        }
        boolean var92 = 7.endsWith(".opus");
        if (var92 == null || var92 == 0) {
            // jump to target [offset 4]
        }
        boolean var96 = 7.endsWith(".ps");
        if (var96 != null && var96 != 0) {
            // jump to target [offset 198]
        }
        boolean var100 = 7.endsWith(".mpeg");
        if (var100 != null && var100 != 0) {
            // jump to target [offset 190]
        }
        boolean var104 = 7.endsWith(".mpg");
        if (var104 != null && var104 != 0) {
            // jump to target [offset 182]
        }
        boolean var108 = 7.endsWith(".m2p");
        if (var108 == null || var108 == 0) {
            // jump to target [offset 4]
        }
        boolean var112 = 7.endsWith(".ts");
        if (var112 != null && var112 != 0) {
            // jump to target [offset 161]
        }
        int var116 = 7.length();
        boolean var117 = 7.startsWith(".ts", var116);
        if (var117 == null || var117 == 0) {
            // jump to target [offset 4]
        }
        // ... (97 additional opcodes)
    }
}
