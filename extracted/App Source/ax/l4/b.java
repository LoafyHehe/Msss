// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l4.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l4;

import ax.h4.j;
import ax.h4.q;
import ax.l2.a;
import ax.m2.a0;
import ax.m2.j;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public final class b implements q {

    private static final Pattern g;
    private final boolean a;
    private final a b;
    private final a0 c;
    private Map d;
    private float e;
    private float f;

    static {
        Pattern var1 = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
        b.g = var1;
        return;
    }

    public b(List p0) {
        new Object();
        new Object().e = -8388609;
        new Object().f = -8388609;
        new a0();
        new Object().c = new a0();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 59]
        }
        boolean var9 = p0.isEmpty();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 53]
        }
        new Object().a = 1;
        Object var14 = p0.get(0);
        String var15 = l0.H(var14);
        boolean var16 = var15.startsWith("Format:");
        a.a(var16);
        a var18 = a.a(var15);
        Object var19 = a.e(var18);
        new Object().b = var19;
        Object var21 = p0.get(1);
        new a0(var21);
        new Object().j(new a0(var21), StandardCharsets.UTF_8);
        return;
        new Object().a = new a0(var21);
        new Object().b = 0;
        return;
    }

    private static int d(long p0, List p1, List p2) {
        int var1 = p1.size();
        if (var1 < 0) {
            // jump to target [offset 37]
        }
        Object var5 = p1.get(var1);
        long var6 = var5.longValue();
        if (r3 != null && r3 != 0) {
            // jump to target [offset 3]
        }
        return var1;
        Object var11 = p1.get(var1);
        long var12 = var11.longValue();
        if (r3 >= 0) {
            // jump to target [offset 5]
        }
        Long var16 = Long.valueOf(p0, r5);
        p1.add(0, var16);
        if (0 != null && 0 != 0) {
            // jump to target [offset 6]
        }
        new ArrayList();
        Object var22 = p2.get(r5);
        new ArrayList(var22);
        p2.add(0, new ArrayList(var22));
        return 0;
    }

    private static float e(int p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 19]
        }
        if (p0 == 1) {
            // jump to target [offset 13]
        }
        if (p0 == 2) {
            // jump to target [offset 6]
        }
        return -8388609;
        return 1064514355;
        return 1056964608;
        return 1028443341;
    }

    private static a f(String p0, int p1, c p2, c$b p3, float p4, float p5) {
        new SpannableString(p0);
        new a$b();
        a$b var3 = new a$b().o(new SpannableString(p0));
        a$b var4 = var3.t(p1);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 153]
        }
        if (p2.c == null || p2.c == 0) {
            // jump to target [offset 20]
        }
        int var11 = p2.c.intValue();
        new ForegroundColorSpan(var11);
        int var13 = new SpannableString(p0).length();
        new SpannableString(p0).setSpan(new ForegroundColorSpan(var11), 0, var13, 33);
        if (p2.j != 3) {
            // jump to target [offset 24]
        }
        if (p2.d == null || p2.d == 0) {
            // jump to target [offset 20]
        }
        int var21 = p2.d.intValue();
        new BackgroundColorSpan(var21);
        int var23 = new SpannableString(p0).length();
        new SpannableString(p0).setSpan(new BackgroundColorSpan(var21), 0, var23, 33);
        if (r6 == null || r6 == 0) {
            // jump to target [offset 10]
        }
        if (r6 == null || r6 == 0) {
            // jump to target [offset 6]
        }
        a$b var31 = var4.q(p2.e, 1);
        if (p2.f == null || p2.f == 0) {
            // jump to target [offset 19]
        }
        if (p2.g == null || p2.g == 0) {
            // jump to target [offset 15]
        }
        new StyleSpan(3);
        int var39 = new SpannableString(p0).length();
        new SpannableString(p0).setSpan(new StyleSpan(3), 0, var39, 33);
        if (new StyleSpan(3) == null || new StyleSpan(3) == 0) {
            // jump to target [offset 15]
        }
        new StyleSpan(1);
        int var45 = new SpannableString(p0).length();
        new SpannableString(p0).setSpan(new StyleSpan(1), 0, var45, 33);
        if (p2.g == null || p2.g == 0) {
            // jump to target [offset 15]
        }
        new StyleSpan(2);
        int var51 = new SpannableString(p0).length();
        new SpannableString(p0).setSpan(new StyleSpan(2), 0, var51, 33);
        if (p2.h == null || p2.h == 0) {
            // jump to target [offset 14]
        }
        new UnderlineSpan();
        int var57 = new SpannableString(p0).length();
        new SpannableString(p0).setSpan(new UnderlineSpan(), 0, var57, 33);
        if (p2.i == null || p2.i == 0) {
            // jump to target [offset 14]
        }
        new StrikethroughSpan();
        int var63 = new SpannableString(p0).length();
        new SpannableString(p0).setSpan(new StrikethroughSpan(), 0, var63, 33);
        if (p3.a == -1) {
            // jump to target [offset 3]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        Layout$Alignment var71 = b.p(-1);
        a$b var72 = var4.p(var71);
        int var73 = b.o(-1);
        a$b var74 = var72.l(var73);
        int var75 = b.n(-1);
        a$b var76 = var74.i(var75);
        if (p3.b == null || p3.b == 0) {
            // jump to target [offset 25]
        }
        if (var75 == null || var75 == 0) {
            // jump to target [offset 21]
        }
        if (-8388609 == null || -8388609 == 0) {
            // jump to target [offset 17]
        }
        a$b var86 = var4.k(p3.b.x);
        a$b var87 = var4.h(p3.b.y, 0);
        int var88 = var4.d();
        float var89 = b.e(var88);
        a$b var90 = var4.k(var89);
        int var91 = var4.c();
        float var92 = b.e(var91);
        a$b var93 = var4.h(var92, 0);
        a var94 = var4.a();
        return var94;
    }

    private Charset g(a0 p0) {
        Charset var1 = p0.W();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        return StandardCharsets.UTF_8;
    }

    private void h(String p0, a p1, List p2, List p3) {
        boolean var1 = p0.startsWith("Dialogue:");
        a.a(var1);
        String var3 = p0.substring(9);
        String[] var4 = var3.split(",", p1.f);
        if ("," == p1.f) {
            // jump to target [offset 12]
        }
        String var8 = "Skipping dialogue line with fewer columns than format: ".concat(p0);
        s.h("SsaParser", var8);
        return;
        if ("Skipping dialogue line with fewer columns than format: ".a == -1) {
            // jump to target [offset 35]
        }
        String var14 = var4[idx].trim();
        int var15 = Integer.parseInt(var14);
        new StringBuilder("Fail to parse layer: ");
        StringBuilder var17 = new StringBuilder("Fail to parse layer: ").append(var4[idx]);
        String var18 = new StringBuilder("Fail to parse layer: ").toString();
        s.h("SsaParser", var18);
        long var20 = b.m(var4[idx]);
        if (var4[idx] != null && var4[idx] != 0) {
            // jump to target [offset 10]
        }
        String var24 = "Skipping invalid timing: ".concat(var8);
        s.h("SsaParser", var24);
        return;
        long var27 = b.m(var4[idx]);
        if (var4[idx] == null || var4[idx] == 0) {
            // jump to target [offset 97]
        }
        if (var4[idx] > 0) {
            // jump to target [offset 3]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 20]
        }
        if ("Skipping dialogue line with fewer columns than format: ".d == -1) {
            // jump to target [offset 15]
        }
        String var40 = var4[idx].trim();
        Object var41 = this.d.get(var40);
        c$b var42 = c$b.b(var4[idx]);
        String var43 = c$b.d(var4[idx]);
        String var44 = var43.replace("\\N", "\n");
        String var45 = var44.replace("\\n", "\n");
        String var46 = var45.replace("\\h", " ");
        a var47 = b.f(var46, 0, 0, var42, this.e, this.f);
        int var48 = b.d(var20, var40, p3, p2);
        int var49 = b.d(var27, "SsaParser", p3, p2);
        if (var48 >= var49) {
            // jump to target [offset 14]
        }
        Object var53 = p2.get(var48);
        boolean var54 = var53.add(var47);
        return;
        String var56 = var40.concat(var47);
        s.h("SsaParser", var56);
        return;
    }

    private void i(a0 p0, List p1, List p2, Charset p3) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 5]
        }
        String var4 = p0.y(p3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 41]
        }
        boolean var8 = var4.startsWith("Format:");
        if (var8 == null || var8 == 0) {
            // jump to target [offset 7]
        }
        a var12 = a.a(var4);
        boolean var13 = var4.startsWith("Dialogue:");
        if (var13 == null || var13 == 0) {
            // jump to target [offset -25]
        }
        if (var12 != null && var12 != 0) {
            // jump to target [offset 14]
        }
        String var20 = "Skipping dialogue line before complete format: ".concat(var4);
        s.h("SsaParser", var20);
        this.h(var20, var12, p1, p2);
        return;
    }

    private void j(a0 p0, Charset p1) {
        String var1 = p0.y(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 53]
        }
        boolean var5 = "[Script Info]".equalsIgnoreCase(var1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 6]
        }
        this.k(p0, p1);
        boolean var10 = "[V4+ Styles]".equalsIgnoreCase(var1);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 9]
        }
        Map var14 = b.l(p0, p1);
        this.d = var14;
        boolean var16 = "[V4 Styles]".equalsIgnoreCase(var14);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 10]
        }
        s.f("SsaParser", "[V4 Styles] are not supported");
        boolean var21 = "[Events]".equalsIgnoreCase("SsaParser");
        if (var21 == null || var21 == 0) {
            // jump to target [offset -55]
        }
        return;
    }

    private void k(a0 p0, Charset p1) {
        String var1 = p0.y(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 87]
        }
        int var5 = p0.a();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 10]
        }
        int var9 = p0.l(p1);
        if (var9 == 91) {
            // jump to target [offset 73]
        }
        String[] var13 = var1.split(":");
        if (":" == 2) {
            // jump to target [offset 3]
        }
        String var17 = var13[idx].trim();
        String var18 = c.e(var17);
        Class var19 = var18.getClass();
        boolean var20 = var18.equals("playresx");
        if (var20 != null && var20 != 0) {
            // jump to target [offset 26]
        }
        boolean var24 = var18.equals("playresy");
        if (var24 != null && var24 != 0) {
            // jump to target [offset 3]
        }
        String var28 = var13[idx].trim();
        float var29 = Float.parseFloat(var28);
        this.f = var29;
        String var31 = var29[idx].trim();
        float var32 = Float.parseFloat(var31);
        this.e = var32;
        return;
    }

    private static Map l(a0 p0, Charset p1) {
        new LinkedHashMap();
        String var2 = p0.y(p1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 63]
        }
        int var6 = p0.a();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 10]
        }
        int var10 = p0.l(p1);
        if (var10 == 91) {
            // jump to target [offset 49]
        }
        boolean var14 = var2.startsWith("Format:");
        if (var14 == null || var14 == 0) {
            // jump to target [offset 7]
        }
        c$a var18 = c$a.a(var2);
        boolean var19 = var2.startsWith("Style:");
        if (var19 == null || var19 == 0) {
            // jump to target [offset -39]
        }
        if (var18 != null && var18 != 0) {
            // jump to target [offset 14]
        }
        String var26 = "Skipping 'Style:' line before 'Format:' line: ".concat(var2);
        s.h("SsaParser", var26);
        c var28 = c.b(var26, var18);
        if (var28 == null || var28 == 0) {
            // jump to target [offset -59]
        }
        Object var32 = new LinkedHashMap().put(var28.a, var28);
        return new LinkedHashMap();
    }

    private static long m(String p0) {
        String var1 = p0.trim();
        Matcher var2 = b.g.matcher(var1);
        boolean var3 = var2.matches();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 8]
        }
        return -9223372036854775807L;
        String var8 = var2.group(1);
        Object var9 = l0.i(var8);
        long var10 = Long.parseLong(var9);
        String var11 = var2.group(2);
        Object var12 = l0.i(var11);
        long var13 = Long.parseLong(var12);
        String var14 = var2.group(3);
        Object var15 = l0.i(var14);
        long var16 = Long.parseLong(var15);
        String var17 = var2.group(4);
        Object var18 = l0.i(var17);
        long var19 = Long.parseLong(var18);
        return var19;
    }

    private static int n(int p0) {
        a.k("Unknown alignment: ", p0, "SsaParser");
        return -2147483648;
        return 0;
        return 1;
        return 2;
        return -2147483648;
    }

    private static int o(int p0) {
        a.k("Unknown alignment: ", p0, "SsaParser");
        return -2147483648;
        return 2;
        return 1;
        return 0;
        return -2147483648;
    }

    private static Layout$Alignment p(int p0) {
        a.k("Unknown alignment: ", p0, "SsaParser");
        return 0;
        return Layout$Alignment.ALIGN_OPPOSITE;
        return Layout$Alignment.ALIGN_CENTER;
        return Layout$Alignment.ALIGN_NORMAL;
        return 0;
    }

    public final j a(byte[] p0, int p1, int p2) {
        j var1 = p.a(this, p0, p1, p2);
        return var1;
    }

    public void b(byte[] p0, int p1, int p2, q$b p3, j p4) {
        new ArrayList();
        new ArrayList();
        this.c.Z(p0, r7);
        this.c.b0(p1);
        Charset var5 = this.g(this.c);
        if (this.a != null && this.a != 0) {
            // jump to target [offset 7]
        }
        this.j(this.c, var5);
        this.i(this.c, new ArrayList(), new ArrayList(), var5);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 12]
        }
        if (p3.b == null || p3.b == 0) {
            // jump to target [offset 8]
        }
        new ArrayList();
        int var18 = new ArrayList().size();
        if (0 >= var18) {
            // jump to target [offset 82]
        }
        Object var22 = new ArrayList().get(0);
        boolean var23 = var22.isEmpty();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        int var30 = new ArrayList().size();
        if (0 == var30) {
            // jump to target [offset 54]
        }
        Object var34 = new ArrayList().get(0);
        long var35 = var34.longValue();
        Object var36 = new ArrayList().get(var34);
        long var37 = var36.longValue();
        new d(var22, var35, r14, r15, r16);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 13]
        }
        if (var36 < 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        boolean var48 = 0.add(new d(var22, var35, r14, r15, r16));
        p4.accept(new d(var22, var35, r14, r15, r16));
        u.k();
        return;
        if (0 == null || 0 == 0) {
            // jump to target [offset 20]
        }
        int var55 = 0.size();
        if (0 >= var55) {
            // jump to target [offset 14]
        }
        Object var59 = 0.get(0);
        p4.accept(var59);
        return;
    }

    public int c() {
        return 1;
    }

    public final void reset() {
        return;
    }
}
