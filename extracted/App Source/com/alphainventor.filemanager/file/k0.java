// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.k0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.eb.e;
import ax.q7.c;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.s1;
import ax.x6.v1;
import java.io.InputStream;
import java.util.List;

public class k0 extends i {

    private e h;

    public k0() {
        super();
        return;
    }

    private boolean n0(j p0, boolean p1) {
        boolean var1 = p0.h();
        if (var1) {
            return false;
        }
        String var2 = p0.K();
        e var3 = this.o0(var2);
        if (var3 != null) {
            String var4 = p0.s();
            if (p1) {
                e var5 = var3.k(var4);
            } else {
                e var9 = var3.d0(var4);
                var9.close();
                return true;
                var6.printStackTrace();
                var7.printStackTrace();
            }
            var8.printStackTrace();
        }
        return false;
    }

    private e o0(String p0) {
        boolean var1 = h1.C(p0);
        b.c(var1);
        if (this.h == null) {
            return null;
        }
        o0 var2 = this.v();
        boolean var3 = h1.E(var2, p0);
        if (var3) {
            return this.h;
        }
        String var4 = p0.substring(1);
        e var5 = this.h.C0(var4);
        return var5;
    }

    public j A(String p0) {
        v1 var1 = this.p0(p0);
        return var1;
    }

    public InputStream B(String p0, String p1, String p2) {
        boolean var1 = this.a();
        if (!var1) {
            return null;
        }
        v1 var2 = this.p0(p1);
        InputStream var3 = this.H(var2, 0L, r1);
        return var3;
        var4.printStackTrace();
        return null;
    }

