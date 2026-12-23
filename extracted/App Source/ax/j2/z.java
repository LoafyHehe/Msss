// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import java.util.ArrayList;
import java.util.regex.Pattern;

public final class z {

    private static final ArrayList a;
    private static final Pattern b;

    static {
        new ArrayList();
        z.a = new ArrayList();
        Pattern var3 = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");
        z.b = var3;
        return;
    }

    public static boolean a(String p0, String p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = p0.hashCode();
        boolean var6 = p0.equals("audio/g711-mlaw");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        boolean var10 = var6.equals("audio/g711-alaw");
        if (var10 != null && var10 != 0) {
            // jump to target [offset 4]
        }
        boolean var14 = var10.equals("audio/mpeg");
        if (var14 != null && var14 != 0) {
            // jump to target [offset 4]
        }
        boolean var18 = var14.equals("audio/flac");
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        boolean var22 = var18.equals("audio/eac3");
        if (var22 != null && var22 != 0) {
            // jump to target [offset 3]
        }
        boolean var26 = var22.equals("audio/raw");
        if (var26 != null && var26 != 0) {
            // jump to target [offset 3]
        }
        boolean var30 = var26.equals("audio/ac3");
        if (var30 != null && var30 != 0) {
            // jump to target [offset 3]
        }
        boolean var34 = var30.equals("audio/mp4a-latm");
        if (var34 != null && var34 != 0) {
            // jump to target [offset 3]
        }
        boolean var38 = var34.equals("audio/mpeg-L2");
        if (var38 != null && var38 != 0) {
            // jump to target [offset 3]
        }
        boolean var42 = var38.equals("audio/mpeg-L1");
        if (var42 != null && var42 != 0) {
            // jump to target [offset 3]
        }
        boolean var46 = var42.equals("audio/eac3-joc");
        if (var46 != null && var46 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        z$b var55 = z.i(p1);
        if (var55 != null && var55 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var60 = var55.a();
        if (var60 == null || var60 == 0) {
            // jump to target [offset 7]
        }
        if (var60 == 16) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        return 1;
    }

    public static boolean b(String p0, String p1) {
        String var1 = z.d(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static String c(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String[] var5 = l0.B1(p0);
        if (0 >= r1) {
            // jump to target [offset 20]
        }
        String var9 = z.g(var5[idx]);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 9]
        }
        boolean var13 = z.o(var9);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        return var9;
        return 0;
    }

    public static String d(String p0, String p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 58]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        String[] var7 = l0.B1(p0);
        new StringBuilder();
        if (0 >= r2) {
            // jump to target [offset 31]
        }
        String var12 = z.g(var7[idx]);
        boolean var13 = p1.equals(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 16]
        }
        int var17 = new StringBuilder().length();
        if (var17 <= 0) {
            // jump to target [offset 7]
        }
        StringBuilder var21 = new StringBuilder().append(",");
        StringBuilder var22 = new StringBuilder().append(var7[idx]);
        int var23 = new StringBuilder().length();
        if (var23 <= 0) {
            // jump to target [offset 7]
        }
        String var27 = new StringBuilder().toString();
        return var27;
        return 0;
    }

    private static String e(String p0) {
        int var1 = z.a.size();
        if (0 >= var1) {
            // jump to target [offset 24]
        }
        Object var5 = z.a.get(0);
        boolean var6 = p0.startsWith(var5.b);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        return var5.a;
        return 0;
    }

