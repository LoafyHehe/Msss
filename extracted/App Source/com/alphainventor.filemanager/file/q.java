// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.x6.o0;
import java.io.File;
import java.util.HashMap;
import java.util.Set;

public class q extends t {

    private p$a b1;
    private Long c1;
    private String d1;

    public q(p p0, File p1, p$a p2, o0 p3) {
        super(p0, p1, p3);
        this.b1 = p2;
        return;
    }

    public q(s p0, t p1, p$a p2) {
        super(p0, p1);
        this.b1 = p2;
        return;
    }

    public static p$a q1(q p0) {
        return p0.b1;
    }

    private static Set s1(File p0, File p1, HashMap p2) {
        String var1 = p0.getAbsolutePath();
        Object var2 = p2.get(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return var2;
        boolean var7 = p1.exists();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 8]
        }
        Object var11 = p2.put(var1, Collections.EMPTY_SET);
        return Collections.EMPTY_SET;
        HashSet var13 = new HashSet();
        Scanner var14 = new Scanner(Collections.EMPTY_SET);
        boolean var15 = var14.hasNext();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 15]
        }
        String var19 = var14.nextLine();
        boolean var20 = var13.add(var19);
        var14.close();
        boolean var22 = var13.isEmpty();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        boolean var26 = Collections.EMPTY_SET.delete();
        Object var27 = p2.put(var1, var13);
        return var13;
        Object var29 = p2.put(var1, Collections.EMPTY_SET);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        var22.close();
        return Collections.EMPTY_SET;
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        var22.close();
        throw var1;
    }

    private static t$b u1(o0 p0, File p1, String p2, String p3, Boolean p4, Boolean p5, HashMap p6, HashMap p7) {
        boolean var1 = p1.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        String var5 = p1.getAbsolutePath();
        String var6 = var5.getParent();
        if (p6 == null || p6 == 0) {
            // jump to target [offset 15]
        }
        boolean var10 = p6.containsKey(var6);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 9]
        }
        Object var14 = p6.get(var6);
        return var14;
        File var16 = new File(var6);
        boolean var17 = p2.equals(var6);
        Set var18 = r.G();
        boolean var19 = h1.A(var6);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 8]
        }
        Object var23 = p6.put(var6, t$b.X);
        return t$b.X;
        if (p4 != null && p4 != 0) {
            // jump to target [offset 15]
        }
        File var28 = new File(var6, ".nomedia");
        boolean var29 = var28.exists();
        Boolean var30 = Boolean.valueOf(var29);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 14]
        }
        boolean var34 = var30.booleanValue();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 8]
        }
        Object var38 = p6.put(var6, t$b.n0);
        return t$b.n0;
        if (p5 == null || p5 == 0) {
            // jump to target [offset 8]
        }
        boolean var43 = p5.booleanValue();
        if (var43 == null || var43 == 0) {
            // jump to target [offset 14]
        }
        boolean var47 = q.x1(t$b.n0, var16, p7);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 8]
        }
        Object var51 = p6.put(var6, t$b.Y);
        return t$b.Y;
        boolean var53 = var18.contains(p3);
        if (var53 == null || var53 == 0) {
            // jump to target [offset 8]
        }
        Object var57 = p6.put(var6, t$b.p0);
        return t$b.p0;
        if (var17 != null && var17 != 0) {
            // jump to target [offset 34]
        }
        File var62 = var16.getParentFile();
        if (var62 == null || var62 == 0) {
            // jump to target [offset 28]
        }
        String var66 = var62.getAbsolutePath();
        Object var67 = p6.get(var66);
        if (var67 == null || var67 == 0) {
            // jump to target [offset 16]
        }
        if (var67 == t$b.q) {
            // jump to target [offset 8]
        }
        Object var74 = p6.put(var6, t$b.q0);
        return t$b.q0;
        Object var76 = p6.put(var6, t$b.q0);
        return t$b.q0;
        boolean var78 = var6.equals(File.separator);
        if (var78 == null || var78 == 0) {
            // jump to target [offset 8]
        }
        Object var82 = p6.put(var6, t$b.q);
        return t$b.q;
        String[] var84 = h1.Y(var6);
        if (0 >= p5) {
            // jump to target [offset 151]
        }
        String var88 = h1.R(File.separator, var84[0]);
        int var89 = var88.length();
        int var90 = p2.length();
        if (var89 > var90) {
            // jump to target [offset 4]
        }
        int var94 = p2.length();
        String var95 = var88.substring(var94);
        if (p6 == null || p6 == 0) {
            // jump to target [offset 24]
        }
        boolean var99 = p6.containsKey(var88);
        if (var99 == null || var99 == 0) {
            // jump to target [offset 18]
        }
        Object var103 = p6.get(var88);
        if (var103 == t$b.q) {
            // jump to target [offset 103]
        }
        Object var107 = p6.put(var6, t$b.q0);
        return t$b.q0;
        boolean var109 = var6.equals(var88);
        if (var109 == null || var109 == 0) {
            // jump to target [offset 8]
        }
        Object var113 = p6.put(var6, t$b.q);
        return t$b.q;
        File var115 = new File(var88);
        File var116 = new File(var88, ".nomedia");
        boolean var117 = h1.A(var88);
        if (var117 == null || var117 == 0) {
            // jump to target [offset 13]
        }
        // ... (36 additional opcodes)
    }

    public static t$b v1(q p0, r$e p1, Boolean p2, HashMap p3, HashMap p4) {
        String var1 = p1.c.v();
        String var2 = p1.a.e();
        boolean var3 = p1.c.isHidden();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 5]
        }
        return t$b.X;
        boolean var8 = h1.I(var2, var1);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 69]
        }
        boolean var12 = h1.I("/sdcard", var1);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 9]
        }
        String var16 = h1.y("/sdcard", var1);
        boolean var17 = h1.I(var16, var1);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 9]
        }
        String var21 = h1.y(var16, var1);
        b var22 = c.h();
        b var23 = var22.f();
        b var24 = var23.d("Invalid Hidden Media Path problem!");
        StringBuilder var25 = new StringBuilder();
        StringBuilder var26 = var25.append(var1);
        StringBuilder var27 = var25.append(":");
        StringBuilder var28 = var25.append(var16);
        String var29 = var25.toString();
        b var30 = var24.g(var29);
        var30.h();
        String var32 = h1.y(var16, var1);
        boolean var33 = h1.I("/Android/data", var32);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 25]
        }
        boolean var37 = r.S(var32);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 16]
        }
        boolean var41 = p1.d.booleanValue();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 5]
        }
        return t$b.n0;
        return t$b.q;
        return t$b.o0;
        g var48 = g.h();
        String var49 = var48.f(t$b.o0);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 11]
        }
        t$b var53 = g.c(var49);
        if (var53 == t$b.q) {
            // jump to target [offset 3]
        }
        return var53;
        File var58 = p1.c.w0();
        t$b var59 = q.u1(p1.a, var58, var16, var32, p1.d, p2, p3, p4);
        return var59;
        b var61 = c.h();
        b var62 = var61.d("IsHidenMedia Path problem!");
        StringBuilder var63 = new StringBuilder();
        StringBuilder var64 = var63.append(var1);
        StringBuilder var65 = var63.append(":");
        StringBuilder var66 = var63.append(var16);
        String var67 = var63.toString();
        b var68 = var62.g(var67);
        var68.h();
        return t$b.q;
    }

    private static boolean x1(o0 p0, File p1, HashMap p2) {
        g var1 = g.h();
        String var2 = p1.getAbsolutePath();
        String var3 = var1.e(p0, 0, var2);
        boolean var4 = "S".equals(var3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        File var9 = p1.getParentFile();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        File var14 = new File(0, ".hidden");
        Set var15 = q.s1(0, var14, p2);
        String var16 = p1.getName();
        boolean var17 = var15.contains(var16);
        return var17;
    }

    public void X0(boolean p0) {
        int var1 = this.O();
        if (var1 == -1) {
            // jump to target [offset 11]
        }
        int var5 = this.O();
        if (var5 != -3) {
            // jump to target [offset 3]
        }
        return;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        q$a var13 = new q$a(this);
        String[] var14 = this.w0.list(var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        this.U(-1);
        return;
    }

    public boolean equals(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if ((p0 instanceof q) != null && (p0 instanceof q) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        File var9 = this.w0();
        String var10 = var9.getAbsolutePath();
        File var11 = p0.w0();
        String var12 = var11.getAbsolutePath();
        boolean var13 = var10.equals(var12);
        return var13;
    }

    public long j() {
        if (this.c1 == null || this.c1 == 0) {
            // jump to target [offset 7]
        }
        long var4 = this.c1.longValue();
        return var4;
        long var6 = super.j();
        return var6;
    }

    public String r1() {
        o0 var1 = this.s0();
        String var2 = this.v();
        String var3 = e0.Z(var1, var2);
        return var3;
    }

    public p$a t1() {
        return this.b1;
    }

    public String w1() {
        return this.d1;
    }

    public void y1(long p0) {
        Long var1 = Long.valueOf(p0, r2);
        this.c1 = var1;
        return;
    }

    public void z1(String p0) {
        this.d1 = p0;
        return;
    }
}
