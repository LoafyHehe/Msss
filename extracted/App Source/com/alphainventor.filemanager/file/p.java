// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.h;
import ax.q7.c;
import ax.x6.a0;
import ax.x6.c0;
import ax.x6.k0;
import ax.x6.o0;
import java.io.File;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class p extends s {

    private static final Logger C;
    static SimpleDateFormat D;
    private static final Map E;
    private c0 A;
    private HashSet B;

    static {
        Logger var1 = Logger.getLogger("FileManager.LibraryFileHelper");
        p.C = var1;
        SimpleDateFormat var2 = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        p.D = var2;
        HashMap var3 = new HashMap();
        p.E = var3;
        p$a var4 = new p$a(c0.n0);
        Object var5 = var3.put(c0.n0, var4);
        p$a var6 = new p$a(c0.Z);
        Object var7 = var3.put(c0.Z, var6);
        p$a var8 = new p$a(c0.X);
        Object var9 = var3.put(c0.X, var8);
        p$a var10 = new p$a(c0.p0);
        Object var11 = var3.put(c0.p0, var10);
        p$a var12 = new p$a(c0.w0);
        Object var13 = var3.put(c0.w0, var12);
        p$a var14 = new p$a(c0.x0);
        Object var15 = var3.put(c0.x0, var14);
        p$a var16 = new p$a(c0.z0);
        Object var17 = var3.put(c0.z0, var16);
        p$a var18 = new p$a(c0.D0);
        Object var19 = var3.put(c0.D0, var18);
        return;
    }

    public p() {
        super();
        return;
    }

    public static void Z1(i p0, j p1) {
        String var1 = p0.y();
        j var2 = p0.A(var1);
        b var3 = b.k();
        List var4 = var3.g(var2);
        if (var4 != null) {
            ArrayList var5 = new ArrayList(var4);
            boolean var6 = var5.remove(p1);
            if (var6) {
                b var7 = b.k();
                var7.m(var2, var5);
            }
        }
        return;
    }

    private void a2(j p0) {
        if (this.B != null) {
            Iterator var1 = this.B.iterator();
            boolean var2 = var1.hasNext();
            if (var2) {
                Object var3 = var1.next();
                if (var3 == null) { continue; }
                String var4 = var3.v();
                String var5 = p0.v();
                boolean var6 = var4.equals(var5);
                if (!var6) { continue; }
                var1.remove();
                continue;
            }
        }
        return;
    }

    private j d2(j p0) {
        c0 var1 = this.c2();
        Object var2 = p.E.get(var1);
        String var3 = p0.w1();
        o0 var4 = p0.s0();
        if (var3 != null) {
            File var5 = p0.w0();
            File var6 = new File(var5, var3);
            boolean var7 = var6.exists();
            if (var7) {
                q var8 = new q(this, var6, var2, var4);
                return var8;
            }
        }
        p.C.fine("WARN : GetFirstFileInfoFromDirectory ListFiles");
        j var9 = this.j2(p0);
        return var9;
    }

    private q e2(String p0) {
        String var1 = this.y();
        j var2 = this.A(var1);
        b var3 = b.k();
        List var4 = var3.g(var2);
        if (var4 != null) {
            Iterator var5 = var4.iterator();
            boolean var6 = var5.hasNext();
            if (var6) {
                Object var7 = var5.next();
                String var8 = var7.v();
                boolean var9 = var8.equals(p0);
                if (!var9) { continue; }
                return var7;
            }
        }
        return null;
    }

    private j f2(j p0) {
        Object var1 = p.E.get(c0.n0);
        File var2 = p0.w0();
        File[] var3 = var2.listFiles(var1);
        if (var3.length > 0) {
            o0 var4 = p0.s0();
            q var5 = new q(this, var3[0], var1, var4);
            return var5;
        }
        return null;
    }

    public static String g2(ax.l6.i p0) {
        if (p0 == ax.l6.i.I0) {
            File var1 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC);
        } else {
            if (p0 == ax.l6.i.J0) {
                File var2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES);
            } else {
                if (p0 == ax.l6.i.H0) {
                    File var3 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                } else {
                    if (p0 == ax.l6.i.K0) {
                        boolean var4 = t.G0();
                        if (var4) {
                            File var5 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
                        } else {
                            File var6 = n.y();
                            File var7 = new File(var6, "Documents");
                            File var8 = Environment.getExternalStorageDirectory();
                            b var9 = c.h();
                            b var10 = var9.d("UNKNOWN LIBRARY LOCATION!!!!!!");
                            String var11 = p0.A();
                            b var12 = var10.g(var11);
                            var12.h();
                        }
                    }
                }
            }
        }
        boolean var13 = var8.exists();
        if (!var13) {
            boolean var14 = var8.mkdirs();
        }
        String var15 = var8.getAbsolutePath();
        return var15;
    }

    private void h2(String p0) {
        q var1 = this.e2(p0);
        if (var1 != null) {
            var1.U(-3);
        }
        return;
    }

    private boolean i2(j p0) {
        if (this.B == null) {
            return false;
        }
        Iterator var1 = this.B.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            String var4 = p0.v();
            String var5 = var3.v();
            boolean var6 = var4.equals(var5);
            if (!var6) { continue; }
            var1.remove();
            continue;
        } else {
            return false;
        }
        throw var7;
    }

    public j A(String p0) {
        File var1 = new File(p0);
        c0 var2 = this.c2();
        Object var3 = p.E.get(var2);
        q var4 = new q(this, var1, var3, null);
        return var4;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (p0 != null) {
            boolean var1 = e0.N(p0);
            if (var1) {
                q var2 = this.e2(p1);
                if (var2 == null) {
                    j var3 = this.A(p1);
                }
                j var4 = this.b2(var3);
                if (var4 != null) {
                    String var5 = var4.v();
                    InputStream var6 = super.B(p0, var5, p2);
                    return var6;
                }
                InputStream var7 = b.n();
                return var7;
            }
        }
        InputStream var8 = super.B(p0, p1, p2);
        return var8;
    }

    public t C0(File p0, o0 p1, boolean p2) {
        if (p2) {
            t var1 = new t(this, p0, p1, true);
            c0 var2 = this.c2();
            Object var3 = p.E.get(var2);
            q var4 = new q(this, var1, var3);
            return var4;
        }
        c0 var5 = this.c2();
        Object var6 = p.E.get(var5);
        q var7 = new q(this, p0, var6, p1);
        return var7;
    }

    public List D(j p0, i$f p1) {
        ArrayList var1 = new ArrayList();
        boolean var2 = h1.F(p0);
        if (var2) {
            b var3 = b.k();
            boolean var4 = var3.f(p0);
            if (var4) {
                b var5 = b.k();
                List var6 = var5.g(p0);
                List var7 = this.k2(p0, var6, false);
                return var7;
            }
            Context var8 = this.p();
            r var9 = r.C(var8, null);
            Object var10 = var9.l();
            b var11 = b.k();
            List var12 = var11.g(p0);
            return var12;
            var13.printStackTrace();
            var14.printStackTrace();
        } else {
            List var15 = super.D(p0, p1);
            if (var15 != null) {
                p$a var16 = p0.t1();
                Iterator var17 = var15.iterator();
                boolean var18 = var17.hasNext();
                if (var18) {
                    Object var19 = var17.next();
                    if (var16 != null) {
                        String var20 = var19.s();
                        boolean var21 = var16.b(var20);
                        if (!var21) { continue; }
                    }
                    q var22 = new q(this, var19, var16);
                    boolean var23 = var1.add(var22);
                    continue;
                }
            }
        }
        return var1;
    }

    public int E(String p0, String p1) {
        if (p0 != null) {
            boolean var1 = e0.N(p0);
            if (var1) {
                q var2 = this.e2(p1);
                if (var2 == null) {
                    j var3 = this.A(p1);
                }
                j var4 = this.b2(var3);
                if (var4 != null) {
                    String var5 = var4.v();
                    int var6 = super.E(p0, var5);
                    return var6;
                }
                return 0;
            }
        }
        int var7 = super.E(p0, p1);
        return var7;
    }

    public String F(j p0) {
        ax.l6.i var1 = this.u();
        boolean var2 = ax.l6.i.g0(var1);
        if (!var2) {
            boolean var3 = t.u1();
            if (var3) {
                c0 var4 = p0.x();
                if (c0.v0 == var4) {
                } else {
                    String var5 = p0.r();
                    boolean var6 = "epub".equals(var5);
                    if (var6) {
                    } else {
                        return null;
                    }
                }
            }
        }
        boolean var7 = p0.isDirectory();
        if (var7) {
            String var8 = e0.Y(p0);
            return var8;
        }
        String var9 = e0.b0(p0);
        return var9;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, ax.c7.i p8) {
        super.K(p0, p1, p2, p3, r5, p4, p5, p6, p7, p8);
        String var1 = p0.K();
        this.h2(var1);
        return;
    }

    public void L(j p0, j p1, c p2, ax.c7.i p3) {
        super.L(p0, p1, p2, p3);
        return;
    }

    public void L0(j p0, List p1, boolean p2, String p3, boolean p4, h p5) {
        List var1 = e0.k(p1, p3, p4, true);
        if (var1 == null) {
            return;
        }
        if ((p0 instanceof q)) {
            p$a var2 = p0.t1();
            if (var2 == null) { break; }
            Iterator var3 = var1.iterator();
            boolean var4 = var3.hasNext();
            if (!var4) { break; }
            Object var5 = var3.next();
            String var6 = var5.s();
            boolean var7 = var2.b(var6);
            if (var7) { continue; }
            var3.remove();
            continue;
        }
        b.f();
        p5.c0(var1, p2);
        return;
    }

    public void M(j p0, j p1, c p2, ax.c7.i p3) {
        super.M(p0, p1, p2, p3);
        boolean var1 = this.X1(p0);
        if (var1) {
            String var2 = this.y();
            j var3 = this.A(var2);
            b var4 = b.k();
            List var5 = var4.g(var3);
            if (var5 != null) {
                boolean var6 = var5.contains(p0);
                if (var6) {
                    ArrayList var7 = new ArrayList(var5);
                    boolean var8 = var7.remove(p0);
                    boolean var9 = this.i2(p0);
                    boolean var10 = d0.n2(p1);
                    if (!var10) {
                        String var11 = p1.v();
                        j var12 = this.A(var11);
                        boolean var13 = var7.add(var12);
                        if (var9) {
                            String var14 = p0.K();
                            String var15 = p1.K();
                            boolean var16 = var14.equals(var15);
                            if (var16) {
                                this.Y1(var12);
                            }
                        }
                    }
                    b var17 = b.k();
                    var17.m(var3, var7);
                }
            }
        }
        String var18 = p0.K();
        String var19 = p1.K();
        boolean var20 = var18.equals(var19);
        if (!var20) {
            String var21 = p0.K();
            this.h2(var21);
            String var22 = p1.K();
            this.h2(var22);
        }
        return;
    }

    public boolean N(j p0) {
        boolean var1 = super.N(p0);
        if (var1) {
            this.Y1(p0);
        }
        return var1;
    }

    public void Q(j p0) {
        boolean var1 = p0.isDirectory();
        if (var1) {
            List var2 = this.e0(p0);
            int var3 = var2.size();
            if (var3 == 0) {
                p.Z1(this, p0);
                this.a2(p0);
            }
            if (!(p0 instanceof t)) { break; }
            String var4 = p0.v();
            o0 var5 = p0.s0();
            String var6 = var5.e();
            boolean var7 = var4.equals(var6);
            if (!var7) { break; }
            return;
        }
        String var8 = p0.K();
        this.h2(var8);
        super.Q(p0);
        return;
    }

    public boolean X1(j p0) {
        boolean var1 = p0.isDirectory();
        return var1;
    }

    public void Y1(j p0) {
        String var1 = p0.K();
        if (var1 != null) {
            ax.l6.i var2 = this.u();
            String var3 = p.g2(var2);
            boolean var4 = var1.equals(var3);
            if (var4) {
                if (this.B == null) {
                    HashSet var5 = new HashSet();
                    this.B = var5;
                } else {
                    boolean var7 = i.k(this.B, p0);
                    if (!var7) {
                        String var8 = p0.v();
                        j var9 = this.A(var8);
                        boolean var10 = this.B.add(var9);
                    }
                    return;
                }
            }
        }
        throw var6;
    }

    public j b2(j p0) {
        File var1 = p0.w0();
        File var2 = new File(var1, ".folderimage");
        boolean var3 = var2.exists();
        if (var3) {
            boolean var4 = var2.isDirectory();
            if (!var4) {
                Object var5 = p.E.get(c0.n0);
                o0 var6 = p0.s0();
                q var7 = new q(this, var2, var5, var6);
                return var7;
            }
        }
        j var8 = this.d2(p0);
        ax.l6.i var9 = this.u();
        if (var9 == ax.l6.i.I0) {
            if (var8 != null) {
                String var10 = var8.v();
                InputStream var11 = this.N0(var10);
                if (var11 == null) {
                    j var12 = this.f2(p0);
                    return var12;
                }
                var11.close();
            }
        }
        return var8;
    }

    public c0 c2() {
        if (this.A == null) {
            ax.l6.i var1 = this.u();
            c0 var2 = d0.j(var1);
            this.A = var2;
        }
        return var2;
    }

    public j j2(q p0) {
        List var1 = this.e0(p0);
        if (var1 != null) {
            Iterator var2 = var1.iterator();
            boolean var3 = var2.hasNext();
            if (var3) {
                Object var4 = var2.next();
                boolean var5 = var4.isHidden();
                if (var5) {
                    continue;
                }
                if (0 == 0) {
                    long var6 = var4.j();
                    continue;
                }
                long var7 = var4.j();
                if (r9 <= 0) { continue; }
                continue;
            }
            int var8 = var1.size();
            p0.U(var8);
        } else {
        }
        if (0 != 0) {
            String var9 = 0.s();
            p0.z1(var9);
            p0.y1(0L, r3);
            return null;
        }
        return null;
    }

    public List k2(j p0, List p1, boolean p2) {
        if (p1 == null) {
            return null;
        }
        boolean var1 = h1.F(p0);
        if (var1) {
            if (this.B != null) {
                ArrayList var2 = new ArrayList(p1);
                Iterator var3 = this.B.iterator();
                boolean var4 = var3.hasNext();
                if (var4) {
                    Object var5 = var3.next();
                    boolean var6 = var5.h();
                    if (!var6) { continue; }
                    boolean var7 = i.k(p1, var5);
                    if (var7) { continue; }
                    boolean var8 = var2.add(var5);
                    continue;
                }
                if (0 != 0) {
                    b var9 = b.k();
                    var9.m(p0, var2);
                }
            }
        }
        if (p2) {
            Iterator var10 = var2.iterator();
            boolean var11 = var10.hasNext();
            if (var11) {
                Object var12 = var10.next();
                boolean var13 = var12.h0();
                if (!var13) { continue; }
                j var14 = this.j2(var12);
                continue;
            }
        }
        return var2;
    }
}