    public boolean C(j p0) {
        return false;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1) {
            boolean var2 = p0.isDirectory();
            b.c(var2);
            ArrayList var3 = new ArrayList();
            String var4 = p0.v();
            e var5 = this.o0(var4);
            if (var5 != null) {
                boolean var6 = var5.isDirectory();
                if (var6) {
                    e[] var7 = var5.u0();
                    if (var7 != null) {
                        if (0 < var7.length) {
                            String var8 = var7[0].getName();
                            boolean var9 = TextUtils.isEmpty(var8);
                            if (!var9) {
                                boolean var10 = h1.B(var8);
                                if (!var10) { break; }
                                String var11 = p0.v();
                                String var12 = h1.R(var11, var8);
                                v1 var13 = new v1(this, var12, var7[0]);
                                boolean var14 = var7[0].isDirectory();
                                if (!var14) { break; }
                                String[] var15 = var7[0].list();
                                var13.U(var15.length);
                                boolean var17 = var3.add(var13);
                            } else {
                                boolean var20 = TextUtils.isEmpty(var8);
                                if (!var20) { break; }
                                b var21 = c.h();
                                b var22 = var21.f();
                                b var23 = var22.d("USB CHILD NAME 1");
                                StringBuilder var24 = new StringBuilder();
                                var24.append("name:");
                                var24.append(var8);
                                var24.append(":lfn:");
                                String var25 = var7[0].P0();
                                var24.append(var25);
                                var24.append(":short:");
                                String var26 = var7[0].q();
                                var24.append(var26);
                                String var27 = var24.toString();
                                b var28 = var23.g(var27);
                                var28.h();
                                b var29 = c.h();
                                b var30 = var29.f();
                                b var31 = var30.d("USB CHILD NAME 2");
                                StringBuilder var32 = new StringBuilder();
                                var32.append("name:");
                                var32.append(var8);
                                var32.append(":lfn:");
                                String var33 = var7[0].P0();
                                var32.append(var33);
                                var32.append(":short:");
                                String var34 = var7[0].q();
                                var32.append(var34);
                                String var35 = var32.toString();
                                b var36 = var31.g(var35);
                                var36.h();
                                continue;
                                return var3;
                                j var37 = new j("This is not directory");
                                throw var37;
                                t var38 = new t();
                                throw var38;
                                b var39 = c.h();
                                b var40 = var39.b("USB illegalargument");
                                b var41 = var40.l(var16);
                                var41.h();
                                g.m(var16);
                                return null;
                                g.m(var18);
                                return null;
                            }
                        }
                    }
                }
            }
            g var42 = new g(var19);
            throw var42;
        }
        e.n();
        return null;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        c0 var1 = p0.x();
        if (c0.n0 != var1) {
            return null;
        }
        String var2 = e0.d0(p0);
        return var2;
    }

    public void G(j p0) {
        b.g("not support delete file recursively");
        return;
    }

    public InputStream H(j p0, long p1) {
        String var1 = p0.v();
        e var2 = this.o0(var1);
        if (var2 != null) {
            f var3 = new f(var2);
            BufferedInputStream var4 = new BufferedInputStream(var3);
            if (var2 != null) {
                long var5 = var4.skip(p1, r7);
                return var4;
            } else {
                return var4;
                j var9 = new j("UsbFile is null");
                throw var9;
                g.m(var6);
                return null;
            }
        }
        q var10 = q.i();
        Context var11 = this.p();
        boolean var12 = var10.a(var11);
        if (var12) {
            g.m(var8);
            return null;
        }
        h0 var13 = new h0(var8);
        throw var13;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (p2 != null) {
            p2.H();
        }
        Context var1 = this.p();
        k0$a var2 = new k0$a(var1, this, p2);
        o var3 = var2.h(new String[0]);
        return;
        var4.printStackTrace();
        return;
    }

    public boolean J() {
        return true;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        String var2 = p0.K();
        e var3 = this.o0(var2);
        if (var3 != null) {
            String var4 = p0.s();
            e var5 = var3.d0(var4);
            InputStream var6 = p1.b();
            int var7 = var6.read(new byte[8192]);
            if (var7 > 0) {
                ByteBuffer var8 = ByteBuffer.wrap(new byte[8192], 0, var7);
                var5.j(0L, r1, var8);
                if (p8 == null) { continue; }
                p8.a((0L + var8), r1, p3, r9);
                continue;
            } else {
                if (p4 != null) {
                    long var13 = p4.longValue();
                    if (var7 > 0) {
                        long var14 = p4.longValue();
                        var5.J0(var14, r9);
                    }
                }
                var5.close();
                var6.close();
                var15.printStackTrace();
                return;
                t var16 = new t();
                throw var16;
                j var17 = new j(var10);
                throw var17;
            }
        }
        String var18 = var12.getMessage();
        if (var18 != null) {
            String var19 = var12.getMessage();
            boolean var20 = var19.startsWith("Could not write");
            if (var20) {
                q var21 = q.i();
                Context var22 = this.p();
                boolean var23 = var21.a(var22);
                if (!var23) { break; }
                b var24 = c.h();
                b var25 = var24.f();
                b var26 = var25.d("!!USB writeFile 1 : could not write");
                String var27 = var12.getMessage();
                b var28 = var26.g(var27);
                var28.h();
            } else {
                b var29 = c.h();
                b var30 = var29.f();
                b var31 = var30.d("!!USB writeFile 3");
                String var32 = var12.getMessage();
                b var33 = var31.g(var32);
                var33.h();
            }
        }
        q var34 = q.i();
        Context var35 = this.p();
        boolean var36 = var34.a(var35);
        if (var36) {
            j var37 = new j(var12);
            throw var37;
        }
        h0 var38 = new h0(var12);
        throw var38;
        if (var6 != null) {
            var6.close();
            var39.printStackTrace();
        }
        throw var9;
    }

    public void L(j p0, j p1, c p2, i p3) {
        k0 var1 = this.s(p0);
        String var2 = p0.m();
        long var3 = p0.i();
        long var4 = p0.j();
        Long var5 = Long.valueOf(var4, r1);
        a0 var6 = p0.u();
        this.K(p1, var1, var2, var3, r5, var5, var6, null, p2, p3);
        return;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        String var2 = p0.v();
        e var3 = this.o0(var2);
        if (var3 != null) {
            long var4 = var3.getLength();
            String var5 = p0.K();
            String var6 = p1.K();
            boolean var7 = var5.equals(var6);
            if (var7) {
                String var8 = p1.s();
                var3.l0(var8);
            } else {
                e var11 = this.o0(var6);
                if (var11 != null) {
                    String var12 = p0.s();
                    String var13 = p1.s();
                    boolean var14 = var12.equals(var13);
                    if (!var14) {
                        String var15 = p1.s();
                        var3.l0(var15);
                    }
                    var3.Z(var11);
                    if (p3 != null) {
                        p3.a(var4, r1, var4, r1);
                    }
                    return;
                }
                j var16 = new j("Target parent does not exist");
                throw var16;
                j var17 = new j("Cannot get source usb file");
                throw var17;
                g.m(var9);
                return;
            }
        }
        var10.printStackTrace();
        g.m(var10);
        return;
    }

    public boolean N(j p0) {
        boolean var1 = this.n0(p0, true);
        return var1;
    }

    public boolean O(j p0) {
        boolean var1 = this.n0(p0, false);
        return var1;
    }

    public boolean P() {
        return false;
    }

    public void Q(j p0) {
        String var1 = p0.v();
        e var2 = this.o0(var1);
        if (var2 != null) {
            var2.delete();
            return;
        } else {
            j var7 = new j("USBFile is null");
            throw var7;
            var3.printStackTrace();
            q var8 = q.i();
            Context var9 = this.p();
            boolean var10 = var8.a(var9);
            if (var10) {
                b var11 = c.q("Usb delete 1");
                String var12 = var3.getMessage();
                b var13 = var11.g(var12);
                var13.h();
                g.m(var3);
                return;
            }
            h0 var14 = new h0(var3);
            throw var14;
            var4.printStackTrace();
            g.m(var4);
            return;
            b var15 = c.q("DELETE USB ROOT?");
            String var16 = var4.v();
            b var17 = var15.g(var16);
            var17.h();
            g.m(var5);
            return;
        }
        b var18 = c.h();
        b var19 = var18.f();
        b var20 = var19.d("USB IllegalArgumentException?");
        b var21 = var20.l(var6);
        var21.h();
        g.m(var6);
        return;
    }

    public boolean R(j p0, j p1) {
        return true;
    }

    public boolean a() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public void b() {
        q var1 = q.i();
        var1.d();
        this.q0(null);
        return;
    }

    public boolean b0() {
        return true;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
    }

    public v1 p0(String p0) {
        o0 var1 = this.v();
        boolean var2 = h1.E(var1, p0);
        if (var2) {
            v1 var3 = new v1(this, p0, this.h);
            return var3;
        } else {
            e var6 = this.o0(p0);
            v1 var7 = new v1(this, p0, var6);
            return var7;
            g.m(var4);
            return null;
        }
        var5.printStackTrace();
        q var8 = q.i();
        Context var9 = this.p();
        boolean var10 = var8.a(var9);
        if (var10) {
            g.m(var5);
            continue;
        }
        h0 var11 = new h0(var5);
        throw var11;
    }

    public void q0(e p0) {
        this.h = p0;
        return;
    }

    public s1 z() {
        q var1 = q.i();
        long var2 = var1.h();
        q var3 = q.i();
        long var4 = var3.j();
        s1 var5 = new s1(var2, r3, var4, r5, 0);
        return var5;
    }
}
