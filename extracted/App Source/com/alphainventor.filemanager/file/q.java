// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var2 != null) {
            return var2;
        }
        boolean var3 = p1.exists();
        if (!var3) {
            Object var4 = p2.put(var1, Collections.EMPTY_SET);
            return Collections.EMPTY_SET;
        }
        HashSet var5 = new HashSet();
        Scanner var6 = new Scanner(p1);
        boolean var7 = var6.hasNext();
        if (var7) {
            String var8 = var6.nextLine();
            boolean var9 = var5.add(var8);
            continue;
        } else {
            var6.close();
            boolean var11 = var5.isEmpty();
            if (var11) {
                boolean var12 = p1.delete();
            }
            Object var13 = p2.put(var1, var5);
            return var5;
        }
        Object var15 = p2.put(var10, Collections.EMPTY_SET);
        if (var6 != null) {
            var6.close();
        }
        return Collections.EMPTY_SET;
        if (var6 != null) {
            var6.close();
        }
        throw var10;
    }

    private static t$b u1(o0 p0, File p1, String p2, String p3, Boolean p4, Boolean p5, HashMap p6, HashMap p7) {
        boolean var1 = p1.isDirectory();
        if (var1) {
            String var2 = p1.getAbsolutePath();
        } else {
            String var3 = p1.getParent();
        }
        if (p6 != null) {
            boolean var4 = p6.containsKey(var3);
            if (var4) {
                Object var5 = p6.get(var3);
                return var5;
            }
        }
        File var6 = new File(var3);
        boolean var7 = p2.equals(var3);
        Set var8 = r.G();
        boolean var9 = h1.A(var3);
        if (var9) {
            Object var10 = p6.put(var3, t$b.X);
            return t$b.X;
        }
        if (p4 == null) {
            File var11 = new File(var3, ".nomedia");
            boolean var12 = var11.exists();
            Boolean var13 = Boolean.valueOf(var12);
        }
        if (!var7) {
            boolean var14 = var13.booleanValue();
            if (var14) {
                Object var15 = p6.put(var3, t$b.n0);
                return t$b.n0;
            }
        }
        if (p5 != null) {
            boolean var16 = p5.booleanValue();
            if (!var16) { break; }
        }
        boolean var17 = q.x1(p0, var6, p7);
        if (var17) {
            Object var18 = p6.put(var3, t$b.Y);
            return t$b.Y;
        }
        boolean var19 = var8.contains(p3);
        if (var19) {
            Object var20 = p6.put(var3, t$b.p0);
            return t$b.p0;
        }
        if (!var7) {
            File var21 = var6.getParentFile();
            if (var21 != null) {
                String var22 = var21.getAbsolutePath();
                Object var23 = p6.get(var22);
                if (var23 != null) {
                    if (var23 != t$b.q) {
                        Object var24 = p6.put(var3, t$b.q0);
                        return t$b.q0;
                    }
                    Object var25 = p6.put(var3, t$b.q);
                    return t$b.q;
                }
            }
        }
        boolean var26 = var3.equals(File.separator);
        if (var26) {
            Object var27 = p6.put(var3, t$b.q);
            return t$b.q;
        }
        String[] var28 = h1.Y(var3);
        if (0 < var28.length) {
            String var29 = h1.R(File.separator, var28[0]);
            int var30 = var29.length();
            int var31 = p2.length();
            if (var30 <= var31) {
            } else {
                int var32 = p2.length();
                String var33 = var29.substring(var32);
                if (p6 != null) {
                    boolean var34 = p6.containsKey(var29);
                    if (var34) {
                        Object var35 = p6.get(var29);
                        if (var35 == t$b.q) { break; }
                        Object var36 = p6.put(var3, t$b.q0);
                        return t$b.q0;
                    }
                }
                boolean var37 = var3.equals(var29);
                if (var37) {
                    Object var38 = p6.put(var3, t$b.q);
                    return t$b.q;
                }
                File var39 = new File(var29);
                File var40 = new File(var29, ".nomedia");
                boolean var41 = h1.A(var29);
                if (var41) {
                    Object var42 = p6.put(var29, t$b.X);
                    Object var43 = p6.put(var3, t$b.q0);
                    return t$b.q0;
                }
                boolean var44 = var40.exists();
                if (var44) {
                    Object var45 = p6.put(var29, t$b.n0);
                    Object var46 = p6.put(var3, t$b.q0);
                    return t$b.q0;
                }
                boolean var47 = var8.contains(var33);
                if (var47) {
                    Object var48 = p6.put(var29, t$b.p0);
                    Object var49 = p6.put(var3, t$b.q0);
                    return t$b.q0;
                }
                boolean var50 = q.x1(p0, var39, p7);
                if (var50) {
                    Object var51 = p6.put(var29, t$b.Y);
                    Object var52 = p6.put(var3, t$b.q0);
                    return t$b.q0;
                }
                Object var53 = p6.put(var29, t$b.q);
            }
            continue;
        }
        Object var54 = p6.put(var3, t$b.q);
        return t$b.q;
    }

    public static t$b v1(q p0, r$e p1, Boolean p2, HashMap p3, HashMap p4) {
        String var1 = p1.c.v();
        String var2 = p1.a.e();
        boolean var3 = p1.c.isHidden();
        if (var3) {
            return t$b.X;
        }
        boolean var4 = h1.I(var2, var1);
        if (!var4) {
            boolean var5 = h1.I("/sdcard", var1);
            if (var5) {
                String var6 = h1.y("/sdcard", var1);
            } else {
                boolean var7 = h1.I("/storage/emulated/0", var1);
                if (var7) {
                    String var8 = h1.y("/storage/emulated/0", var1);
                } else {
                    b var9 = c.h();
                    b var10 = var9.f();
                    b var11 = var10.d("Invalid Hidden Media Path problem!");
                    StringBuilder var12 = new StringBuilder();
                    var12.append(var1);
                    var12.append(":");
                    var12.append(var2);
                    String var13 = var12.toString();
                    b var14 = var11.g(var13);
                    var14.h();
                    String var15 = h1.y(var2, var1);
                }
            }
        }
        boolean var16 = h1.I("/Android/data", var15);
        if (var16) {
            boolean var17 = r.S(var15);
            if (var17) {
                boolean var18 = p1.d.booleanValue();
                if (var18) {
                    return t$b.n0;
                }
                return t$b.q;
            }
            return t$b.o0;
        }
        g var19 = g.h();
        String var20 = var19.f(p0);
        if (var20 != null) {
            t$b var21 = g.c(var20);
            if (var21 != t$b.q) {
                return var21;
            }
        }
        File var22 = p1.c.w0();
        t$b var23 = q.u1(p1.a, var22, var2, var15, p1.d, p2, p3, p4);
        return var23;
        b var24 = c.h();
        b var25 = var24.d("IsHidenMedia Path problem!");
        StringBuilder var26 = new StringBuilder();
        var26.append(var1);
        var26.append(":");
        var26.append(var2);
        String var27 = var26.toString();
        b var28 = var25.g(var27);
        var28.h();
        return t$b.q;
    }

    private static boolean x1(o0 p0, File p1, HashMap p2) {
        g var1 = g.h();
        String var2 = p1.getAbsolutePath();
        String var3 = var1.e(p0, null, var2);
        boolean var4 = "S".equals(var3);
        if (var4) {
            return true;
        }
        File var5 = p1.getParentFile();
        if (var5 == null) {
            return false;
        }
        File var6 = new File(var5, ".hidden");
        Set var7 = q.s1(var5, var6, p2);
        String var8 = p1.getName();
        boolean var9 = var7.contains(var8);
        return var9;
    }

    public void X0(boolean p0) {
        int var1 = this.O();
        if (var1 != -1) {
            int var2 = this.O();
            if (var2 == -3) {
            } else {
                return;
            }
        }
        if (p0) {
        } else {
            q$a var3 = new q$a(this);
        }
        String[] var4 = this.w0.list(var3);
        if (var4 != null) {
        }
        this.U(var4.length);
        return;
    }

    public boolean equals(Object p0) {
        if (p0 == null) {
            return false;
        }
        if (!(p0 instanceof q)) {
            return false;
        }
        File var1 = this.w0();
        String var2 = var1.getAbsolutePath();
        File var3 = p0.w0();
        String var4 = var3.getAbsolutePath();
        boolean var5 = var2.equals(var4);
        return var5;
    }

    public long j() {
        if (this.c1 != null) {
            long var1 = this.c1.longValue();
            return var1;
        }
        long var2 = super.j();
        return var2;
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
