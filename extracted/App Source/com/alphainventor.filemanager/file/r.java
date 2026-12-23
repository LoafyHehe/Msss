// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.q7.o;
import ax.u6.i;
import ax.x6.o0;
import java.io.BufferedWriter;
import java.io.File;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.logging.Logger;

public class r extends o {

    private static final Logger o;
    private static HashSet p;
    private static HashSet q;
    private static HashSet r;
    private static HashSet s;
    static r t;
    static final Object u;
    private static int v;
    private HashMap h;
    private HashMap i;
    private final List j;
    private Context k;
    private boolean l;
    private boolean m;
    private boolean n;

    static {
        Logger var1 = Logger.getLogger("FileManager.LibraryScanTask");
        r.o = var1;
        HashSet var2 = new HashSet();
        r.p = var2;
        HashSet var3 = new HashSet();
        r.q = var3;
        HashSet var4 = new HashSet();
        r.r = var4;
        HashSet var5 = new HashSet();
        r.s = var5;
        boolean var6 = r.p.add("/Android/data/com.utorrent.client/files/Download");
        boolean var7 = r.p.add("/Android/data/com.bittorrent.client/files/Download");
        boolean var8 = r.p.add("/Android/data/com.android.chrome/files/Download");
        boolean var9 = r.p.add("/Android/data/org.telegram.messenger/files/Telegram");
        boolean var10 = r.q.add("mobiletmoney.txt");
        boolean var11 = r.q.add("log.txt");
        boolean var12 = r.q.add("log");
        boolean var13 = r.r.add("/Android/media/com.google.android.gm/Notifications");
        boolean var14 = r.r.add("/Android/media/com.google.android.talk/Notifications");
        boolean var15 = r.r.add("/Android/media/com.google.android.talk/Ringtones");
        boolean var16 = r.s.add("/Documents/Notebloc");
        Object var17 = new Object();
        r.u = var17;
        return;
    }

    public r(Context p0, boolean p1) {
        super(o$e.o0);
        ArrayList var1 = new ArrayList();
        List var2 = DesugarCollections.synchronizedList(var1);
        this.j = var2;
        Context var3 = p0.getApplicationContext();
        this.k = var3;
        this.m = p1;
        return;
    }

    private static void A(File p0) {
        if (p0 != null) {
            boolean var1 = p0.exists();
            if (var1) {
                boolean var2 = p0.delete();
            }
        }
        return;
    }

    public static r C(Context p0, r$d p1) {
        Context var1 = p0.getApplicationContext();
        r var2 = r.D(var1, p1, false);
        return var2;
        return null;
    }

    private static r D(Context p0, r$d p1, boolean p2) {
        if (r.t != null) {
            o$f var1 = r.t.m();
            if (var1 != o$f.Y) { break; }
        } else {
            r.o.fine("Execute scan task");
            r var3 = new r(p0, p2);
            r.t = var3;
            o var4 = var3.i(new Void[0]);
            if (p1 != null) {
                r.t.w(p1);
            }
            return r.t;
        }
        throw var2;
    }

    private boolean E(j p0) {
        String var1 = p0.s();
        String var2 = var1.toLowerCase();
        boolean var3 = r.q.contains(var2);
        if (var3) {
            return true;
        }
        return false;
    }