    public static int f(String p0, String p1) {
        Class var1 = p0.getClass();
        int var2 = p0.hashCode();
        boolean var3 = p0.equals("audio/true-hd");
        if (var3 != null && var3 != 0) {
            // jump to target [offset 4]
        }
        boolean var7 = var3.equals("audio/vnd.dts.hd");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        boolean var11 = var7.equals("audio/opus");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 4]
        }
        boolean var15 = var11.equals("audio/mpeg");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 4]
        }
        boolean var19 = var15.equals("audio/eac3");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 3]
        }
        boolean var23 = var19.equals("audio/vnd.dts.uhd;profile=p2");
        if (var23 != null && var23 != 0) {
            // jump to target [offset 3]
        }
        boolean var27 = var23.equals("audio/ac4");
        if (var27 != null && var27 != 0) {
            // jump to target [offset 3]
        }
        boolean var31 = var27.equals("audio/ac3");
        if (var31 != null && var31 != 0) {
            // jump to target [offset 3]
        }
        boolean var35 = var31.equals("audio/mp4a-latm");
        if (var35 != null && var35 != 0) {
            // jump to target [offset 3]
        }
        boolean var39 = var35.equals("audio/vnd.dts");
        if (var39 != null && var39 != 0) {
            // jump to target [offset 3]
        }
        boolean var43 = var39.equals("audio/vnd.dts.hd;profile=lbr");
        if (var43 != null && var43 != 0) {
            // jump to target [offset 3]
        }
        boolean var47 = var43.equals("audio/eac3-joc");
        if (var47 != null && var47 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 14;
        return 8;
        return 20;
        return 9;
        return 6;
        return 30;
        return 17;
        return 5;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        z$b var64 = z.i(p1);
        if (var64 != null && var64 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var69 = var64.a();
        return var69;
        return 7;
        return 8;
        return 18;
    }

    public static String g(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var5 = p0.trim();
        String var6 = c.e(var5);
        boolean var7 = var6.startsWith("avc1");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 397]
        }
        boolean var11 = var6.startsWith("avc3");
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        boolean var15 = var6.startsWith("hev1");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 376]
        }
        boolean var19 = var6.startsWith("hvc1");
        if (var19 == null || var19 == 0) {
            // jump to target [offset 4]
        }
        boolean var23 = var6.startsWith("dvav");
        if (var23 != null && var23 != 0) {
            // jump to target [offset 355]
        }
        boolean var27 = var6.startsWith("dva1");
        if (var27 != null && var27 != 0) {
            // jump to target [offset 347]
        }
        boolean var31 = var6.startsWith("dvhe");
        if (var31 != null && var31 != 0) {
            // jump to target [offset 339]
        }
        boolean var35 = var6.startsWith("dvh1");
        if (var35 == null || var35 == 0) {
            // jump to target [offset 4]
        }
        boolean var39 = var6.startsWith("av01");
        if (var39 == null || var39 == 0) {
            // jump to target [offset 5]
        }
        return "video/av01";
        boolean var44 = "video/av01".startsWith("vp9");
        if (var44 != null && var44 != 0) {
            // jump to target [offset 307]
        }
        boolean var48 = "video/av01".startsWith("vp09");
        if (var48 == null || var48 == 0) {
            // jump to target [offset 4]
        }
        boolean var52 = "video/av01".startsWith("vp8");
        if (var52 != null && var52 != 0) {
            // jump to target [offset 286]
        }
        boolean var56 = "video/av01".startsWith("vp08");
        if (var56 == null || var56 == 0) {
            // jump to target [offset 4]
        }
        boolean var60 = "video/av01".startsWith("mp4a");
        if (var60 == null || var60 == 0) {
            // jump to target [offset 28]
        }
        boolean var64 = "video/av01".startsWith("mp4a.");
        if (var64 == null || var64 == 0) {
            // jump to target [offset 14]
        }
        z$b var68 = z.i("video/av01");
        if (var68 == null || var68 == 0) {
            // jump to target [offset 8]
        }
        String var72 = z.h(var68.a);
        if (var72 != null && var72 != 0) {
            // jump to target [offset 5]
        }
        return "audio/mp4a-latm";
        return var72;
        boolean var78 = "audio/mp4a-latm".startsWith("mha1");
        if (var78 == null || var78 == 0) {
            // jump to target [offset 5]
        }
        return "audio/mha1";
        boolean var83 = "audio/mha1".startsWith("mhm1");
        if (var83 == null || var83 == 0) {
            // jump to target [offset 5]
        }
        return "audio/mhm1";
        boolean var88 = "audio/mhm1".startsWith("ac-3");
        if (var88 != null && var88 != 0) {
            // jump to target [offset 209]
        }
        boolean var92 = "audio/mhm1".startsWith("dac3");
        if (var92 == null || var92 == 0) {
            // jump to target [offset 4]
        }
        boolean var96 = "audio/mhm1".startsWith("ec-3");
        if (var96 != null && var96 != 0) {
            // jump to target [offset 188]
        }
        boolean var100 = "audio/mhm1".startsWith("dec3");
        if (var100 == null || var100 == 0) {
            // jump to target [offset 4]
        }
        boolean var104 = "audio/mhm1".startsWith("ec+3");
        if (var104 == null || var104 == 0) {
            // jump to target [offset 5]
        }
        return "audio/eac3-joc";
        boolean var109 = "audio/eac3-joc".startsWith("ac-4");
        if (var109 != null && var109 != 0) {
            // jump to target [offset 156]
        }
        boolean var113 = "audio/eac3-joc".startsWith("dac4");
        if (var113 == null || var113 == 0) {
            // jump to target [offset 4]
        }
        boolean var117 = "audio/eac3-joc".startsWith("dtsc");
        if (var117 == null || var117 == 0) {
            // jump to target [offset 5]
        }
        // ... (91 additional opcodes)
    }

    public static String h(int p0) {
        if (p0 == 32) {
            // jump to target [offset 90]
        }
        if (p0 == 33) {
            // jump to target [offset 83]
        }
        if (p0 == 35) {
            // jump to target [offset 76]
        }
        if (p0 == 64) {
            // jump to target [offset 69]
        }
        if (p0 == 163) {
            // jump to target [offset 62]
        }
        if (p0 == 177) {
            // jump to target [offset 55]
        }
        if (p0 == 221) {
            // jump to target [offset 48]
        }
        if (p0 == 165) {
            // jump to target [offset 41]
        }
        if (p0 == 166) {
            // jump to target [offset 34]
        }
        return 0;
        return "audio/ac4";
        return "audio/opus";
        return "audio/vnd.dts.hd";
        return "audio/vnd.dts";
        return "image/jpeg";
        return "video/mpeg";
        return "audio/mpeg";
        return "video/mpeg2";
        return "audio/eac3";
        return "audio/ac3";
        return "audio/vorbis";
        return "video/x-vnd.on2.vp9";
        return "video/wvc1";
        return "audio/mp4a-latm";
        return "video/hevc";
        return "video/avc";
        return "video/mp4v-es";
    }

    public static z$b i(String p0) {
        Matcher var1 = z.b.matcher(p0);
        boolean var2 = var1.matches();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var7 = var1.group(1);
        Object var8 = a.e(var7);
        String var9 = var1.group(2);
        int var10 = Integer.parseInt(var8, 16);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 7]
        }
        int var14 = Integer.parseInt(var9);
        new z$b(var10, 0);
        return new z$b(var10, 0);
    }

    private static String j(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = p0.indexOf(47);
        if (var5 != -1) {
            // jump to target [offset 3]
        }
        return 0;
        String var10 = p0.substring(0, var5);
        return var10;
    }

    public static int k(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return -1;
        boolean var6 = z.o(-1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        boolean var11 = z.s(1);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        return 2;
        boolean var16 = z.r(2);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 4]
        }
        return 3;
        boolean var21 = z.q(3);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 4]
        }
        return 4;
        boolean var26 = "application/id3".equals(4);
        if (var26 != null && var26 != 0) {
            // jump to target [offset 50]
        }
        boolean var30 = "application/x-emsg".equals(4);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 42]
        }
        boolean var34 = "application/x-scte35".equals(4);
        if (var34 != null && var34 != 0) {
            // jump to target [offset 34]
        }
        boolean var38 = "application/x-icy".equals(4);
        if (var38 != null && var38 != 0) {
            // jump to target [offset 26]
        }
        boolean var42 = "application/vnd.dvb.ait".equals(4);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 3]
        }
        boolean var46 = "application/x-camera-motion".equals(4);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 4]
        }
        return 6;
        int var51 = z.l(6);
        return var51;
        return 5;
    }

    private static int l(String p0) {
        int var1 = z.a.size();
        if (0 >= var1) {
            // jump to target [offset 24]
        }
        Object var5 = z.a.get(0);
        boolean var6 = p0.equals(var5.a);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        return var5.c;
        return -1;
    }

    public static int m(String p0) {
        String var1 = z.g(p0);
        int var2 = z.k(var1);
        return var2;
    }

    public static String n(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String[] var5 = l0.B1(p0);
        if (0 >= r1) {
            // jump to target [offset 20]
        }
        String var9 = z.g(var5[idx]);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 9]
        }
        boolean var13 = z.s(var9);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        return var9;
        return 0;
    }

    public static boolean o(String p0) {
        String var1 = z.j(p0);
        boolean var2 = "audio".equals(var1);
        return var2;
    }

    public static boolean p(String p0, String p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var5 = p0.startsWith("dvhe");
        if (var5 != null && var5 != 0) {
            // jump to target [offset 92]
        }
        boolean var9 = p0.startsWith("dvh1");
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var17 = p1.startsWith("dvhe");
        if (var17 == null || var17 == 0) {
            // jump to target [offset 10]
        }
        boolean var21 = p0.startsWith("hev1");
        if (var21 != null && var21 != 0) {
            // jump to target [offset 64]
        }
        boolean var25 = p1.startsWith("dvh1");
        if (var25 == null || var25 == 0) {
            // jump to target [offset 10]
        }
        boolean var29 = p0.startsWith("hvc1");
        if (var29 != null && var29 != 0) {
            // jump to target [offset 50]
        }
        boolean var33 = p1.startsWith("dvav");
        if (var33 == null || var33 == 0) {
            // jump to target [offset 10]
        }
        boolean var37 = p0.startsWith("avc3");
        if (var37 != null && var37 != 0) {
            // jump to target [offset 34]
        }
        boolean var41 = p1.startsWith("dva1");
        if (var41 == null || var41 == 0) {
            // jump to target [offset 10]
        }
        boolean var45 = p0.startsWith("avc1");
        if (var45 != null && var45 != 0) {
            // jump to target [offset 18]
        }
        boolean var49 = p1.startsWith("dav1");
        if (var49 == null || var49 == 0) {
            // jump to target [offset 11]
        }
        boolean var53 = p0.startsWith("av01");
        if (var53 == null || var53 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        return 1;
    }

    public static boolean q(String p0) {
        String var1 = z.j(p0);
        boolean var2 = "image".equals(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 13]
        }
        boolean var6 = "application/x-image-uri".equals(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean r(String p0) {
        String var1 = z.j(p0);
        boolean var2 = "text".equals(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 101]
        }
        boolean var6 = "application/x-media3-cues".equals(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 93]
        }
        boolean var10 = "application/cea-608".equals(p0);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 85]
        }
        boolean var14 = "application/cea-708".equals(p0);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 77]
        }
        boolean var18 = "application/x-mp4-cea-608".equals(p0);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 69]
        }
        boolean var22 = "application/x-subrip".equals(p0);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 61]
        }
        boolean var26 = "application/ttml+xml".equals(p0);
        if (var26 != null && var26 != 0) {
            // jump to target [offset 53]
        }
        boolean var30 = "application/x-quicktime-tx3g".equals(p0);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 45]
        }
        boolean var34 = "application/x-mp4-vtt".equals(p0);
        if (var34 != null && var34 != 0) {
            // jump to target [offset 37]
        }
        boolean var38 = "application/x-rawcc".equals(p0);
        if (var38 != null && var38 != 0) {
            // jump to target [offset 29]
        }
        boolean var42 = "application/vobsub".equals(p0);
        if (var42 != null && var42 != 0) {
            // jump to target [offset 21]
        }
        boolean var46 = "application/pgs".equals(p0);
        if (var46 != null && var46 != 0) {
            // jump to target [offset 13]
        }
        boolean var50 = "application/dvbsubs".equals(p0);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean s(String p0) {
        String var1 = z.j(p0);
        boolean var2 = "video".equals(var1);
        return var2;
    }

    public static String t(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var5 = c.e(0);
        Class var6 = var5.getClass();
        int var7 = var5.hashCode();
        boolean var8 = var5.equals("audio/mp3");
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        boolean var12 = var5.equals("audio/mpeg-l2");
        if (var12 != null && var12 != 0) {
            // jump to target [offset 3]
        }
        boolean var16 = var5.equals("audio/mpeg-l1");
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        boolean var20 = var5.equals("audio/x-wav");
        if (var20 != null && var20 != 0) {
            // jump to target [offset 3]
        }
        boolean var24 = var5.equals("application/x-mpegurl");
        if (var24 != null && var24 != 0) {
            // jump to target [offset 3]
        }
        boolean var28 = var5.equals("audio/x-flac");
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        boolean var32 = var5.equals("video/x-mvhevc");
        if (var32 != null && var32 != 0) {
            // jump to target [offset 3]
        }
        return var5;
        return "audio/mpeg";
        return "audio/mpeg-L2";
        return "audio/mpeg-L1";
        return "audio/wav";
        return "application/x-mpegURL";
        return "audio/flac";
        return "video/mv-hevc";
    }
}