    private boolean F(j p0) {
        String var1 = p0.s();
        String var2 = var1.toLowerCase();
        String var3 = h1.f(var2);
        boolean var4 = "log".equals(var3);
        if (var4) {
            return true;
        }
        boolean var5 = var2.endsWith("_log.txt");
        if (!var5) {
            boolean var6 = var2.endsWith("_logs.txt");
            if (var6) {
            } else {
                boolean var7 = var2.startsWith("filelog");
                if (var7) {
                    boolean var8 = "txt".equals(var3);
                    if (var8) {
                        return true;
                    }
                }
                boolean var9 = r.q.contains(var2);
                if (var9) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public static Set G() {
        return r.r;
    }

    public static File H(Context p0, boolean p1) {
        File var1 = h.u(p0);
        if (var1 != null) {
            if (p1) {
                String var2 = var1.getAbsolutePath();
                File var3 = new File(var2, "scanfile.full");
                return var3;
            }
            String var4 = var1.getAbsolutePath();
            File var5 = new File(var4, "scanfile.fast");
            return var5;
        }
        d.u("Can not create index file");
        return null;
    }

    public static File I(Context p0) {
        File var1 = h.u(p0);
        if (var1 != null) {
            String var2 = var1.getAbsolutePath();
            File var3 = new File(var2, "scanfile_new.full");
            return var3;
        }
        d.u("Can not create index file");
        return null;
    }

    public static File J(Context p0, boolean p1) {
        File var1 = h.u(p0);
        if (var1 != null) {
            if (p1) {
                String var2 = var1.getAbsolutePath();
                File var3 = new File(var2, "scanfile_sd.full");
                return var3;
            }
            String var4 = var1.getAbsolutePath();
            File var5 = new File(var4, "scanfile_sd.fast");
            return var5;
        }
        d.u("Can not create index file");
        return null;
    }

    private void K(r$c p0, j p1, BufferedWriter p2, i p3) {
        boolean var1 = p1.o0();
        if (!var1) {
        } else {
            List var2 = this.T(p0, p1, true);
            b var3 = c.h();
            b var4 = var3.f();
            b var5 = var4.d("SCAN: listFiles OUT OF MEMORY 2");
            var5.h();
            if (0 != 0) { break; }
        }
        return;
        ArrayList var6 = new ArrayList();
        ArrayList var7 = new ArrayList();
        Iterator var8 = 0.iterator();
        boolean var9 = var8.hasNext();
        if (var9) {
            Object var10 = var8.next();
            boolean var11 = var10.isDirectory();
            if (var11) {
                String var12 = var10.s();
                boolean var13 = h1.D(var12);
                if (var13) {
                    continue;
                }
                String var14 = p1.v();
                String var15 = var10.v();
                boolean var16 = var14.equals(var15);
                if (var16) {
                    continue;
                }
                boolean var17 = var6.add(var10);
                continue;
            }
            boolean var18 = var7.add(var10);
            continue;
        }
        r$b var19 = new r$b(this);
        Collections.sort(var6, var19);
        this.e0(p0, p1, var7, p2);
        int var20 = var6.size();
        if (var20 == 0) {
            String var21 = p1.v();
            boolean var22 = h1.C(var21);
            if (!var22) {
                b var23 = l.d("INVALID LIBRARYSCAN DIR ABSOULTE PATH");
                StringBuilder var24 = new StringBuilder("dir:");
                String var25 = p1.v();
                var24.append(var25);
                String var26 = var24.toString();
                b var27 = var23.g(var26);
                var27.h();
                return;
            }
            this.z(p1, p3);
            return;
        }
        String var28 = p3.c();
        int var29 = var6.size();
        if (0 < var29) {
            Object var30 = var6.get(0);
            String var31 = var30.v();
            boolean var32 = d0.n2(var30);
            if (var32) {
                continue;
            }
            if (var28 == null) {
            } else {
                String[] var33 = var28.split(" ");
                String var34 = Uri.decode(var33[0]);
                int var35 = var31.compareTo(var34);
            }
            if (var35 == 0) {
                boolean var36 = t.i1();
                if (var36) {
                    long var37 = var30.j();
                    if (!var36) {
                        var30.m1();
                        long var38 = var30.j();
                    }
                }
                long var39 = Long.parseLong(var33[1]);
                long var40 = var30.j();
                if (var33[1] == null) {
                    StringBuilder var41 = new StringBuilder();
                    var41.append(var28);
                    var41.append("\n");
                    String var42 = var41.toString();
                    p2.write(var42);
                    this.X(p0, var34, var30, var33);
                    p3.a();
                    this.N(p0, var34, p2, p3);
                    String var43 = p3.c();
                    continue;
                }
                p3.a();
                this.K(p0, var30, p2, p3);
                String var44 = p3.c();
                continue;
            }
            if (var35 < 0) {
                this.M(p0, var30, p2);
                continue;
            }
            p3.a();
            String var45 = p3.c();
            continue;
        }
        this.z(p1, p3);
        return;
    }

    private void L(r$c p0, Stack p1, Writer p2) {
        Object var1 = p1.pop();
        String var2 = var1.v();
        boolean var3 = p0.b.contains(var2);
        if (var3) {
        } else {
            String var4 = var1.s();
            boolean var5 = d0.o2(var4);
            if (var5) {
            } else {
                if (p2 != null) {
                } else {
                }
                List var6 = this.T(p0, var1, false);
                b var7 = c.h();
                b var8 = var7.f();
                b var9 = var8.d("SCAN: listFiles OUT OF MEMORY");
                var9.h();
                ArrayList var10 = new ArrayList();
                ArrayList var11 = new ArrayList();
                if (var6 == null) {
                    this.e0(p0, var1, var11, p2);
                    return;
                }
                int var12 = var6.size();
                if (0 < var12) {
                    Object var13 = var6.get(0);
                    boolean var14 = this.Q(p0, var13);
                    if (var14) {
                        String var15 = var13.s();
                        boolean var16 = h1.D(var15);
                        if (var16) {
                        } else {
                            boolean var17 = var10.add(var13);
                            boolean var18 = var11.add(var13);
                        }
                    }
                    continue;
                }
                this.e0(p0, var1, var11, p2);
                r$a var19 = new r$a(this);
                Collections.sort(var10, var19);
                int var20 = var10.size();
                if (0 < var20) {
                    Object var21 = var10.get(0);
                    Object var22 = p1.push(var21);
                    continue;
                }
            }
        }
        return;
    }

    private void M(r$c p0, j p1, Writer p2) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p1);
        boolean var3 = var1.isEmpty();
        if (!var3) {
            this.L(p0, var1, p2);
            continue;
        }
        return;
    }

    private void N(r$c p0, String p1, BufferedWriter p2, i p3) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p1);
        boolean var3 = var1.isEmpty();
        if (!var3) {
            this.O(p0, var1, p2, p3);
            continue;
        }
        return;
    }

    private void O(r$c p0, Stack p1, BufferedWriter p2, i p3) {
        Object var1 = p1.pop();
        String var2 = p3.c();
        if (var2 != null) {
            String[] var3 = var2.split(" ");
            String var4 = Uri.decode(var3[0]);
            boolean var5 = h1.C(var4);
            if (!var5) {
                b var6 = c.q("ISCD");
                StringBuilder var7 = g.k(var4, ":");
                int var8 = var2.length();
                var7.append(var8);
                var7.append(":");
                var7.append(var2);
                String var9 = var7.toString();
                b var10 = var6.g(var9);
                var10.h();
                p3.a();
                continue;
            }
            String var11 = h1.s(var4);
            boolean var12 = var11.equals(var1);
            if (!var12) {
                if (var1 != null) { break; }
            }
            j var13 = p0.d.A(var4);
            long var14 = var13.j();
            long var15 = Long.parseLong(var3[1]);
            if (r9 == 0) {
                StringBuilder var16 = new StringBuilder();
                var16.append(var2);
                var16.append("\n");
                String var17 = var16.toString();
                p2.write(var17);
                this.X(p0, var4, var13, var3);
                p3.a();
                Object var18 = p1.push(var1);
                Object var19 = p1.push(var4);
            } else {
                p3.a();
                this.K(p0, var13, p2, p3);
                continue;
            }
            var20.printStackTrace();
            continue;
        }
        return;
    }

    private void P(r$c p0, j p1) {
        boolean var1 = p1.isDirectory();
        if (!var1) {
            StringBuilder var2 = new StringBuilder("location:");
            var2.append(p0.c);
            var2.append(",");
            String var3 = p1.v();
            var2.append(var3);
            var2.append(",");
            String var4 = p0.c.e();
            var2.append(var4);
            var2.append(",");
            boolean var5 = p1.h();
            var2.append(var5);
            String var6 = var2.toString();
            boolean var7 = p1.h();
            if (var7) {
                b var8 = c.h();
                b var9 = var8.f();
                b var10 = var9.b("SCAN ROOT IS NOT DIR");
                b var11 = var10.g(var6);
                var11.h();
            } else {
                StringBuilder var13 = new StringBuilder();
                String var14 = p0.e.getAbsolutePath();
                var13.append(var14);
                var13.append(".tmp");
                String var15 = var13.toString();
                File var16 = new File(var15);
                boolean var17 = p0.e.exists();
                if (var17) {
                    FileReader var18 = new FileReader(p0.e);
                    BufferedReader var19 = new BufferedReader(var18);
                } else {
                }
                FileWriter var20 = new FileWriter(var16);
                BufferedWriter var21 = new BufferedWriter(var20);
                if (0 != 0) {
                    String var22 = 0.readLine();
                } else {
                    boolean var24 = "6".equals(null);
                    if (!var24) {
                        if (0 != 0) {
                            0.close();
                            r.A(p0.e);
                        } else {
                            var21.write("6\n");
                            if (0 != 0) {
                                String var26 = 0.readLine();
                            }
                            i var27 = new i(null);
                            this.K(p0, p1, var21, var27);
                            if (0 != 0) {
                                0.close();
                            }
                            var21.close();
                            r.A(p0.e);
                            boolean var28 = var16.renameTo(p0.e);
                            if (0 != 0) {
                                0.close();
                            }
                            return;
                            continue;
                        }
                    }
                }
            }
        }
        if (0 != 0) {
            0.close();
        }
        if (0 != 0) {
            0.close();
        }
        throw var12;
    }

    private boolean Q(r$c p0, j p1) {
        if (!p0.h) {
            String var1 = p1.s();
            int var2 = var1.length();
            if (var2 > 4) {
                int var3 = var1.length();
                char var4 = var1.charAt((var3 + var3));
                if (var4 != 46) {
                    int var5 = var1.length();
                    char var6 = var1.charAt((var5 - 4));
                    if (var6 != 46) { break; }
                }
                return false;
            }
        }
        boolean var7 = p1.isDirectory();
        return var7;
    }

    private boolean R(Context p0) {
        File var1 = r.H(p0, true);
        File var2 = r.J(p0, true);
        boolean var3 = var1.exists();
        if (var3) {
            long var4 = var1.length();
            if (r6 > 0) {
            } else {
            }
        }
        boolean var5 = var2.exists();
        if (var5) {
            long var6 = var2.length();
            if (var2 > 0) {
            } else {
            }
        }
        j var7 = j.G();
        boolean var8 = var7.t0();
        if (var8) {
            if (0 != 0) {
                if (0 != 0) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean S(String p0) {
        boolean var1 = r.p.contains(p0);
        if (var1) {
            return true;
        }
        String var2 = h1.r(p0, 4);
        boolean var3 = r.p.contains(var2);
        return var3;
    }

    private List T(r$c p0, j p1, boolean p2) {
        boolean var1 = t.i1();
        if (var1) {
            if (p2) {
                String var2 = p1.v();
                boolean var3 = p0.a.equals(var2);
                if (!var3) {
                    boolean var4 = p0.f();
                    if (!var4) {
                        this.x(p0, false);
                    }
                    List var5 = p0.d(var2);
                    if (var5 != null) {
                        int var6 = var5.size();
                        if (var6 > 0) {
                            String var7 = p1.N();
                            boolean var8 = r.s.contains(var7);
                            if (var8) {
                            } else {
                                ArrayList var9 = new ArrayList();
                                i var10 = p0.d.u();
                                int var11 = var5.size();
                                if (0 >= var11) { break; }
                                Object var12 = var5.get(0);
                                t var13 = var10.D0(p0.c, var12);
                                boolean var14 = var9.add(var13);
                                continue;
                                return var9;
                            }
                        }
                    }
                }
            }
        }
        boolean var15 = p1.n0();
        if (!var15) {
            return null;
        }
        boolean var16 = p1.isDirectory();
        if (!var16) {
            return null;
        }
        List var17 = p0.d.f0(p1);
        if (0 != 0) {
            if (var17 != null) {
                HashSet var18 = new HashSet();
                String var19 = p1.v();
                List var20 = p0.d(var19);
                if (var20 != null) {
                    Iterator var21 = var20.iterator();
                    boolean var22 = var21.hasNext();
                    if (var22) {
                        Object var23 = var21.next();
                        boolean var24 = var18.add(var23.a);
                        continue;
                    }
                }
                ArrayList var25 = new ArrayList();
                long var26 = u0.c();
                Iterator var27 = var17.iterator();
                boolean var28 = var27.hasNext();
                if (var28) {
                    Object var29 = var27.next();
                    boolean var30 = var29.isHidden();
                    if (var30) { continue; }
                    boolean var31 = var29.isDirectory();
                    if (var31) { continue; }
                    String var32 = var29.v();
                    boolean var33 = var18.contains(var32);
                    if (var33) { continue; }
                    String var34 = var29.v();
                    boolean var35 = var29.isDirectory();
                    long var36 = var29.j();
                    long var37 = var29.j();
                    long var38 = var29.i();
                    q0 var39 = new q0(var34, var35, var36, r18, 0, var37, r21, var38, r23, 0);
                    if (var20 == null) {
                        ArrayList var40 = new ArrayList();
                        String var41 = p1.v();
                        p0.h(var41, var40);
                    }
                    boolean var42 = var40.add(var39);
                    long var43 = var29.j();
                    if (var34 >= 0) {
                        p0.a(var29);
                    }
                    if (5000 >= 196608) { continue; }
                    String var44 = var29.v();
                    i var45 = var29.G();
                    String var46 = var45.C();
                    int var47 = var29.C();
                    long var48 = var29.j();
                    d var49 = new d(var44, var46, var47, var48, false, false, false, false, false, false, 0);
                    boolean var50 = var25.add(var49);
                    int var51 = var49.a();
                    continue;
                }
                boolean var52 = var25.isEmpty();
                if (!var52) {
                    s.S1(this.k, var25, false, 5000);
                }
            }
        }
        return var17;
    }

    public static void W(Context p0) {
        File var1 = r.H(p0, false);
        r.A(var1);
        File var2 = r.H(p0, true);
        r.A(var2);
        File var3 = r.J(p0, false);
        r.A(var3);
        File var4 = r.J(p0, true);
        r.A(var4);
        File var5 = r.I(p0);
        r.A(var5);
        return;
    }

    private void X(r$c p0, String p1, t p2, String[] p3) {
        if (2 < p3.length) {
            String[] var1 = p3[2].split("/");
            if (2 == 2) {
                if (var1.length < 2) {
                    boolean var2 = "true".equalsIgnoreCase(p3[2]);
                    if (!var2) {
                        boolean var3 = "false".equalsIgnoreCase(p3[2]);
                        if (var3) {
                        } else {
                            boolean var4 = "null".equalsIgnoreCase(p3[2]);
                            if (!var4) { break; }
                        }
                    }
                    Boolean var5 = Boolean.valueOf(p3[2]);
                } else {
                    if (2 == 3) {
                        if (var1.length < 2) {
                            boolean var6 = "true".equalsIgnoreCase(p3[2]);
                            if (!var6) {
                                boolean var7 = "false".equalsIgnoreCase(p3[2]);
                                if (!var7) { break; }
                                boolean var8 = "null".equalsIgnoreCase(p3[2]);
                                continue;
                            }
                            Boolean var9 = Boolean.valueOf(p3[2]);
                            Object var10 = this.i.put(p1, var9);
                            continue;
                        }
                    }
                    i var11 = i.valueOf(var1[0]);
                    Object var12 = this.h.get(var11);
                    if (var12 == null) {
                        b var13 = l.d("NULL SCANINFO");
                        String var14 = "loc:".concat(p3[2]);
                        b var15 = var13.g(var14);
                        var15.h();
                        continue;
                    }
                    r$e var16 = new r$e();
                    Integer var17 = Integer.valueOf(var1[1]);
                    int var18 = var17.intValue();
                    var16.f = var18;
                    Long var19 = Long.valueOf(var1[2]);
                    long var20 = var19.longValue();
                    var16.e = var20;
                    Long var21 = Long.valueOf(var1[3]);
                    long var22 = var21.longValue();
                    var16.g = var22;
                    String var23 = Uri.decode(var1[4]);
                    var16.h = var23;
                    var16.b = false;
                    var16.a = p0.c;
                    var16.c = p2;
                    var16.d = null;
                    String var24 = p2.v();
                    Object var25 = var12.a.put(var24, var16);
                }
            }
            continue;
        }
        return;
    }

    private void Y(String p0, boolean p1, ArrayList p2) {
        File var1 = r.H(this.k, p1);
        r$c var2 = new r$c(o0.e, p0, var1, p1);
        StringBuilder var3 = new StringBuilder();
        var3.append(p0);
        var3.append("/Android/data");
        String var4 = var3.toString();
        boolean var5 = var2.b.add(var4);
        StringBuilder var6 = new StringBuilder();
        var6.append(p0);
        var6.append("/.localcache");
        String var7 = var6.toString();
        boolean var8 = var2.b.add(var7);
        StringBuilder var9 = new StringBuilder();
        var9.append(p0);
        var9.append("/Android/media/com.cxinventor.file.explorer/.localcache");
        String var10 = var9.toString();
        boolean var11 = var2.b.add(var10);
        j var12 = var2.d.A(var2.a);
        this.b0(var2, var12, p2);
        return;
        b.f();
        return;
    }

    private void Z(HashMap p0, List p1) {
        File var1 = r.I(this.k);
        k var2 = z.d(i.N0, 0);
        var2.n0();
        i var3 = var2.u();
        u0 var4 = new u0(var3);
        var4.a(var1, p0, p1);
        var5.printStackTrace();
        b var6 = c.h();
        b var7 = var6.d("NEWSCAN1:");
        b var8 = var7.l(var5);
        var8.h();
        var9.printStackTrace();
        r.A(var1);
        var4.a(var1, p0, p1);
        var10.printStackTrace();
        var2.k0(false);
        return;
    }

    private void a0(String p0, boolean p1, ArrayList p2) {
        File var1 = r.J(this.k, p1);
        r$c var2 = new r$c(o0.f, p0, var1, p1);
        StringBuilder var3 = new StringBuilder();
        var3.append(p0);
        var3.append("/Android/data");
        String var4 = var3.toString();
        boolean var5 = var2.b.add(var4);
        j var6 = var2.d.A(var2.a);
        this.b0(var2, var6, p2);
        return;
        b.f();
        return;
    }

    private void b0(r$c p0, j p1, ArrayList p2) {
        this.P(p0, p1);
        boolean var1 = t.K();
        if (var1) {
            if (p0.c == o0.f) {
            } else {
                this.d0(p0, p1);
                boolean var9 = t.i1();
                if (!var9) { break; }
                p0.c();
                var3.printStackTrace();
                b var10 = c.h();
                b var11 = var10.d("LST4");
                b var12 = var11.l(var3);
                StringBuilder var13 = new StringBuilder("location:");
                String var14 = p0.c.toString();
                var13.append(var14);
                String var15 = var13.toString();
                b var16 = var12.g(var15);
                var16.h();
                boolean var17 = t.i1();
                if (!var17) { break; }
                p0.c();
                var4.printStackTrace();
                b var18 = c.h();
                b var19 = var18.d("SCANSTACK!!!");
                b var20 = var19.l(var4);
                StringBuilder var21 = new StringBuilder("location:");
                String var22 = p0.c.toString();
                var21.append(var22);
                String var23 = var21.toString();
                b var24 = var20.g(var23);
                var24.h();
                boolean var25 = t.i1();
                if (!var25) { break; }
                continue;
                var5.printStackTrace();
                b var26 = c.h();
                b var27 = var26.d("LST3");
                b var28 = var27.l(var5);
                StringBuilder var29 = new StringBuilder("location:");
                String var30 = p0.c.toString();
                var29.append(var30);
                String var31 = var29.toString();
                b var32 = var28.g(var31);
                var32.h();
                boolean var33 = t.i1();
                if (!var33) { break; }
                continue;
                var6.printStackTrace();
                String var34 = var6.getMessage();
                boolean var35 = TextUtils.isEmpty(var34);
                if (var35) {
                    b var36 = c.h();
                    b var37 = var36.d("LST2:");
                    b var38 = var37.l(var6);
                    StringBuilder var39 = new StringBuilder("location:");
                    String var40 = p0.c.toString();
                    var39.append(var40);
                    String var41 = var39.toString();
                    b var42 = var38.g(var41);
                    var42.h();
                } else {
                    b var43 = c.h();
                    b var44 = var43.d("LST2-2");
                    String var45 = var6.getMessage();
                    b var46 = var44.g(var45);
                    var46.h();
                }
                boolean var47 = t.i1();
                if (!var47) { break; }
                continue;
                var7.printStackTrace();
                b var48 = c.h();
                b var49 = var48.d("LST1:");
                b var50 = var49.l(var7);
                StringBuilder var51 = new StringBuilder("location:");
                String var52 = p0.c.toString();
                var51.append(var52);
                String var53 = var51.toString();
                b var54 = var50.g(var53);
                var54.h();
                boolean var55 = t.i1();
                if (!var55) { break; }
                continue;
            }
        }
        var8.printStackTrace();
        boolean var56 = t.i1();
        if (var56) {
            continue;
        }
        r.o.severe("Retry Incremental Scan.");
        p0.b();
        r.A(p0.e);
        this.P(p0, var2);
        boolean var57 = t.i1();
        if (var57) {
            p0.c();
            var59.printStackTrace();
            b var61 = c.h();
            b var62 = var61.d("OOB2");
            b var63 = var62.l(var59);
            StringBuilder var64 = new StringBuilder("location:");
            String var65 = p0.c.toString();
            var64.append(var65);
            String var66 = var64.toString();
            b var67 = var63.g(var66);
            var67.h();
            r.o.severe("Incremental Scan Failed.");
            boolean var68 = t.i1();
            if (var68) {
                continue;
                var60.printStackTrace();
                r.o.severe("Incremental Scan Failed.");
                boolean var69 = t.i1();
                if (var69) {
                    continue;
                }
            }
        }
        boolean var70 = t.i1();
        if (var70) {
            boolean var71 = p0.g();
            if (!var71) {
                this.x(p0, true);
            }
            if (p0.g != null) {
                boolean var72 = p2.addAll(p0.g);
            } else {
                b.f();
            }
            p0.b();
        }
        return;
        boolean var73 = t.i1();
        if (var73) {
            p0.c();
        }
        throw var58;
        boolean var74 = t.i1();
        if (var74) {
            p0.c();
        }
        throw var2;
    }

    private void c0(o0 p0, r$f p1, HashMap p2, HashMap p3, HashMap p4) {
        k var1 = z.e(p0);
        var1.n0();
        String var2 = p0.e();
        j var3 = var1.A(var2);
        ArrayList var4 = new ArrayList();
        Collection var5 = p1.a.values();
        ArrayList var6 = new ArrayList(var5);
        i var7 = var1.u();
        b var8 = b.k();
        int var9 = var6.size();
        var8.a(var9);
        int var10 = var6.size();
        if (0 < var10) {
            Object var11 = var6.get(0);
            File var12 = var11.c.w0();
            t var13 = var7.C0(var12, var11.a, false);
            boolean var14 = var11.c.isDirectory();
            if (var14) {
                if (r16 != 0) {
                    var13.y1(var11.g, r13);
                    var13.z1(var11.h);
                    var13.m1();
                } else {
                    var13.U(var11.f);
                    String var17 = var11.c.K();
                    Object var18 = this.i.get(var17);
                    t$b var19 = q.v1(var13, var11, var18, p3, p4);
                    var13.b1(var19);
                    if (var11.b) {
                        String var20 = var1.F(var13);
                        if (var20 != null) {
                            d.H(this.k, var20);
                        }
                    }
                    boolean var21 = var13.isHidden();
                    if (!var21) {
                        p1.b = (p1.b + var11.e);
                        p1.c = (p1.c + var11.f);
                        o0 var22 = var13.s0();
                        boolean var23 = o0.e.equals(var22);
                        if (var23) {
                            p1.d = (p1.d + var11.e);
                        } else {
                            p1.e = (p1.e + var11.e);
                        }
                        String var24 = var11.c.v();
                        Object var25 = p2.put(var24, var13);
                    } else {
                    }
                    var13.i1();
                    boolean var26 = var13.h();
                    if (var26) {
                        boolean var27 = var4.add(var13);
                    }
                    continue;
                    b var28 = b.k();
                    var28.m(var3, var4);
                    var6.clear();
                    var1.k0(false);
                    return;
                }
            }
        }
        var16.printStackTrace();
        var1.k0(false);
        return;
        var1.k0(false);
        throw var15;
    }

    private void d0(r$c p0, j p1) {
        Iterator var1 = r.p.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            String var4 = p1.v();
            String var5 = h1.Q(var4, var3);
            j var6 = p0.d.A(var5);
            boolean var7 = var6.h();
            if (!var7) { continue; }
            this.M(p0, var6, null);
            continue;
            continue;
            var8.printStackTrace();
            b.e("whiltelist scan failed");
            continue;
        }
        return;
    }

    private void e0(r$c p0, j p1, List p2, Writer p3) {
        HashMap var1 = new HashMap();
        Iterator var2 = p2.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            String var5 = var4.s();
            c0 var6 = d0.i(var5);
            i var7 = d0.n(var6);
            if (var7 == i.K0) {
                boolean var8 = this.F(var4);
                if (var8) { continue; }
                boolean var9 = this.E(p1);
                if (var9) {
                    continue;
                }
            }
            if (var7 != null) {
                boolean var10 = var1.containsKey(var7);
                if (!var10) {
                    r$e var11 = new r$e();
                    Object var12 = var1.put(var7, var11);
                    var11.c = p1;
                    var11.a = p0.c;
                } else {
                    Object var13 = var1.get(var7);
                }
                long var14 = var4.i();
                var13.e = (var13.e + var14);
                var13.f = (var13.f + 1);
                long var15 = var4.j();
                if (var14 >= 0) { continue; }
                boolean var16 = var4.isHidden();
                if (var16) { continue; }
                var13.g = var15;
                String var17 = var4.s();
                var13.h = var17;
                continue;
                continue;
            }
            boolean var18 = ".nomedia".equals(var5);
            if (var18) {
                continue;
            }
            boolean var19 = ".hidden".equals(var5);
            if (!var19) { continue; }
            continue;
        }
        boolean var20 = t.i1();
        if (var20) {
            String var21 = p1.v();
            String var22 = h1.R(var21, ".nomedia");
            j var23 = p0.d.A(var22);
            boolean var24 = var23.o0();
            Boolean var25 = Boolean.valueOf(var24);
            String var26 = p1.v();
            String var27 = h1.R(var26, ".hidden");
            j var28 = p0.d.A(var27);
            boolean var29 = var28.o0();
            Boolean var30 = Boolean.valueOf(var29);
            var31.printStackTrace();
            b.f();
        } else {
            if (0 == 0) {
            }
            if (0 == 0) {
            }
        }
        if (Boolean.FALSE != null) {
            String var32 = p1.v();
            Object var33 = this.i.put(var32, Boolean.FALSE);
        }
        StringBuffer var34 = new StringBuffer();
        String var35 = p1.v();
        String var36 = Uri.encode(var35);
        var34.append(var36);
        var34.append(" ");
        long var37 = p1.j();
        String var38 = String.valueOf(var37, ".hidden");
        var34.append(var38);
        var34.append(" ");
        if (Boolean.FALSE == null) {
            var34.append("null");
        } else {
            String var39 = String.valueOf(Boolean.FALSE);
            var34.append(var39);
        }
        var34.append(" ");
        if (Boolean.FALSE == null) {
            var34.append("null");
        } else {
            String var40 = String.valueOf(Boolean.FALSE);
            var34.append(var40);
        }
        Set var41 = var1.keySet();
        Iterator var42 = var41.iterator();
        boolean var43 = var42.hasNext();
        if (var43) {
            Object var44 = var42.next();
            Object var45 = var1.get(var44);
            var34.append(" ");
            String var46 = var44.name();
            var34.append(var46);
            var34.append("/");
            var34.append(var45.f);
            var34.append("/");
            var34.append(var45.e, r8);
            var34.append("/");
            var34.append(var45.g, r8);
            var34.append("/");
            String var47 = Uri.encode(var45.h);
            var34.append(var47);
            var45.b = true;
            Object var48 = this.h.get(var44);
            String var49 = p1.v();
            Object var50 = var48.a.put(var49, var45);
            var45.d = Boolean.FALSE;
            continue;
        }
        var34.append("\n");
        if (p3 != null) {
            String var51 = var34.toString();
            p3.write(var51);
        }
        return;
    }

    private void x(r$c p0, boolean p1) {
        long var1 = System.currentTimeMillis();
        p0.e();
        long var2 = u0.c();
        String var3 = p0.d.V();
        i var4 = p0.d.u();
        j var5 = var4.A(var3);
        boolean var6 = var5.isDirectory();
        if (!var6) {
            boolean var7 = t.y0();
            if (var7) {
                boolean var8 = m.c();
                if (!var8) {
                } else {
                    boolean var11 = "/sdcard".equals(var3);
                    if (!var11) {
                        boolean var12 = "/storage/emulated/0".equals(var3);
                        if (!var12) {
                            b var13 = c.h();
                            b var14 = var13.f();
                            b var15 = var14.b("LIBRARY ROOT IS NOT DIRECTORY");
                            StringBuilder var16 = new StringBuilder("rootPath: ");
                            var16.append(var3);
                            var16.append(",");
                            var16.append(p0.c);
                            String var17 = var16.toString();
                            b var18 = var15.g(var17);
                            var18.h();
                            return;
                        }
                    }
                    if (p1) {
                    } else {
                    }
                    List var19 = var4.u1(var5, true, 0L, r9, 0L, r11);
                    if (var19 == null) { break; }
                    int var20 = var19.size();
                    if (0 >= var20) { break; }
                    Object var21 = var19.get(0);
                    if (!p1) {
                        String var22 = h1.s(var21.a);
                        boolean var23 = h1.C(var22);
                        if (var23) {
                            List var24 = p0.d(var22);
                            if (var24 == null) {
                                ArrayList var25 = new ArrayList();
                                p0.h(var22, var25);
                            }
                            boolean var26 = var25.add(var21);
                        }
                    }
                    if (r9 >= 0) {
                        o0 var27 = var5.s0();
                        t var28 = var4.D0(var27, var21);
                        p0.a(var28);
                    }
                    continue;
                    throw var9;
                }
            }
        }
        var10.printStackTrace();
        b.e("build media store cache");
        return;
    }

    private static void y(r p0) {
        if (p0 == r.t) {
            r.t = null;
        } else {
            return;
        }
        throw var1;
    }

    private void z(j p0, i p1) {
        String var1 = p1.c();
        if (var1 != null) {
            String[] var2 = var1.split(" ");
            String var3 = Uri.decode(var2[0]);
            boolean var4 = h1.C(var3);
            if (var4) {
                String var5 = p0.v();
                boolean var6 = h1.J(var5, var3);
                if (!var6) { break; }
            }
            p1.a();
            continue;
        }
        return;
    }

    public Boolean B(Void[] p0) {
        if (!this.m) {
            boolean var1 = this.R(this.k);
            if (var1) {
            } else {
                r.o.fine("Fast scan start");
                this.l = false;
                continue;
            }
        }
        r.o.fine("Full scan start");
        this.l = true;
        boolean var4 = m.e(this.k);
        this.n = var4;
        if (!var4) {
            return Boolean.FALSE;
        }
        boolean var5 = t.d1();
        if (var5) {
            if (r.v == 0) {
                Context var6 = this.k.getApplicationContext();
                Object var7 = var6.getSystemService("activity");
                int var8 = var7.getMemoryClass();
                r.v = var8;
                b var9 = b.k();
                var9.x(r.v);
            }
        }
        ArrayList var10 = new ArrayList();
        long var11 = System.currentTimeMillis();
        j var12 = j.G();
        String var13 = var12.P();
        j var14 = j.G();
        String var15 = var14.U();
        this.Y(var13, this.l, var10);
        StringBuilder var16 = new StringBuilder("scan time main : ");
        long var17 = System.currentTimeMillis();
        var16.append((var17 - var11), r10);
        String var18 = var16.toString();
        r.o.fine(var18);
        j var19 = j.G();
        boolean var20 = var19.t0();
        if (var20) {
            if (var15 != null) {
                boolean var21 = var15.startsWith(var13);
                if (!var21) {
                    this.a0(var15, this.l, var10);
                    StringBuilder var22 = new StringBuilder("scan time sd : ");
                    long var23 = System.currentTimeMillis();
                    var22.append((var23 - var11), var15);
                    String var24 = var22.toString();
                    r.o.fine(var24);
                }
            }
        }
        HashMap var25 = new HashMap();
        HashMap var26 = new HashMap();
        HashMap var27 = new HashMap();
        List var28 = o0.c();
        Iterator var29 = var28.iterator();
        boolean var30 = var29.hasNext();
        if (var30) {
            Object var31 = var29.next();
            boolean var32 = this.isCancelled();
            if (var32) {
                return Boolean.FALSE;
            }
            i var33 = var31.d();
            Object var34 = this.h.get(var33);
            this.c0(var31, var34, var25, var26, var27);
            var34.a.clear();
            continue;
        }
        StringBuilder var35 = new StringBuilder();
        var35.append("scan time library : ");
        long var36 = System.currentTimeMillis();
        var35.append((var36 - var11), var15);
        String var37 = var35.toString();
        r.o.fine(var37);
        this.v(new Void[0]);
        this.Z(var25, var10);
        var10.clear();
        StringBuilder var38 = new StringBuilder();
        var38.append("scan time new files : ");
        long var39 = System.currentTimeMillis();
        var38.append((var39 - var11), 0);
        String var40 = var38.toString();
        r.o.fine(var40);
        return Boolean.TRUE;
        b var41 = c.h();
        b var42 = var41.f();
        b var43 = var42.d("LibraryScan Failed");
        b var44 = var43.l(var2);
        var44.h();
        return Boolean.FALSE;
    }

    public void U(Boolean p0) {
        Iterator var1 = this.j.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            boolean var4 = p0.booleanValue();
            var3.a(var4);
            continue;
        } else {
            r.y(this);
            if (!this.l) {
                if (this.n) {
                    r var6 = r.D(this.k, null, true);
                }
            }
            return;
        }
        throw var5;
    }

    public void V(Void[] p0) {
        Iterator var1 = this.j.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            var3.b(this.h);
            continue;
        } else {
            return;
        }
        throw var4;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.B(p0);
        return var1;
    }

    public void o() {
        Iterator var1 = this.j.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            var3.a(false);
            continue;
        } else {
            r.y(this);
            return;
        }
        throw var4;
    }

    public void q(Object p0) {
        this.U(p0);
        return;
    }

    public void r() {
        HashMap var1 = new HashMap();
        this.h = var1;
        HashMap var2 = new HashMap();
        this.i = var2;
        List var3 = o0.c();
        Iterator var4 = var3.iterator();
        boolean var5 = var4.hasNext();
        if (var5) {
            Object var6 = var4.next();
            i var7 = var6.d();
            r$f var8 = new r$f();
            Object var9 = this.h.put(var7, var8);
            continue;
        }
        return;
    }

    public void s(Object[] p0) {
        this.V(p0);
        return;
    }

    public void w(r$d p0) {
        if (p0 != null) {
            boolean var1 = this.j.add(p0);
        }
        return;
    }
}
