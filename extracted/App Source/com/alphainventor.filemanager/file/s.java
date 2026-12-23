// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.q7.c;
import ax.s6.o;
import ax.x6.a0;
import ax.x6.k;
import ax.x6.k0;
import ax.x6.m1;
import ax.x6.n;
import ax.x6.o0;
import ax.x6.p;
import ax.x6.q0;
import ax.x6.s1;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.logging.Logger;

public class s extends k implements m1 {

    private static final Logger r;
    private static int s;
    private static final List t;
    private static final List u;
    private static final List v;
    private static final List w;
    private static final List x;
    private static final String[] y;
    private static final String[] z;
    private HashMap h;
    private ArrayList i;
    private boolean j;
    private ConcurrentHashMap k;
    private n l;
    private final Object m;
    private HashSet n;
    private HashSet o;
    private Boolean p;
    private boolean q;

    static {
        Logger var1 = Logger.getLogger("FileManager.LocalFileHelper");
        s.r = var1;
        s.s = 327680;
        List var2 = Arrays.asList(var1);
        s.t = var2;
        List var3 = Arrays.asList(var2);
        s.u = var3;
        List var4 = Arrays.asList(var3);
        s.v = var4;
        List var5 = Arrays.asList(var4);
        s.w = var5;
        List var6 = Arrays.asList(var5);
        s.x = var6;
        s.y = var6;
        s.z = var6;
        return;
    }

    public s() {
        super();
        HashMap var1 = new HashMap();
        this.h = var1;
        ArrayList var2 = new ArrayList();
        this.i = var2;
        this.j = false;
        ConcurrentHashMap var3 = new ConcurrentHashMap();
        this.k = var3;
        Object var4 = new Object();
        this.m = var4;
        this.q = false;
        return;
    }

    private void A1(List p0, o0 p1) {
        Iterator var1 = s.u.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            File var4 = new File("/storage/emulated/", var3);
            boolean var5 = var4.exists();
            if (!var5) { continue; }
            t var6 = new t(this, var4, p1);
            boolean var7 = p0.add(var6);
            continue;
        }
        return;
    }

    private boolean B0(t p0) {
        Uri var1 = n.d(this, p0, true);
        if (var1 != null) {
            String var2 = p0.s();
            boolean var3 = ".$recycle_bin$".equals(var2);
            if (var3) {
                d0.B = var1;
            }
            return true;
        }
        return false;
    }

    private InputStream B1(String p0) {
        j var1 = this.A(p0);
        InputStream var2 = this.H(var1, 0L, r2);
        BufferedInputStream var3 = new BufferedInputStream(var2, 32768);
        long var4 = var1.i();
        a var5 = new a(var3, var1);
        return var5;
        return null;
    }

    private void C1(i p0, j p1, j p2, c p3, i p4) {
        Context var1 = p0.p();
        String var2 = p1.K();
        String var3 = p2.K();
        boolean var4 = var2.equals(var3);
        boolean var5 = p1.isDirectory();
        boolean var6 = this.F1(p1);
        if (var4) {
            j var7 = j.G();
            o0 var8 = p1.s0();
            boolean var9 = var7.E0(var8);
            if (var9) {
                boolean var10 = p1.Q0();
                if (!var10) {
                } else {
                    e var11 = new e("/Android/data package folders cannot be renamed from Android 13");
                    throw var11;
                }
            }
            n.M(var1, p1, p2, p3, p4);
            boolean var12 = t.c0();
            if (!var12) { break; }
            this.P1(p1, var5, true);
            String var13 = p2.v();
            j var14 = this.A(var13);
            this.Q1(var14, true, var6, true, false);
            return;
        }
        boolean var15 = t.H0();
        if (var15) {
            boolean var16 = this.R(p1, p2);
            if (var16) {
                n.K(var1, p1, p2, p3, p4);
                boolean var17 = t.c0();
                if (var17) {
                    this.P1(p1, var5, true);
                    String var18 = p2.v();
                    j var19 = this.A(var18);
                    this.Q1(var19, true, var6, true, false);
                }
                return;
            }
        }
        boolean var20 = p1.isDirectory();
        if (var20) {
            boolean var21 = t.K();
            if (var21) {
                int var22 = p1.G0();
                int var23 = p2.G0();
                if (var22 != var23) {
                } else {
                    StringBuilder var24 = new StringBuilder("location:");
                    i var25 = p1.G();
                    var24.append(var25);
                    var24.append(",");
                    i var26 = p2.G();
                    var24.append(var26);
                    String var27 = var24.toString();
                    b var28 = c.h();
                    b var29 = var28.f();
                    b var30 = var29.b("MOVE ERROR");
                    b var31 = var30.j();
                    b var32 = var31.g(var27);
                    var32.h();
                }
            }
            a.m("treespace problem : doesSupportMoveFileToDifferentParent() == false");
            return;
        }
        this.D1(p1, p2, p3, p4);
        return;
    }

    private void D1(j p0, j p1, c p2, i p3) {
        boolean var1 = p0.isDirectory();
        b.c((var1 ^ var1));
        this.L(p0, p1, p2, p3);
        long var2 = p0.i();
        this.Q(p0);
        if (p3 != null) {
            p3.a(var2, p2, var2, p2);
        }
        return;
        this.Q(var2);
        throw var3;
        this.Q(var2);
        throw var4;
    }

    private q0 E0(o0 p0, Cursor p1, o p2) {
        String var1 = p1.getString(1);
        long var2 = p1.getLong(2);
        long var3 = p1.getLong(3);
        String var4 = p1.getString(4);
        boolean var5 = this.o1(var4);
        boolean var6 = p1.isNull(2);
        if (!var6) {
            if (!var5) {
                boolean var7 = p1.isNull(3);
                if (var7) {
                } else {
                }
            }
        }
        long var8 = p1.getLong(5);
        boolean var9 = p1.isNull(6);
        if (var9) {
        } else {
            long var10 = p1.getLong(6);
            Long var11 = Long.valueOf(var10, r17);
        }
        boolean var12 = t.h1();
        if (var12) {
            boolean var13 = p1.isNull(7);
            if (var13) {
            } else {
                int var14 = p1.getInt(7);
            }
        }
        if (!var5) {
            if (p1 != null) {
                if (0 != 0) {
                } else {
                }
            }
        }
        o var15 = h.l(var1, p2);
        if (p2.b) { continue; }
        continue;
        File var16 = new File(var1);
        long var17 = var16.lastModified();
        String var18 = h1.h(var1);
        boolean var19 = TextUtils.isEmpty(var18);
        if (var19) { continue; }
        c0 var20 = d0.i(var18);
        if (var20 == null) { continue; }
        boolean var21 = var16.isDirectory();
        continue;
        q0 var22 = new q0(var1, var5, (var2 * 1000L), var13, 0, var8, var5, var3, var8, var14);
        return var22;
    }

    private void E1(t p0, t p1, c p2, i p3) {
        boolean var1 = p0.isDirectory();
        if (var1) {
            this.A0(p0, p1, p2, p3);
            this.F0(p0);
            return;
        }
        this.D1(p0, p1, p2, p3);
        return;
    }

    private boolean F1(j p0) {
        Context var1 = this.p();
        boolean var2 = m.u(var1);
        if (!var2) {
            boolean var3 = e0.R(p0);
            if (var3) {
                return true;
            }
        }
        return false;
    }

    private boolean G0(j p0, boolean p1) {
        boolean var1 = this.q1();
        if (!var1) {
            return true;
        }
        boolean var2 = e0.U(p0);
        if (!var2) {
            return true;
        }
        o0 var3 = p0.s0();
        i var4 = var3.d();
        if (var4 == i.B0) {
            return true;
        }
        String var5 = p0.t0();
        boolean var6 = var5.startsWith("/Android");
        if (var6) {
            boolean var7 = s.l1(p0);
            if (!var7) {
                boolean var8 = s.m1(p0);
                if (!var8) { break; }
            }
            return true;
        }
        boolean var9 = t.z0();
        if (!var9) {
            if (!p1) {
                String var10 = p0.r();
                boolean var11 = d0.S(var10);
                if (!var11) {
                    return true;
                }
            }
        }
        String var12 = p0.r();
        boolean var13 = "tmp".equals(var12);
        if (var13) {
            return true;
        }
        String var14 = p0.t0();
        boolean var15 = var14.contains(".$recycle_bin$");
        if (var15) {
            return true;
        }
        boolean var16 = t.K();
        if (var16) {
            boolean var17 = h1.I("/.localcache", var14);
            if (var17) {
                return true;
            }
            boolean var18 = h1.I("/Android/media/com.cxinventor.file.explorer/.localcache", var14);
            if (!var18) { break; }
            return true;
        }
        boolean var19 = t.K();
        if (!var19) {
            boolean var20 = var14.contains("/localcache");
            if (var20) {
                return true;
            }
        }
        return false;
    }

    public static boolean G1(Context p0, o0 p1, t p2) {
        if (p2 != null) {
            boolean var1 = p2.f0();
            if (!var1) {
                boolean var2 = p2.U0();
                if (!var2) {
                    boolean var3 = p2.W0();
                    if (!var3) { break; }
                }
            }
            return false;
        }
        if (p2 == null) {
        } else {
            String var4 = p2.D0();
        }
        boolean var5 = s.H1(p0, p1, var4);
        return var5;
    }

    public static boolean H1(Context p0, o0 p1, String p2) {
        boolean var1 = t.Z1();
        if (!var1) {
            return false;
        }
        boolean var2 = i.I(p1);
        if (var2) {
            if (p2 != null) {
                boolean var3 = n.C(p0, p1, p2);
                return (var3 ^ 1);
            }
            j var4 = j.G();
            boolean var5 = var4.k0(p1);
            if (var5) {
                return false;
            }
            boolean var6 = n.C(p0, p1, null);
            continue;
        }
        i var7 = p1.d();
        boolean var8 = i.c0(var7);
        if (!var8) {
            return false;
        }
        j var9 = j.G();
        boolean var10 = var9.l0(p1);
        if (var10) {
            return false;
        }
        boolean var11 = n.C(p0, p1, null);
        if (!var11) {
            j var12 = j.G();
            boolean var13 = var12.k0(p1);
            if (!var13) {
                return true;
            }
        }
        return false;
    }

    private void I0(ArrayList p0) {
        ArrayList var1 = new ArrayList();
        if (0 != 0) {
            boolean var2 = p0.addAll(var1);
            var1.clear();
        }
        Iterator var3 = p0.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            if (var5 != null) {
                boolean var6 = var1.add(var5);
                int var7 = var5.a();
            } else {
                var3.remove();
                if (5000 < s.s) { continue; }
                boolean var9 = var3.hasNext();
                this.T1(var1, var9, 5000);
                int var10 = var1.size();
                if (var10 <= 0) { break; }
                this.T1(var1, false, 5000);
            }
        }
        Throwable var11 = var8.getCause();
        if ((var11 instanceof TransactionTooLargeException)) {
            if (s.s == 327680) {
                s.s = 163840;
            } else {
                d.d("executePendingScan", var8);
            }
        }
        if (0 != 0) { continue; }
        return;
    }

    public static boolean I1(Context p0, j p1, boolean p2) {
        boolean var1 = e0.U(p1);
        if (!var1) {
            return false;
        }
        boolean var2 = p1.U0();
        if (var2) {
            return false;
        }
        boolean var3 = p1.f0();
        if (var3) {
            return false;
        }
        boolean var4 = p1.W0();
        if (var4) {
            return false;
        }
        if (p2) {
            j var5 = j.G();
            o0 var6 = p1.s0();
            boolean var7 = var5.E0(var6);
            if (var7) {
                boolean var8 = s.w0(p0, p1);
                if (var8) {
                    return false;
                }
            }
        }
        o0 var9 = p1.s0();
        boolean var10 = s.G1(p0, var9, p1);
        return var10;
    }

    private void J1(j p0, j p1, Throwable p2) {
        boolean var1 = this.x0();
        if (var1) {
            boolean var2 = this.t1(p0);
            if (!var2) {
                boolean var3 = this.t1(p1);
                if (!var3) { break; }
            }
            n0 var4 = n0.Y();
            String var5 = p0.v();
            String var6 = p1.v();
            boolean var7 = var4.P(var5, var6, false);
        }
        if (!var7) {
            p0.h1();
            if (p2 == null) {
                boolean var8 = p0.h();
                if (var8) {
                    a.m("File.renameTo failed");
                    return;
                }
                t var9 = new t("move source not exist");
                throw var9;
            }
            boolean var10 = p0.h();
            if (var10) {
                j var11 = new j("Files.move failed", p2);
                throw var11;
            }
            t var12 = new t(p2);
            throw var12;
        }
        return;
    }

    private void K0(ArrayList p0, int p1, i p2) {
        int var1 = p0.size();
        if (var1 > 0) {
            if (p2 != null) {
                int var2 = p0.size();
                p2.a((p1 - var2), r1, r2, r3);
            }
            this.I0(p0);
            int var3 = p0.size();
            if (var3 <= 0) { continue; }
            Thread.sleep(500L, r1);
            continue;
            continue;
        }
        if (p2 != null) {
            int var4 = p0.size();
            p2.a(var1, r1, (p1 - var4), p1);
        }
        return;
    }

    private String K1(Uri p0, String[] p1, String p2, String[] p3, int p4) {
        if (p0 == null) {
            return null;
        }
        Context var1 = this.p();
        ContentResolver var2 = var1.getContentResolver();
        Cursor var3 = var2.query(p0, p1, p2, p3, null);
        if (var3 != null) {
            boolean var4 = var3.moveToFirst();
            if (var4) {
                String var5 = var3.getString(p4);
                var3.close();
                return var5;
            } else {
                if (var3 != null) {
                    var3.close();
                }
                return null;
            }
        }
        if (var3 != null) {
            var3.close();
        }
        throw var6;
    }

    public static j M0(List p0) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            String var4 = var3.s();
            boolean var5 = ".hidden".equals(var4);
            if (!var5) { continue; }
            return var3;
        }
        return null;
    }

    private static long O1(long p0) {
        if (r8 < 0) {
            if (r13 > 0) {
                if (r8 <= 0) { continue; }
                boolean var1 = t.f2();
                if (var1) {
                    continue;
                }
                continue;
            }
        }
        if (r8 > 0) {
            return (1L * 1L);
        }
        return p0;
    }

    private j P0(t p0, String p1) {
        boolean var1 = p0.K0();
        if (var1) {
            t var2 = this.Z0(p0);
            return var2;
        }
        o0 var3 = p0.I();
        boolean var4 = m0.b(var3);
        if (var4) {
            o0 var5 = p0.I();
            File var6 = m0.c(var5, p1);
            if (var6 == null) { break; }
            o0 var7 = p0.s0();
            t var8 = new t(this, var6, var7, true);
            return var8;
        }
        o0 var9 = p0.s0();
        boolean var10 = m0.a(var9);
        if (var10) {
            boolean var11 = p0.S0();
            if (var11) {
                o0 var12 = p0.I();
                File var13 = m0.c(var12, p1);
                if (var13 == null) { break; }
                o0 var14 = p0.s0();
                t var15 = new t(this, var13, var14, true);
                return var15;
            }
        }
        c var16 = c.t();
        boolean var17 = var16.l();
        if (var17) {
            c var18 = c.t();
            j var19 = var18.r(this, null, p1);
            if (var19 != null) {
                return var19;
            }
        }
        return null;
    }

    private void P1(j p0, boolean p1, boolean p2) {
        boolean var1 = this.G0(p0, p1);
        if (var1) {
            return;
        }
        this.u0(p0, true, p1, false, false, p2, false);
        return;
    }

    private void Q1(j p0, boolean p1, boolean p2, boolean p3, boolean p4) {
        boolean var1 = p0.isDirectory();
        boolean var2 = this.G0(p0, var1);
        if (var2) {
            return;
        }
        boolean var3 = p0.isDirectory();
        if (var3) {
            this.t0(p0, p1, p2, p3);
            return;
        }
        this.u0(p0, false, false, p1, p2, p3, p4);
        return;
    }

    public static t R0(File p0) {
        k var1 = z.f(p0);
        String var2 = p0.getAbsolutePath();
        j var3 = var1.A(var2);
        return var3;
        b.f();
        return null;
    }

    private void R1(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        if (p5 != null) {
            boolean var1 = p5.isCancelled();
            if (var1) {
            } else {
                Context var2 = this.p();
                List var3 = t0.e(var2, p0, p1, p3);
                ArrayList var4 = new ArrayList();
                long var5 = System.currentTimeMillis();
                Iterator var6 = var3.iterator();
                boolean var7 = var6.hasNext();
                if (!var7) { break; }
                Object var8 = var6.next();
                String var9 = h1.s(var8);
                boolean var10 = "".equals(var9);
                if (var10) { break; }
                long var11 = System.currentTimeMillis();
                int var12 = var4.size();
                if (var12 > 0) {
                    if (var12 > 0) {
                        this.L0(p0, var4, false, p1, p2, p4);
                        var4.clear();
                    } else {
                    }
                }
                if (p5 == null) { break; }
                boolean var13 = p5.isCancelled();
                if (!var13) { break; }
            }
        }
        return;
        j var14 = this.A(var8);
        boolean var15 = var14.h();
        if (var15) {
            boolean var16 = d0.n2(var14);
            if (!var16) {
                boolean var17 = var4.add(var14);
            }
        }
        continue;
        int var18 = var4.size();
        if (var18 > 0) {
            this.L0(p0, var4, true, p1, p2, p4);
            var4.clear();
        } else {
        }
        s$a var19 = new s$a(this, var3, p4);
        this.o(p0, p1, p2, p3, var19, p5);
        return;
    }

    private InputStream S0(t p0, long p1) {
        File var1 = p0.w0();
        FileInputStream var2 = new FileInputStream(var1);
        if (var1 != null) {
            long var3 = var2.skip(p1, r6);
        }
        return var2;
    }

    public static void S1(Context p0, ArrayList p1, boolean p2, int p3) {
        Intent var1 = new Intent(p0, ScanService.class);
        Object[] var2 = p1.toArray(new d[0]);
        Intent var3 = var1.putExtra("PENDING_SCAN_ARRAY", var2);
        Intent var4 = var1.putExtra("HAS_FOLLOWING_LIST", p2);
        v.g0(p0, var1, true, true);
        return;
        b var6 = c.i(p0);
        b var7 = var6.f();
        b var8 = var7.b("START SCAN SERVICE FOREGROUND");
        b var9 = var8.l(var5);
        var9.h();
        return;
    }

    private static final String[] T0() {
        boolean var1 = t.h1();
        if (var1) {
            return s.z;
        }
        return s.y;
    }

    private void T1(ArrayList p0, boolean p1, int p2) {
        Context var1 = this.p();
        s.S1(var1, p0, p1, p2);
        return;
    }

    private String U0(String p0, boolean p1) {
        boolean var1 = t.b();
        if (!var1) {
            return null;
        }
        if (p1) {
        } else {
            continue;
        }
        String var2 = this.K1(MediaStore$Video$Media.EXTERNAL_CONTENT_URI, var1, "_data = ?", var1, 0);
        if (var2 != null) {
            String var3 = "video_id".concat(" = ?");
            String var4 = this.K1(MediaStore$Video$Thumbnails.EXTERNAL_CONTENT_URI, var2, var3, var3, 1);
        } else {
        }
        if (0 != 0) {
            j var5 = this.A(null);
            boolean var6 = var5.h();
            if (!var6) {
            } else {
                j var7 = this.A(p0);
                boolean var8 = var7.h();
                if (var8) {
                    long var9 = var7.j();
                    long var10 = var5.j();
                    if (var5 > 0) {
                        long var11 = var7.j();
                        long var12 = System.currentTimeMillis();
                        if (var7 < 0) {
                            continue;
                        }
                    }
                }
            }
        }
        if (0 != 0) {
            boolean var13 = 0.isEmpty();
            if (var13) {
            } else {
                return null;
            }
        }
        return null;
    }

    public static p V0(Context p0, List p1) {
        Iterator var1 = p1.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            boolean var4 = e0.U(var3);
            if (!var4) {
                continue;
            }
            if ((var3 instanceof e0)) {
                boolean var5 = var3.t1();
                if (var5) {
                    String var6 = var3.v();
                    t var7 = t.z0(var6);
                } else {
                }
            }
            o0 var8 = var3.s0();
            boolean var9 = var8.equals(null);
            if (var9) {
                continue;
            }
            boolean var10 = s.G1(p0, var8, var3);
            if (var10) {
                boolean var11 = i.I(var8);
                if (var11) {
                    boolean var12 = var3.R0();
                    if (var12) {
                        String var13 = var3.D0();
                    }
                }
                p var14 = new p(var8, var13);
                return var14;
            }
            continue;
        }
        return null;
    }

    private boolean V1(j p0, j p1) {
        boolean var1 = p0.Z();
        if (!var1) {
            o0 var2 = p0.s0();
            if (var2 == o0.f) {
                boolean var3 = p0.K0();
                if (var3) {
                } else {
                    return false;
                }
            }
        }
        o0 var4 = p0.s0();
        if (var4 == o0.e) {
            if (var1) {
                boolean var5 = p1.Z();
                if (var5) {
                    return true;
                }
            }
            return false;
        }
        o0 var6 = p0.s0();
        if (var6 == o0.f) {
            if (!var1) {
                boolean var7 = p1.Z();
                if (var7) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    private static Bitmap W0(ParcelFileDescriptor p0, int p1, int p2) {
        PdfRenderer var1 = new PdfRenderer(p0);
        Bitmap var2 = Bitmap.createBitmap(p1, p2, Bitmap$Config.ARGB_4444);
        var2.eraseColor(-1);
        PdfRenderer$Page var3 = var1.openPage(0);
        var3.render(var2, null, null, 1);
        j0.a(var3);
        j0.a(var1);
        return var2;
        continue;
        if (var1 != null) {
            j0.a(var3);
            j0.a(var1);
        } else {
            j0.a(var4);
        }
        throw var5;
        if (var1 != null) {
            j0.a(var3);
            j0.a(var1);
        } else {
            j0.a(var4);
        }
        return var1;
        throw var4;
    }

    private boolean W1() {
        if (this.q) {
            i var1 = this.u();
            if (var1 == i.B0) {
                j var2 = j.G();
                boolean var3 = var2.r();
                if (var3) {
                    return true;
                }
            }
        }
        return false;
    }

    private t Z0(t p0) {
        String var1 = p0.v();
        Uri var2 = p0.E0();
        o0 var3 = p0.s0();
        o0 var4 = this.v();
        Uri var5 = n.e(var4, var2, var1);
        Context var6 = this.p();
        ContentResolver var7 = var6.getContentResolver();
        Cursor var8 = var7.query(var5, m.g, null, null, null);
        if (var8 != null) {
            boolean var9 = var8.moveToFirst();
            if (var9) {
                String var10 = h1.s(var1);
                t var11 = new t(this, var2, var3, var10, var8);
                j0.a(var8);
                return var11;
            } else {
                t var15 = new t();
                throw var15;
                j var16 = new j("query return null");
                throw var16;
                continue;
                continue;
                continue;
                StringBuilder var20 = new StringBuilder("getFileInfo : ");
                Class var21 = var13.getClass();
                String var22 = var21.getSimpleName();
                var20.append(var22);
                var20.append(":");
                String var23 = var13.getMessage();
                var20.append(var23);
                String var24 = var20.toString();
                j var25 = d.a(var24, var13);
                throw var25;
            }
        }
        j var26 = new j(var14);
        throw var26;
        j0.a(var8);
        throw var12;
    }

    private s1 a1(String p0, long p1) {
        p var1 = h.o(p0);
        if (r3 > 0) {
        } else {
            continue;
        }
        Context var2 = this.p();
        Object var3 = var2.getSystemService("storage");
        File var4 = new File(p0);
        UUID var5 = var3.getUuidForPath(var4);
        long var6 = var3.getAllocatableBytes(var5);
        s1 var7 = new s1(p1, r2, (p1 - var6), r4, 0);
        return var7;
        g.m(var8);
        return null;
    }

    private s1 b1() {
        i var1 = this.u();
        String var2 = this.y();
        j var3 = this.A(var2);
        boolean var4 = var3.h();
        if (var4) {
            boolean var5 = var3.isDirectory();
            if (!var5) {
                if (var1 == i.y0) {
                    long var6 = var3.i();
                    if (var1 != null) { break; }
                    this.Q(var3);
                    b var7 = c.h();
                    b var8 = var7.c("Download root path file size 0 deleted");
                    var8.h();
                } else {
                    b var9 = i.g("RootPath is File");
                    StringBuilder var10 = new StringBuilder();
                    String var11 = var1.A();
                    var10.append(var11);
                    var10.append(":");
                    long var12 = var3.i();
                    var10.append(var12, var3);
                    String var13 = var10.toString();
                    b var14 = var9.g(var13);
                    var14.h();
                }
                a.m("Root path is file");
                return null;
            }
            b var15 = b.k();
            List var16 = var15.g(var3);
            if (var16 == null) {
                List var17 = this.e0(var3);
            }
            if ((var3 instanceof w)) {
                p$a var18 = var3.t1();
            }
            if (var17 != null) {
                ArrayList var19 = new ArrayList(var17);
                int var20 = var19.size();
                if (0 < var20) {
                    Object var21 = var19.get(0);
                    File var22 = var21.w0();
                    boolean var23 = var22.exists();
                    if (!var23) { continue; }
                    int var24 = e0.A(var22, var18);
                    long var25 = e0.u(var22, var18);
                    continue;
                }
            } else {
            }
            String var26 = this.y();
            boolean var27 = TextUtils.isEmpty(var26);
            if (!var27) {
                String var28 = this.y();
                boolean var29 = "/".equals(var28);
                if (!var29) {
                    s1 var30 = this.c1();
                }
            }
            s1 var31 = new s1(0L, r12, 0L, r14, var30.d, r16, 0);
            return var31;
        }
        t var32 = new t("StorageSpaceIteration root file not found");
        throw var32;
    }

    private s1 c1() {
        String var1 = this.y();
        boolean var2 = TextUtils.isEmpty(var1);
        if (!var2) {
            i var3 = this.u();
            if (var3 == i.w0) {
                j var4 = j.G();
                boolean var5 = var4.p0();
                if (!var5) {
                    boolean var6 = var1.equals("/storage/emulated/0");
                    if (var6) {
                        File var7 = Environment.getRootDirectory();
                        long var8 = var7.getTotalSpace();
                        File var9 = Environment.getDataDirectory();
                        long var10 = var9.getTotalSpace();
                        if (r7 > 0) {
                            long var11 = s.O1(var10, r4);
                        } else {
                            long var12 = s.O1((var10 + var8), r4);
                        }
                        s1 var13 = this.d1(var1, var12, 0);
                        return var13;
                    }
                }
            }
            i var14 = this.u();
            if (var14 != i.x0) {
                i var15 = this.u();
                if (var15 != i.D0) {
                    i var16 = this.u();
                    if (var16 != i.F0) {
                        i var17 = this.u();
                        if (var17 != i.E0) { break; }
                    }
                }
            }
            boolean var18 = this.n1();
            if (var18) {
                boolean var19 = h.M();
                if (!var19) {
                    Context var20 = this.p();
                    o0 var21 = this.v();
                    String var22 = n.x(var20, var21, null);
                    boolean var23 = TextUtils.isEmpty(var22);
                    if (!var23) {
                        Uri var24 = Uri.parse(var22);
                        Context var25 = this.p();
                        o0 var26 = this.v();
                        s1 var27 = n.k(var25, this, var26, var24);
                        return var27;
                    }
                }
                s1 var28 = this.d1(var1, 0L, r5);
                return var28;
            }
            s1 var29 = this.d1(var1, 0L, r5);
            return var29;
        }
        b var30 = c.q("LOCAL STORAGE SPACE");
        StringBuilder var31 = new StringBuilder();
        i var32 = this.u();
        String var33 = var32.A();
        var31.append(var33);
        var31.append(" ");
        String var34 = this.y();
        var31.append(var34);
        var31.append(" (");
        r var35 = h.D();
        var31.append(var35);
        var31.append(")");
        String var36 = var31.toString();
        b var37 = var30.g(var36);
        var37.h();
        a.m("no root path");
        return null;
    }

    private s1 d1(String p0, long p1) {
        boolean var1 = t.T1();
        if (var1) {
            s1 var2 = this.f1(p0, p1, r4);
            return var2;
        }
        s1 var3 = this.e1(p0, p1, r4);
        return var3;
    }

    private s1 e1(String p0, long p1) {
        File var1 = new File(p0);
        if (p0 > 0) {
        } else {
            long var2 = var1.getTotalSpace();
            continue;
        }
        long var3 = var1.getUsableSpace();
        s1 var4 = new s1(p1, r3, (p1 - var3), r5, 0);
        return var4;
    }

    private s1 f1(String p0, long p1) {
        p var1 = h.o(p0);
        if (r5 > 0) {
        } else {
        }
        int var2 = Long.signum(var1.c, r6);
        boolean var3 = m.C();
        if (var3) {
            i var4 = this.u();
            if (var4 == i.w0) {
                if (var1.a > 0) {
                    if (var1.a >= 0) {
                        if (r4 > 0) {
                            if (r4 < 0) {
                                s1 var5 = new s1((var1.b * var1.a), r9, ((var1.b * var1.a) - (var1.d * var1.a)), r11, 0);
                                return var5;
                            } else {
                                boolean var7 = t.R0();
                                if (!var7) { break; }
                                s1 var8 = this.a1(p0, p1, r21);
                                if (var1.a == 0) { break; }
                                if (var1.a <= 0) { break; }
                                if (var8.b >= 0) { break; }
                                return var8;
                                String var9 = h1.R(p0, "DCIM");
                                File var10 = new File(var9);
                                boolean var11 = var10.exists();
                                if (!var11) { break; }
                                s1 var12 = this.e1(var9, p1, r1);
                                if (r4 == 0) { break; }
                                if (r4 <= 0) { break; }
                                if (var12.b >= 0) { break; }
                                return var12;
                                s1 var14 = new s1((var1.b * var1.a), r9, ((var1.b * var1.a) - (var1.c * var1.a)), r11, 0);
                                return var14;
                            }
                        }
                    }
                }
            }
        }
        g.m(var6);
        return null;
    }

    private InputStream i1(String p0) {
        File var1 = new File(p0);
        long var2 = var1.length();
        if (r4 == 0) {
            InputStream var3 = b.n();
            return var3;
        }
        BitmapFactory$Options var4 = new BitmapFactory$Options();
        var4.inJustDecodeBounds = true;
        Bitmap var5 = BitmapFactory.decodeFile(p0, var4);
        if (var4.outWidth > 0) {
            if (var4.outHeight <= 0) {
            } else {
                InputStream var6 = this.B1(p0);
                return var6;
            }
        }
        InputStream var7 = b.n();
        return var7;
    }

    private InputStream j1(String p0) {
        String var1 = this.U0(p0, true);
        if (var1 == null) {
            j var2 = this.A(p0);
            boolean var3 = var2.b0();
            if (var3) {
                ParcelFileDescriptor var4 = var2.V(true);
                Context var5 = this.p();
                FileDescriptor var6 = var4.getFileDescriptor();
                Bitmap var7 = v.g(var5, null, var6, null, 512);
                var4.close();
                var9.printStackTrace();
                Context var12 = this.p();
                Bitmap var13 = v.g(var12, var8, var4, var4, 512);
                if (var4 == null) { break; }
                continue;
                if (var4 != null) {
                    var4.close();
                }
                throw var8;
            }
            Context var14 = this.p();
            Bitmap var15 = v.g(var14, p0, null, null, 512);
            if (var15 == null) {
                Bitmap var16 = a.b();
            }
            ByteArrayOutputStream var17 = new ByteArrayOutputStream(32768);
            boolean var18 = var16.compress(Bitmap$CompressFormat.PNG, 0, var17);
            byte[] var19 = var17.toByteArray();
            ByteArrayInputStream var20 = new ByteArrayInputStream(var19);
            return var20;
        }
        InputStream var21 = this.B1(var1);
        return var21;
    }

    public static boolean l1(j p0) {
        boolean var1 = t.K();
        if (!var1) {
            return false;
        }
        boolean var2 = e0.U(p0);
        if (!var2) {
            return false;
        }
        o0 var3 = p0.s0();
        if (var3 != o0.e) {
            o0 var4 = p0.s0();
            if (var4 == o0.f) {
            } else {
                return false;
            }
        }
        String var6 = p0.t0();
        boolean var7 = h1.K("/Android/data", var6, true);
        return var7;
        b var8 = c.h();
        b var9 = var8.f();
        b var10 = var9.b("SUBDIRECTORY ERROR");
        b var11 = var10.l(var5);
        var11.h();
        return false;
    }

    public static boolean m1(j p0) {
        boolean var1 = e0.U(p0);
        if (!var1) {
            return false;
        }
        o0 var2 = p0.s0();
        if (var2 != o0.e) {
            o0 var3 = p0.s0();
            if (var3 == o0.f) {
                boolean var4 = t.K();
                if (var4) {
                } else {
                    return false;
                    String var6 = p0.t0();
                    boolean var7 = h1.K("/Android/obb", var6, true);
                    return var7;
                }
            }
        }
        b var8 = c.h();
        b var9 = var8.f();
        b var10 = var9.b("SUBDIRECTORY ERROR");
        b var11 = var10.l(var5);
        var11.h();
        return false;
    }

    private boolean n1() {
        boolean var1 = t.Z1();
        if (!var1) {
            return false;
        }
        o0 var2 = this.v();
        j var3 = j.G();
        boolean var4 = var3.k0(var2);
        return (var4 ^ var4);
    }

    private boolean o1(String p0) {
        if (p0 != null) {
            boolean var1 = "vnd.android.document/directory".equals(p0);
            if (var1) {
            } else {
                return false;
            }
        }
        return true;
    }

    public static void p0(s p0, ArrayList p1, int p2, i p3) {
        p0.K0(p1, p2, p3);
        return;
    }

    private boolean p1(Exception p0) {
        Class var1 = p0.getClass();
        String var2 = var1.getSimpleName();
        boolean var3 = "AccessDeniedException".equals(var2);
        if (var3) {
            return true;
        }
        Class var4 = p0.getClass();
        String var5 = var4.getSimpleName();
        boolean var6 = "DirectoryNotEmptyException".equals(var5);
        if (var6) {
            return true;
        }
        String var7 = p0.getMessage();
        if (var7 != null) {
            String var8 = p0.getMessage();
            boolean var9 = var8.endsWith("Operation not permitted");
            if (var9) {
                return true;
            }
        }
        return false;
    }

    public static void q0(s p0, j p1, boolean p2, boolean p3, boolean p4, boolean p5) {
        p0.Q1(p1, p2, p3, p4, p5);
        return;
    }

    private boolean q1() {
        if (this.p == null) {
            i var1 = this.u();
            boolean var2 = i.n0(var1);
            Boolean var3 = Boolean.valueOf(var2);
            this.p = var3;
        }
        boolean var4 = var3.booleanValue();
        return var4;
    }

    private void r0(t p0, o0 p1, File[] p2, List p3, boolean p4) {
        boolean var1 = p0.M0();
        if (0 < p2.length) {
            String var2 = p2[0].getName();
            boolean var3 = h1.D(var2);
            if (var3) {
            } else {
                i var4 = this.u();
                if (var4 == i.B0) {
                    boolean var5 = p2[0].isDirectory();
                    if (var5) {
                        File var6 = p0.w0();
                        t var7 = new t(this, var6, p2[0], null, p4);
                        boolean var8 = p3.add(var7);
                    } else {
                        if (var1) {
                            o0 var9 = p0.I();
                            boolean var10 = m0.a(var9);
                            if (var10) {
                                boolean var11 = "data".equals(var2);
                                if (var11) { break; }
                                boolean var12 = "obb".equals(var2);
                                if (!var12) { break; }
                                String var13 = p2[0].getAbsolutePath();
                                j var14 = this.A(var13);
                                boolean var15 = p3.add(var14);
                                continue;
                            }
                        }
                        File var16 = p0.w0();
                        t var17 = new t(this, var16, p2[0], p1, p4);
                        boolean var18 = p3.add(var17);
                    }
                }
            }
            continue;
        }
        return;
    }

    private boolean r1(t p0) {
        i var1 = p0.G();
        boolean var2 = i.e0(var1);
        if (!var2) {
            return false;
        }
        boolean var3 = p0.R0();
        if (var3) {
            return false;
        }
        boolean var4 = d0.n2(p0);
        if (var4) {
            return false;
        }
        String var5 = p0.v();
        boolean var6 = var5.endsWith(".tmp");
        if (var6) {
            return false;
        }
        return true;
    }

    private void s0(j p0, boolean p1, boolean p2) {
        boolean var1 = this.G0(p0, true);
        if (var1) {
            return;
        }
        this.u0(p0, false, true, false, false, p1, p2);
        return;
    }

    public static boolean s1(Context p0, o0 p1, Uri p2) {
        String var1 = p2.toString();
        if (var1 == null) {
            b var2 = c.h();
            b var3 = var2.d("DOCUMENT TREE URI ERROR 1");
            String var4 = p2.toString();
            b var5 = var3.g(var4);
            var5.h();
            return false;
        }
        int var6 = var1.lastIndexOf("/");
        if (var6 < 0) {
            b var7 = c.h();
            b var8 = var7.d("DOCUMENT TREE URI ERROR 2");
            String var9 = p2.toString();
            b var10 = var8.g(var9);
            var10.h();
            return false;
        }
        int var11 = var1.lastIndexOf("/");
        String var12 = var1.substring(var11);
        String var13 = p1.e();
        String var14 = h1.h(var13);
        StringBuilder var15 = new StringBuilder("/");
        var15.append(var14);
        String var16 = var15.toString();
        boolean var17 = var12.startsWith(var16);
        if (var17) {
            return true;
        }
        return false;
    }

    private void t0(j p0, boolean p1, boolean p2, boolean p3) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p0);
        int var3 = var1.size();
        if (var3 > 0) {
            Object var4 = var1.pop();
            this.u0(var4, false, true, p1, p2, p3, false);
            List var5 = this.e0(var4);
            Iterator var6 = var5.iterator();
            boolean var7 = var6.hasNext();
            if (!var7) { continue; }
            Object var8 = var6.next();
            boolean var9 = var8.isDirectory();
            if (var9) {
                Object var10 = var1.push(var8);
                continue;
            }
            this.u0(var8, false, false, p1, p2, p3, false);
            continue;
        }
        return;
    }

    private boolean t1(j p0) {
        i var1 = this.u();
        if (var1 != i.B0) {
            o0 var2 = p0.s0();
            i var3 = var2.d();
            if (var3 == i.B0) {
            } else {
                return false;
            }
        }
        return true;
    }

    private void u0(j p0, boolean p1, boolean p2, boolean p3, boolean p4, boolean p5, boolean p6) {
        String var1 = p0.v();
        boolean var2 = this.k.containsKey(var1);
        if (var2) {
            Object var3 = this.k.get(var1);
            if (var3 != null) {
                boolean var4 = this.i.remove(var3);
                Object var5 = this.k.remove(var1);
                if (!var3.q) {
                    if (p1 == 1) {
                        if (var3.q0) {
                            return;
                        } else {
                            if (p2) {
                                if (!p1) { break; }
                                Iterator var7 = this.i.iterator();
                                boolean var8 = var7.hasNext();
                                if (!var8) { break; }
                                Object var9 = var7.next();
                                boolean var10 = h1.K(var1, var9.X, true);
                                if (!var10) { continue; }
                                var7.remove();
                                Object var11 = this.k.remove(var9.X);
                                continue;
                            }
                            i var12 = p0.G();
                            String var13 = var12.C();
                            int var14 = p0.C();
                            long var15 = p0.j();
                            d var16 = new d(var1, var13, var14, var15, r7, p1, p2, p3, p4, p5, p6);
                            Object var17 = this.k.put(var1, var16);
                            boolean var18 = this.i.add(var16);
                            boolean var19 = t.b2();
                            if (var19) {
                                if (this.n == null) { break; }
                                String var20 = p0.K();
                                boolean var21 = this.n.contains(var20);
                                if (!var21) { break; }
                                var16.v0 = true;
                                this.j = true;
                            }
                            return;
                        }
                    }
                }
            }
        }
        throw var6;
    }

    private List v1(j p0) {
        o0 var1 = p0.s0();
        ArrayList var2 = new ArrayList();
        boolean var3 = p0.U0();
        if (var3) {
            c var4 = c.t();
            String var5 = p0.v();
            List var6 = var4.G(this, var1, var5);
            if (var6 == null) { break; }
            boolean var7 = var2.addAll(var6);
            return var2;
        }
        boolean var8 = this.W1();
        if (!var8) {
            File var9 = p0.w0();
            File[] var10 = var9.listFiles();
            b var13 = c.h();
            b var14 = var13.f();
            b var15 = var14.d("LLISTCH2 ArrayStoreException");
            var15.h();
            g.m(var11);
            return null;
            b var16 = c.h();
            b var17 = var16.f();
            b var18 = var17.d("LLISTCH2 OutOfMemoryError");
            var18.h();
            g.m(var12);
            return null;
        }
        if (0 != 0) {
            boolean var19 = p0.W0();
            this.r0(p0, var1, null, var2, var19);
        }
        if (0 != 0) {
            int var20 = var2.size();
            if (var20 != 0) { break; }
        }
        boolean var21 = i.I(var1);
        if (var21) {
            boolean var22 = p0.R0();
            if (var22) {
                o0 var23 = p0.I();
                boolean var24 = m0.b(var23);
                if (var24) {
                    o0 var25 = p0.I();
                    String var26 = p0.v();
                    File var27 = m0.c(var25, var26);
                    if (var27 == null) { break; }
                    File[] var28 = var27.listFiles();
                    if (var28 == null) { break; }
                    this.r0(p0, var1, var28, var2, true);
                } else {
                    o0 var29 = p0.s0();
                    boolean var30 = m0.a(var29);
                    if (var30) {
                        boolean var31 = p0.S0();
                        if (var31) {
                            o0 var32 = p0.I();
                            String var33 = p0.v();
                            File var34 = m0.c(var32, var33);
                            if (var34 == null) { break; }
                            File[] var35 = var34.listFiles();
                            if (var35 == null) { break; }
                            this.r0(p0, var1, var35, var2, true);
                        } else {
                            c var36 = c.t();
                            boolean var37 = var36.l();
                            if (var37) {
                                c var38 = c.t();
                                String var39 = p0.v();
                                List var40 = var38.G(this, var1, var39);
                                if (var40 == null) { break; }
                                p0.c1(true);
                                boolean var41 = var2.addAll(var40);
                                return var2;
                            }
                        }
                    }
                }
            }
        }
        if (0 != 0) {
            int var42 = var2.size();
            if (var42 != 0) { break; }
            File var43 = p0.w0();
            boolean var44 = var43.canRead();
            if (var44) { break; }
        }
        boolean var45 = this.t1(p0);
        if (var45) {
            boolean var46 = this.x0();
            if (var46) {
                boolean var47 = t.e2();
                if (!var47) {
                    boolean var48 = p0.R0();
                    if (var48) { break; }
                }
                n0 var49 = n0.Y();
                String var50 = p0.v();
                ArrayList var51 = var49.O(this, var1, var50);
                if (var51 != null) {
                    this.q = true;
                    boolean var52 = var2.addAll(var51);
                    return var2;
                }
            }
            if (Build$VERSION.SDK_INT >= 24) {
                int var53 = var2.size();
                if (var53 == 0) {
                    String var54 = p0.v();
                    boolean var55 = "/".equals(var54);
                    if (var55) {
                        this.y1(var2, var1);
                    } else {
                        String var56 = p0.v();
                        boolean var57 = "/storage/emulated".equals(var56);
                        if (var57) {
                            this.A1(var2, var1);
                        } else {
                            String var58 = p0.v();
                            boolean var59 = "/storage".equals(var58);
                            if (var59) {
                                this.z1(var2, var1);
                            }
                        }
                    }
                }
            }
        }
        j var60 = j.G();
        o0 var61 = p0.s0();
        boolean var62 = var60.E0(var61);
        if (var62) {
            o0 var63 = this.v();
            boolean var64 = i.I(var63);
            if (var64) {
                boolean var65 = p0.S0();
                if (var65) {
                    c var66 = c.t();
                    boolean var67 = var66.C();
                    if (var67) {
                    } else {
                        this.x1(p0, var2, var1);
                        return var2;
                    }
                }
            }
        }
        int var68 = var2.size();
        if (var68 == 0) {
            p0.h1();
            boolean var69 = p0.h();
            if (!var69) {
                boolean var70 = t.j();
                if (var70) {
                    boolean var71 = p0.Q0();
                    if (!var71) {
                    } else {
                        e var72 = new e();
                        throw var72;
                    }
                }
                e.n();
                return null;
            }
            e var73 = new e();
            throw var73;
        }
        return var2;
    }

    public static boolean w0(Context p0, t p1) {
        boolean var1 = p1.S0();
        if (var1) {
            boolean var2 = p1.f();
            if (!var2) {
                boolean var3 = p1.U0();
                if (var3) {
                } else {
                    c var4 = c.r();
                    List var5 = var4.q();
                    if (var5 == null) { break; }
                    int var6 = var5.size();
                    if (var6 != 1) { break; }
                    Object var7 = var5.get(0);
                    boolean var8 = var7.isDirectory();
                    if (!var8) { break; }
                    String var9 = var7.s();
                    boolean var10 = var9.contains(".");
                    if (!var10) { break; }
                    String var11 = p1.D0();
                    String var12 = var7.s();
                    String var13 = h1.R(var11, var12);
                    o0 var14 = p1.s0();
                    boolean var15 = n.C(p0, var14, var13);
                    if (!var15) { break; }
                }
            }
            return true;
        }
        return false;
    }

    private List w1(j p0) {
        Context var1 = this.p();
        String var2 = p0.v();
        String var3 = var2.toLowerCase(Locale.ROOT);
        int var4 = var3.hashCode();
        String var5 = p0.s();
        ContentResolver var6 = var1.getContentResolver();
        Uri var7 = w1.c("external");
        String[] var8 = s.T0();
        String var9 = String.valueOf(var4);
        Cursor var10 = var6.query(var7, var8, "bucket_id=? AND bucket_display_name=?", var9, "_data asc");
        if (var10 == null) {
            return null;
        }
        int var11 = var10.getCount();
        if (var11 <= 0) {
            var10.close();
            return null;
        }
        ArrayList var12 = new ArrayList();
        o0 var13 = p0.s0();
        o var14 = new o();
        boolean var15 = var10.moveToNext();
        if (var15) {
            q0 var16 = this.E0(var13, var10, var14);
            t var17 = this.D0(var13, var16);
            if (0 != 0) {
                String var18 = 0.v();
                String var19 = var17.v();
                boolean var20 = var18.equalsIgnoreCase(var19);
                if (var20) {
                    if (var20 <= 0) { continue; }
                    boolean var21 = var12.remove(null);
                }
            }
            boolean var22 = var12.add(var17);
            continue;
        }
        var10.close();
        return var12;
        return null;
    }

    private boolean x0() {
        j var1 = j.G();
        boolean var2 = var1.r();
        return var2;
    }

    private void x1(j p0, List p1, o0 p2) {
        boolean var1 = i.I(p2);
        if (!var1) {
        } else {
            Context var2 = this.p();
            b var3 = b.F(var2);
            List var4 = var3.B();
            Iterator var5 = var4.iterator();
            boolean var6 = var5.hasNext();
            if (var6) {
                Object var7 = var5.next();
                String var8 = var7.t();
                boolean var9 = TextUtils.isEmpty(var8);
                if (var9) {
                    continue;
                }
                String var10 = p0.v();
                String var11 = var7.t();
                String var12 = h1.R(var10, var11);
                File var13 = new File(var12);
                boolean var14 = var13.exists();
                if (var14) {
                    t var15 = new t(this, var13, p2);
                    boolean var16 = p1.add(var15);
                    continue;
                }
                boolean var17 = t.j();
                if (!var17) { continue; }
                boolean var18 = var7.D();
                if (!var18) { continue; }
                t var19 = new t(this, var13, p2, true, false, true, false, 0L, r13, 0L, r15);
                boolean var20 = var19.K0();
                if (var20) {
                    var19.h1();
                    boolean var21 = var19.h();
                    if (var21) {
                        boolean var22 = p1.add(var19);
                        continue;
                    }
                    Context var23 = this.p();
                    n var24 = n.b(var23);
                    Context var25 = this.p();
                    var24.e(var25);
                    continue;
                }
                var19.a1(true);
                boolean var26 = p1.add(var19);
                continue;
            }
        }
        return;
    }

    private void y0(j p0) {
        boolean var1 = p0.h();
        if (var1) {
            boolean var2 = p0.isDirectory();
            if (var2) {
                return;
            }
            b var3 = c.h();
            b var4 = var3.d("LLISTCH1");
            StringBuilder var5 = new StringBuilder();
            boolean var6 = p0.isDirectory();
            var5.append(var6);
            var5.append(":");
            boolean var7 = p0.h();
            var5.append(var7);
            String var8 = var5.toString();
            b var9 = var4.g(var8);
            var9.h();
            a.m("file is not directory");
            return;
        }
        b var10 = i.g("LLISTCH0");
        StringBuilder var11 = new StringBuilder("Location = ");
        i var12 = this.u();
        String var13 = var12.A();
        var11.append(var13);
        String var14 = var11.toString();
        b var15 = var10.g(var14);
        var15.h();
        e.n();
        return;
    }

    private void z0() {
        this.i.clear();
        this.k.clear();
        this.j = false;
        return;
    }

    private void z1(List p0, o0 p1) {
        File var1 = new File("/storage/emulated");
        boolean var2 = var1.exists();
        if (var2) {
            t var3 = new t(this, var1, p1);
            boolean var4 = p0.add(var3);
        }
        return;
    }

    public j A(String p0) {
        File var1 = new File(p0);
        t var2 = new t(this, var1, null);
        boolean var3 = t.K();
        if (var3) {
            boolean var4 = var2.R0();
            if (var4) {
                j var5 = this.P0(var2, p0);
                if (var5 != null) {
                    return var5;
                }
            }
        }
        return var2;
    }

    public void A0(t p0, t p1, c p2, i p3) {
        boolean var1 = p0.isDirectory();
        if (var1) {
            boolean var2 = p1.h();
            if (!var2) {
                String var3 = p1.v();
                boolean var4 = var3.endsWith("com.cxinventor.file.explorer");
                if (var4) {
                    String var5 = p1.t0();
                    boolean var6 = "/Android/data/com.cxinventor.file.explorer".equals(var5);
                    if (var6) {
                        Context var7 = this.p();
                        File var8 = h.u(var7);
                        String var9 = p1.v();
                        j var10 = this.A(var9);
                        boolean var11 = var10.h();
                        if (var11) { break; }
                        boolean var12 = this.N(var10);
                    } else {
                        boolean var13 = this.N(p1);
                    }
                }
            }
            List var14 = this.e0(p0);
            Iterator var15 = var14.iterator();
            boolean var16 = var15.hasNext();
            if (var16) {
                Object var17 = var15.next();
                String var18 = p1.v();
                String var19 = var17.s();
                String var20 = h1.R(var18, var19);
                j var21 = this.A(var20);
                this.A0(var17, var21, p2, p3);
                continue;
            }
            return;
        }
        this.L(p0, p1, p2, p3);
        return;
    }

    public InputStream B(String p0, String p1, String p2) {
        j var1 = this.A(p1);
        String var2 = var1.m();
        String var3 = var1.B0();
        String var4 = var1.r();
        InputStream var5 = this.h1(var3, var4, var2);
        return var5;
    }

    public boolean C(j p0) {
        if (p0 == null) {
            b.f();
            return true;
        }
        boolean var1 = p0.Z();
        if (var1) {
            boolean var2 = t.H0();
            if (var2) {
                return true;
            }
            return false;
        }
        return true;
    }

    public t C0(File p0, o0 p1, boolean p2) {
        t var1 = new t(this, p0, p1, p2);
        return var1;
    }

    public List D(j p0, i$f p1) {
        this.y0(p0);
        boolean var1 = p0.d0();
        if (var1) {
            boolean var2 = p0.f1();
            if (!var2) {
                List var3 = n.J(this, p0);
                return var3;
                b var5 = c.h();
                b var6 = var5.b("listchildren local document runtime");
                b var7 = var6.l(var4);
                var7.h();
                List var8 = this.v1(var3);
                j var10 = j.G();
                o0 var11 = var6.s0();
                boolean var12 = var10.E0(var11);
                if (var12) {
                    boolean var13 = var6.Q0();
                    if (var13) {
                        Context var14 = this.p();
                        n var15 = n.b(var14);
                        Context var16 = this.p();
                        boolean var17 = var15.c(var16, var6);
                        if (var17) {
                            Context var18 = this.p();
                            n var19 = n.b(var18);
                            Context var20 = this.p();
                            var19.e(var20);
                            Uri var21 = var6.o1();
                        }
                    }
                }
                var9.printStackTrace();
                List var22 = this.v1(var8);
                return var22;
            }
        }
        boolean var23 = t.i1();
        if (var23) {
            i var24 = p0.G();
            boolean var25 = i.Z(var24);
            if (var25) {
                if (this.n != null) {
                    String var26 = p0.v();
                    boolean var27 = this.n.contains(var26);
                    if (var27) {
                    } else {
                        if (p1 != i$f.X) { break; }
                    }
                }
                List var28 = this.w1(p0);
                if (var28 != null) {
                    int var29 = var28.size();
                    if (var29 != 0) {
                        return var28;
                    }
                }
            }
        }
        List var30 = this.v1(p0);
        return var30;
    }

    public t D0(o0 p0, q0 p1) {
        File var1 = new File(p1.a);
        t var2 = new t(this, var1, p0, p1.b, false, true, true, p1.d, r9, p1.c, r11);
        if (p1.f != null) {
            long var3 = p1.f.longValue();
            var2.Z0(var3, p1);
        }
        return var2;
    }

    public int E(String p0, String p1) {
        j var1 = this.A(p1);
        String var2 = var1.m();
        int var3 = this.g1(p0, p1, var2);
        return var3;
    }

    public String F(j p0) {
        if (p0 == null) {
            return null;
        }
        i var1 = this.u();
        if (var1 == i.B0) {
            boolean var2 = p0.c();
            if (!var2) {
                c0 var3 = p0.x();
                if (c0.n0 != var3) {
                    return null;
                }
            }
        }
        String var4 = e0.d0(p0);
        return var4;
    }

    public void F0(j p0) {
        boolean var1 = p0.isDirectory();
        if (var1) {
            List var2 = this.e0(p0);
            Iterator var3 = var2.iterator();
            boolean var4 = var3.hasNext();
            if (var4) {
                Object var5 = var3.next();
                this.F0(var5);
                continue;
            }
            this.Q(p0);
            return;
        }
        this.Q(p0);
        return;
    }

    public void G(j p0) {
        b.g("not support delete file recursively");
        return;
    }

    public InputStream H(j p0, long p1) {
        boolean var1 = p0.d0();
        if (var1) {
            Context var2 = this.p();
            InputStream var3 = n.t(var2, p0, p1, r11);
            boolean var4 = p0.R0();
            if (var4) {
                long var5 = p0.i();
                s$e var6 = new s$e(var3, var5, r5, p1, r7);
                return var6;
                continue;
            } else {
                return var3;
            }
            InputStream var10 = this.S0(var8, p1, r5);
            return var10;
            continue;
        }
        boolean var12 = p0.U0();
        if (var12) {
            c var13 = c.t();
            String var14 = p0.v();
            InputStream var15 = var13.s(var14, p1, r5);
            boolean var16 = p0.R0();
            if (var16) {
                long var17 = p0.i();
                s$e var18 = new s$e(var15, var17, r3, p1, r5);
                return var18;
            }
            return var15;
        }
        InputStream var19 = this.S0(p0, p1, r5);
        return var19;
        g.m(var7);
        return null;
        j var20 = j.G();
        boolean var21 = var20.q0();
        if (var21) {
            n0 var22 = n0.Y();
            String var23 = var7.v();
            boolean var24 = var22.m(var23);
            if (var24) {
                Context var25 = this.p();
                boolean var26 = j.l(var25);
                if (var26) {
                    n0 var27 = n0.Y();
                    FileInputStream var28 = var27.w(var7, p1, r5);
                } else {
                    n0 var29 = n0.Y();
                    FileInputStream var30 = var29.z(var7, p1, r5);
                }
                if (var30 != null) {
                    return var30;
                }
            }
        }
        j var31 = d.c("getInputStream", var8, false);
        if (var31 != null) {
            throw var31;
        }
        t var32 = new t(var8);
        throw var32;
    }

    public void H0(i p0) {
        int var1 = this.i.size();
        if (var1 == 0) {
            return;
        } else {
            ArrayList var3 = new ArrayList(this.i);
            this.z0();
            int var4 = var3.size();
            Context var5 = this.p();
            r0.b(var5, var3, p0);
            Context var6 = this.p();
            int var7 = r0.c(var6, var3, true, p0);
            this.K0(var3, var4, p0);
            return;
        }
        throw var2;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        p2.H();
        p2.W(true, null);
        return;
    }

    public boolean J() {
        return false;
    }

    public void J0() {
        int var1 = this.i.size();
        if (var1 == 0) {
            return;
        } else {
            ArrayList var3 = new ArrayList(this.i);
            this.z0();
            boolean var4 = t.T();
            if (!var4) {
                boolean var5 = t.S();
                if (!var5) { break; }
            }
            Context var6 = this.p();
            r0.f(var6, var3);
            int var7 = var3.size();
            if (var7 == 0) {
            } else {
                this.I0(var3);
                int var8 = var3.size();
                if (var8 > 0) {
                    s$d var9 = new s$d(this, var3, 500L, r3);
                    o var10 = var9.h(new Long[0]);
                }
            }
            return;
        }
        throw var2;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        if (!var1) {
            j var2 = this.N1(p0);
            boolean var3 = var2.h();
            if (var3) {
                boolean var4 = var2.isDirectory();
                boolean var5 = p0.isDirectory();
                if (var4 != var5) {
                }
                f var6 = new f(true);
                throw var6;
            }
            boolean var7 = p0.a0();
            if (var7) {
                InputStream var8 = p1.b();
                if (var8 != null) {
                    c var9 = c.t();
                    String var10 = p0.v();
                    OutputStream var11 = var9.v(var10, false);
                    BufferedOutputStream var12 = new BufferedOutputStream(var11, 8192);
                    long var13 = j0.c(var8, var12, p3, r18, p7, p8);
                    var12.close();
                    if (p4 != null) {
                        long var14 = p4.longValue();
                        if ("location:" >= 0) {
                            long var15 = p4.longValue();
                            boolean var16 = this.d(p0, var15, "location:");
                        } else {
                            boolean var19 = this.r1(p0);
                            if (var19) {
                                StringBuilder var20 = new StringBuilder("what case is this? : ");
                                String var21 = p0.v();
                                var20.append(var21);
                                String var22 = var20.toString();
                                b.e(var22);
                                String var23 = p0.v();
                                j var24 = this.A(var23);
                                this.Q1(var24, false, false, false, true);
                                continue;
                            } else {
                                var8.close();
                                var27.printStackTrace();
                            }
                        }
                    }
                    String var30 = p0.s();
                    boolean var31 = h1.N(var30);
                    if (!var31) {
                        n var32 = new n("shizuku write file error 1", var18);
                        throw var32;
                    }
                    j var33 = d.a("shizuku write file error 2", var18);
                    throw var33;
                    if (0 != 0) {
                        0.close();
                    }
                    var8.close();
                    var34.printStackTrace();
                    throw var17;
                }
                a.m("null inputstream");
                return;
            }
            boolean var35 = p0.Z();
            if (!var35) {
                InputStream var36 = p1.b();
                if (var36 == null) {
                    if ((p1 instanceof i$e)) {
                        b var37 = l.d("NULL INPUTSTREAM");
                        StringBuilder var38 = new StringBuilder("location:");
                        o0 var39 = p1.d();
                        String var40 = var39.k();
                        var38.append(var40);
                        String var41 = var38.toString();
                        b var42 = var37.g(var41);
                        var42.h();
                    } else {
                        b var43 = l.d("NULL INPUTSTREAM");
                        Class var44 = p1.getClass();
                        String var45 = var44.getName();
                        b var46 = var43.g(var45);
                        var46.h();
                    }
                    a.m("null inputstream");
                    return;
                }
                File var47 = p0.w0();
                FileOutputStream var48 = new FileOutputStream(var47);
                BufferedOutputStream var49 = new BufferedOutputStream(var48, 8192);
                long var50 = j0.c(var36, var49, p3, r18, p7, p8);
                if (p6) {
                    boolean var51 = this.n0();
                    if (var51) {
                        FileDescriptor var52 = var48.getFD();
                        var52.sync();
                    } else {
                        var49.close();
                        i var56 = this.u();
                        if (var56 == i.x0) {
                            if (p6) {
                                j var57 = this.N1(p0);
                                boolean var58 = var57.h();
                                if (var58) { break; }
                                b var59 = c.h();
                                b var60 = var59.f();
                                b var61 = var60.b("written file not found 1");
                                var61.h();
                            } else {
                                i var65 = this.u();
                                boolean var66 = i.u0(var65);
                                if (p4 == null) { break; }
                                long var67 = p4.longValue();
                                if (var65 < 0) { break; }
                                long var68 = p4.longValue();
                                boolean var69 = this.d(p0, var68, p1);
                                String var70 = p0.v();
                                j var71 = this.A(var70);
                                this.Q1(var71, false, false, false, true);
                                j var72 = d.a("write file error 3", var54);
                                throw var72;
                            }
                        }
                    }
                }
                boolean var73 = this.x0();
                if (var73) {
                    boolean var74 = this.t1(p0);
                    if (var74) {
                        n0 var75 = n0.Y();
                        FileOutputStream var76 = var75.D(p0, false);
                        if (var76 != null) {
                            BufferedOutputStream var77 = new BufferedOutputStream(var76, 8192);
                            long var78 = j0.c(var36, var77, p3, r18, p7, p8);
                            var77.close();
                            if (p4 != null) {
                                long var79 = p4.longValue();
                                if (var77 < 0) { break; }
                                n0 var80 = n0.Y();
                                String var81 = p0.v();
                                long var82 = p4.longValue();
                                var80.U(var81, var82, "location:");
                            }
                            if (p5 != null) {
                                n0 var83 = n0.Y();
                                String var84 = p0.v();
                                var83.V(var84, p5);
                            }
                            var36.close();
                            var85.printStackTrace();
                        } else {
                            String var87 = p0.s();
                            boolean var88 = h1.N(var87);
                            if (!var88) {
                                n var89 = new n("write file error 1", var55);
                                throw var89;
                            }
                            j var90 = d.a("write file error 2", var55);
                            throw var90;
                        }
                    }
                }
                if (var49 != null) {
                    var49.close();
                }
                var36.close();
                var91.printStackTrace();
                throw var53;
            }
            n.Q(this, p0, p1, p3, "null inputstream", p4, p6, p7, p8);
            i var92 = this.u();
            if (var92 == i.x0) {
                if (p6) {
                    j var93 = this.N1(p0);
                    boolean var94 = var93.h();
                    if (!var94) {
                        String var95 = p0.s();
                        String var96 = h1.b(var95);
                        String var97 = p0.K();
                        String var98 = h1.R(var97, var96);
                        o0 var99 = p0.s0();
                        j var100 = this.O0(var98, var99);
                        boolean var101 = var100.h();
                        if (!var101) {
                            StringBuilder var102 = new StringBuilder("validfat:");
                            String var103 = var100.s();
                            boolean var104 = h1.N(var103);
                            var102.append(var104);
                            String var105 = var102.toString();
                            b var106 = c.h();
                            b var107 = var106.f();
                            b var108 = var107.b("written file not found 2");
                            b var109 = var108.g(var105);
                            var109.h();
                        }
                    }
                }
            }
            if (p4 != null) {
                long var110 = p4.longValue();
                if (var109 >= 0) {
                    long var111 = p4.longValue();
                    boolean var112 = this.d(p0, var111, "written file not found 2");
                }
            }
            boolean var113 = m.k();
            if (var113) {
                String var114 = p0.v();
                j var115 = this.A(var114);
                this.Q1(var115, false, false, false, true);
            }
            return;
        }
        b var116 = i.g("!! WRITE FILE ALREADY EXISTS !!");
        StringBuilder var117 = new StringBuilder("location:");
        i var118 = p0.G();
        String var119 = var118.A();
        var117.append(var119);
        String var120 = var117.toString();
        b var121 = var116.g(var120);
        var121.h();
        // ... (3 additional opcodes)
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

    public void L0(j p0, List p1, boolean p2, String p3, boolean p4, h p5) {
        List var1 = e0.k(p1, p3, p4, true);
        p5.c0(var1, p2);
        return;
    }

    public List L1(j p0) {
        ArrayList var1 = new ArrayList();
        InputStream var2 = this.H(p0, 0L, r5);
        InputStreamReader var3 = new InputStreamReader(var2);
        BufferedReader var4 = new BufferedReader(var3);
        String var5 = var4.readLine();
        if (var5 != null) {
            boolean var6 = var5.isEmpty();
            if (var6) { continue; }
            boolean var7 = var1.add(var5);
            continue;
        } else {
            var4.close();
            return var1;
            continue;
        }
        b var14 = c.h();
        b var15 = var14.f();
        b var16 = var15.d("DOT_HIDDEN READ ERROR");
        b var17 = var16.l(var9);
        var17.h();
        if (var4 != null) {
            var4.close();
        }
        return var4;
        if (var4 != null) {
            var4.close();
        }
        throw var8;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var2 = p0.U0();
        if (var2) {
            long var3 = p0.i();
            boolean var4 = p0.isDirectory();
            c var5 = c.t();
            String var6 = p0.v();
            String var7 = p1.v();
            boolean var8 = var5.J(var6, var7);
            if (!var8) {
                this.J1(p0, p1, null);
            }
            if (p3 != null) {
                p3.a(var3, r10, var3, r10);
            }
            boolean var9 = this.r1(p0);
            if (var9) {
                this.P1(p0, var4, true);
            }
            boolean var10 = this.r1(p1);
            if (!var10) { break; }
            boolean var11 = this.F1(p0);
            String var12 = p1.v();
            j var13 = this.A(var12);
            this.Q1(var13, false, var11, true, false);
            return;
        }
        boolean var14 = this.V1(p0, p1);
        if (!var14) {
            long var15 = p0.i();
            boolean var16 = p0.isDirectory();
            boolean var17 = t.O0();
            if (var17) {
                String var18 = p0.B0();
                Path var19 = Paths.get(var18, new String[0]);
                String var20 = p1.B0();
                Path var21 = Paths.get(var20, new String[0]);
                if (var19 != null) {
                    if (var21 != null) {
                        FileSystem var22 = var19.getFileSystem();
                        FileSystem var23 = var21.getFileSystem();
                        boolean var24 = var22.equals(var23);
                        if (!var24) {
                            b.f();
                        } else {
                            Path var26 = Files.move(var19, var21, new CopyOption[0]);
                            boolean var29 = t.e();
                            if (var29) {
                                boolean var30 = this.p1(var27);
                                if (!var30) { break; }
                                boolean var31 = s.m1(p1);
                                if (var31) { break; }
                                boolean var32 = s.m1(p0);
                                if (!var32) { break; }
                            } else {
                                boolean var33 = t.K();
                                if (!var33) { break; }
                                boolean var34 = this.p1(var27);
                                if (!var34) { break; }
                                boolean var35 = p1.R0();
                                if (var35) { break; }
                                boolean var36 = p0.R0();
                                if (!var36) { break; }
                                boolean var37 = t.K();
                                if (!var37) { break; }
                                boolean var38 = this.p1(var27);
                                if (!var38) { break; }
                                boolean var39 = s.l1(p0);
                                if (var39) { break; }
                                boolean var40 = s.l1(p1);
                                if (!var40) { break; }
                                boolean var41 = p0.isDirectory();
                                if (!var41) { break; }
                            }
                            boolean var42 = p0.isDirectory();
                            if (var42) {
                                this.E1(p0, p1, p2, p3);
                            } else {
                                this.D1(p0, p1, p2, p3);
                                var27.printStackTrace();
                                File var43 = p0.w0();
                                File var44 = p1.w0();
                                boolean var45 = var43.renameTo(var44);
                                if (var45) { break; }
                                this.J1(p0, p1, var27);
                                File var46 = p0.w0();
                                File var47 = p1.w0();
                                boolean var48 = var46.renameTo(var47);
                                if (var48) { break; }
                                this.J1(p0, p1, null);
                                b var49 = c.h();
                                b var50 = var49.f();
                                b var51 = var50.b("moveFile InvalidPath");
                                b var52 = var51.l(var25);
                                StringBuilder var53 = new StringBuilder("retry success=");
                                var53.append(true);
                                String var54 = var53.toString();
                                b var55 = var52.g(var54);
                                var55.h();
                                File var56 = p0.w0();
                                File var57 = p1.w0();
                                boolean var58 = var56.renameTo(var57);
                                if (var58) { break; }
                                this.J1(p0, p1, null);
                                if (p3 == null) { break; }
                                p3.a(var15, r10, var15, r10);
                                boolean var59 = this.F1(p0);
                                this.P1(p0, var16, true);
                                j var60 = this.N1(p1);
                                this.Q1(var60, false, var59, true, false);
                            }
                        }
                    }
                }
            }
            return;
        }
        this.C1(this, p0, p1, p2, p3);
        return;
    }

    public boolean M1(j p0) {
        String var1 = p0.K();
        String var2 = h1.R(var1, ".hidden");
        j var3 = this.A(var2);
        boolean var4 = var3.h();
        if (!var4) {
            return false;
        }
        List var5 = this.L1(var3);
        if (var5 == null) {
            return false;
        }
        OutputStream var6 = this.c(var2, false);
        OutputStreamWriter var7 = new OutputStreamWriter(var6);
        Iterator var8 = var5.iterator();
        boolean var9 = var8.hasNext();
        if (var9) {
            Object var10 = var8.next();
            if (1 == 0) {
                var7.write("\n");
            } else {
                String var13 = p0.s();
                boolean var14 = var10.equals(var13);
                if (var14) { continue; }
                var7.write(var10);
                if (1 == 0) { continue; }
                continue;
                var7.close();
                return true;
            }
        }
        var12.printStackTrace();
        if (var7 != null) {
            var7.close();
        }
        return false;
        if (var7 != null) {
            var7.close();
        }
        throw var11;
    }

    public boolean N(j p0) {
        boolean var1 = p0.h();
        if (var1) {
            return false;
        }
        boolean var2 = p0.U0();
        if (var2) {
            c var3 = c.t();
            String var4 = p0.v();
            boolean var5 = var3.o(var4);
            return var5;
        }
        boolean var6 = p0.Z();
        if (!var6) {
            File var7 = p0.w0();
            boolean var8 = var7.mkdir();
            if (var8) {
                this.s0(p0, false, true);
            }
            if (!var8) {
                boolean var9 = this.x0();
                if (var9) {
                    boolean var10 = this.t1(p0);
                    if (var10) {
                        n0 var11 = n0.Y();
                        String var12 = p0.v();
                        boolean var13 = var11.i(var12);
                        return var13;
                    }
                }
            }
            return var8;
        }
        boolean var14 = this.B0(p0);
        return var14;
        return false;
    }

    public InputStream N0(String p0) {
        Context var1 = this.p();
        byte[] var2 = v.k(var1, p0, null);
        if (var2 != null) {
            ByteArrayInputStream var3 = new ByteArrayInputStream(var2);
            return var3;
        }
        String var4 = this.K1(MediaStore$Audio$Media.EXTERNAL_CONTENT_URI, var3, "_data = ?", var3, 0);
        if (var4 != null) {
            String var5 = this.K1(MediaStore$Audio$Albums.EXTERNAL_CONTENT_URI, var4, "_id = ? AND album_art IS NOT NULL", var4, 0);
        } else {
        }
        if (0 != 0) {
            boolean var6 = 0.isEmpty();
            if (!var6) {
                j var7 = this.A(null);
                boolean var8 = var7.h();
                if (var8) {
                    InputStream var9 = this.B1(null);
                    return var9;
                }
            }
        }
        return null;
    }

    public j N1(t p0) {
        String var1 = p0.w();
        File var2 = new File(var1);
        o0 var3 = p0.s0();
        boolean var4 = p0.W0();
        t var5 = this.C0(var2, var3, var4);
        var5.k0(p0);
        boolean var6 = t.K();
        if (var6) {
            boolean var7 = var5.R0();
            if (var7) {
                j var8 = this.P0(var5, var1);
                if (var8 != null) {
                    return var8;
                }
            }
        }
        return var5;
    }

    public boolean O(j p0) {
        boolean var1 = p0.h();
        if (var1) {
            return false;
        }
        boolean var2 = p0.U0();
        if (var2) {
            c var3 = c.t();
            String var4 = p0.v();
            boolean var5 = var3.p(var4);
            return var5;
        }
        boolean var6 = p0.Z();
        if (!var6) {
            File var7 = p0.w0();
            boolean var8 = var7.createNewFile();
            if (var8) {
                String var9 = p0.v();
                j var10 = this.A(var9);
                this.Q1(var10, false, false, false, true);
                return var8;
            } else {
                return var8;
            }
            boolean var12 = this.x0();
            if (var12) {
                boolean var13 = this.t1(p0);
                if (var13) {
                    n0 var14 = n0.Y();
                    String var15 = p0.v();
                    boolean var16 = var14.h(var15);
                    return var16;
                }
            }
            var11.printStackTrace();
            return false;
        }
        Uri var17 = n.d(this, p0, false);
        if (var17 != null) {
            String var18 = p0.v();
            j var19 = this.A(var18);
            this.Q1(var19, false, false, false, true);
            return true;
        }
        return false;
    }

    public j O0(String p0, o0 p1) {
        File var1 = new File(p0);
        t var2 = this.C0(var1, p1, false);
        return var2;
    }

    public boolean P() {
        return false;
    }

    public void Q(j p0) {
        boolean var1 = p0.U0();
        if (var1) {
            boolean var2 = p0.isDirectory();
            c var3 = c.t();
            String var4 = p0.v();
            boolean var5 = var3.q(var4);
            if (!var5) {
                p0.h1();
                boolean var6 = p0.h();
                if (var6) {
                    a.m("Shizuku.delete failed.");
                    return;
                }
                t var7 = new t("Shizuku.delete failed : not exist");
                throw var7;
            }
            boolean var8 = this.r1(p0);
            if (!var8) { break; }
            this.P1(p0, var2, false);
            return;
        }
        boolean var9 = p0.Z();
        if (!var9) {
            boolean var10 = p0.isDirectory();
            if (var10) {
                File var11 = p0.w0();
                String[] var12 = var11.list();
                if (var12 != null) {
                    if (var12.length <= 0) {
                    } else {
                        k var13 = new k("File.delete directory that has children");
                        throw var13;
                    }
                }
            }
            boolean var14 = t.O0();
            if (var14) {
                String var15 = p0.B0();
                Path var16 = Paths.get(var15, new String[0]);
                Files.delete(var16);
                continue;
            } else {
                File var19 = p0.w0();
                boolean var20 = var19.delete();
            }
            boolean var21 = m.d();
            if (var21) {
                if (var20) {
                    File var22 = p0.w0();
                    boolean var23 = var22.exists();
                    if (var23) {
                        File var24 = e0.z(var22);
                        boolean var25 = var22.renameTo(var24);
                        if (var25) {
                            boolean var26 = var24.delete();
                        }
                    }
                }
            }
            if (!var20) {
                boolean var27 = this.x0();
                if (var27) {
                    boolean var28 = this.t1(p0);
                    if (var28) {
                        n0 var29 = n0.Y();
                        String var30 = p0.v();
                        boolean var31 = var29.j(var30);
                        if (var31) {
                        } else {
                            p0.h1();
                            boolean var32 = p0.h();
                            if (var32) {
                                i var33 = p0.G();
                                if (var33 != i.B0) { break; }
                                boolean var34 = p0.f();
                                if (!var34) { break; }
                                w var35 = new w("Read only system file.delete failed");
                                throw var35;
                                if (0 == 0) { break; }
                                String var36 = 0.getMessage();
                                StringBuilder var37 = new StringBuilder("File.delete failed dir=:");
                                var37.append(var10);
                                var37.append(":");
                                var37.append(var36);
                                String var38 = var37.toString();
                                j var39 = new j(var38, null);
                                throw var39;
                                StringBuilder var40 = new StringBuilder("File.delete failed dir=");
                                var40.append(var10);
                                var40.append(",exists=true");
                                String var41 = var40.toString();
                                j var42 = new j(var41);
                                throw var42;
                            }
                            t var43 = new t("File.delete failed : File not exist");
                            throw var43;
                            this.P1(p0, var10, false);
                            return;
                            n.g(this, p0);
                            boolean var44 = t.F0();
                            if (!var44) {
                                boolean var45 = p0.isDirectory();
                                this.P1(p0, var45, false);
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public InputStream Q0(String p0) {
        String var1 = this.U0(p0, false);
        if (var1 == null) {
            Object var2 = this.h.put(p0, Boolean.FALSE);
            InputStream var3 = this.B1(p0);
            return var3;
        }
        Object var4 = this.h.put(p0, Boolean.TRUE);
        InputStream var5 = this.B1(var1);
        return var5;
    }

    public boolean R(j p0, j p1) {
        boolean var1 = e0.U(p0);
        if (var1) {
            boolean var2 = e0.U(p1);
            if (!var2) {
            } else {
                boolean var3 = t.T0(p0, p1);
                return var3;
            }
        }
        b.f();
        i var4 = p0.G();
        i var5 = p1.G();
        if (var4 == var5) {
            return true;
        }
        return false;
    }

    public void U1(j p0) {
        ArrayList var1 = new ArrayList();
        String var2 = p0.v();
        i var3 = p0.G();
        String var4 = var3.C();
        int var5 = p0.C();
        long var6 = p0.j();
        d var7 = new d(var2, var4, var5, var6, r6, false, false, false, true, false, 0);
        boolean var8 = var1.add(var7);
        this.T1(var1, false, 10000);
        return;
    }

    public InputStream X0(String p0) {
        Context var1 = this.p();
        float var2 = v.s(var1);
        File var3 = new File(p0);
        ParcelFileDescriptor var4 = ParcelFileDescriptor.open(var3, 268435456);
        if (var4 == null) {
            return null;
        }
        Bitmap var5 = s.W0(var4, (var2 * 1124073472), (var2 * 1124073472));
        if (var5 == null) {
            return null;
        }
        ByteArrayOutputStream var6 = new ByteArrayOutputStream(32768);
        boolean var7 = var5.compress(Bitmap$CompressFormat.PNG, 0, var6);
        var5.recycle();
        byte[] var8 = var6.toByteArray();
        ByteArrayInputStream var9 = new ByteArrayInputStream(var8);
        return var9;
        return null;
    }

    public ParcelFileDescriptor Y0(t p0) {
        boolean var1 = p0.a0();
        if (var1) {
            c var2 = c.t();
            String var3 = p0.v();
            ParcelFileDescriptor var4 = var2.x(var3);
            return var4;
        } else {
            boolean var6 = p0.Z();
            if (!var6) {
                File var7 = p0.w0();
                ParcelFileDescriptor var8 = ParcelFileDescriptor.open(var7, 805306368);
                return var8;
            }
            Context var9 = this.p();
            ParcelFileDescriptor var10 = n.w(var9, p0);
            return var10;
        }
        g.m(var5);
        return null;
    }

    public void Z(Context p0, o0 p1) {
        super.Z(p0, p1);
        boolean var1 = t.Z1();
        if (var1) {
            n var2 = new n(p0);
            this.l = var2;
        }
        if (p1 != o0.e) {
            i var3 = p1.d();
            boolean var4 = i.Z(var3);
            if (!var4) { break; }
        }
        HashSet var5 = new HashSet();
        this.n = var5;
        Iterator var6 = s.v.iterator();
        boolean var7 = var6.hasNext();
        if (var7) {
            Object var8 = var6.next();
            String var9 = o0.e.e();
            String var10 = h1.Q(var9, var8);
            boolean var11 = this.n.add(var10);
            continue;
        }
        HashSet var12 = new HashSet();
        this.o = var12;
        Iterator var13 = s.x.iterator();
        boolean var14 = var13.hasNext();
        if (var14) {
            Object var15 = var13.next();
            String var16 = o0.e.e();
            String var17 = h1.Q(var16, var15);
            boolean var18 = this.o.add(var17);
            continue;
        }
        if (p1 != o0.f) {
            i var19 = p1.d();
            boolean var20 = i.Z(var19);
            if (!var20) { break; }
        }
        if (this.n == null) {
            HashSet var21 = new HashSet();
            this.n = var21;
        }
        j var22 = j.G();
        boolean var23 = var22.t0();
        if (var23) {
            String var24 = o0.f.e();
            boolean var25 = TextUtils.isEmpty(var24);
            if (!var25) {
                Iterator var26 = s.w.iterator();
                boolean var27 = var26.hasNext();
                if (var27) {
                    Object var28 = var26.next();
                    String var29 = o0.f.e();
                    String var30 = h1.Q(var29, var28);
                    boolean var31 = this.n.add(var30);
                    continue;
                }
            }
        }
        return;
    }

    public boolean a() {
        return true;
    }

    public void b() {
        return;
    }

    public boolean b0() {
        return true;
    }

    public OutputStream c(String p0, boolean p1) {
        j var1 = this.A(p0);
        boolean var2 = var1.a0();
        if (var2) {
            c var3 = c.t();
            OutputStream var4 = var3.v(p0, p1);
            return var4;
        }
        boolean var5 = var1.Z();
        if (var5) {
            OutputStream var6 = n.u(this, var1, p1);
            return var6;
            y5.p(var7);
            return null;
        }
        boolean var8 = this.x0();
        if (var8) {
            boolean var9 = this.t1(var1);
            if (var9) {
                boolean var10 = var1.h();
                s$c var11 = new s$c(this, var1, p1, (var10 ^ var10));
                return var11;
                n0 var12 = n0.Y();
                FileOutputStream var13 = var12.D(var1, p1);
                if (var13 != null) {
                    return var13;
                }
                FileNotFoundException var14 = new FileNotFoundException("failed to open outputstream using root");
                throw var14;
            }
        }
        boolean var15 = var1.h();
        s$c var16 = new s$c(this, var1, p1, (var15 ^ var15));
        return var16;
    }

    public boolean d(j p0, long p1) {
        if (r3 < 0) {
            return false;
        }
        if (!(p0 instanceof t)) {
            return false;
        }
        boolean var1 = p0.U0();
        if (var1) {
            c var2 = c.t();
            String var3 = p0.v();
            boolean var4 = var2.K(var3, p1, r7);
            if (var4) {
                p0.d1(p1, r7);
            }
            return var4;
        }
        File var5 = p0.w0();
        boolean var6 = var5.setLastModified(p1, r7);
        if (var6) {
            p0.i0();
            return var6;
        } else {
            return var6;
        }
        b var8 = c.h();
        b var9 = var8.f();
        b var10 = var9.d("set last modified");
        b var11 = var10.l(var7);
        StringBuilder var12 = new StringBuilder("base:");
        o0 var13 = p0.s0();
        String var14 = var13.k();
        var12.append(var14);
        String var15 = var12.toString();
        b var16 = var11.g(var15);
        var16.h();
        return false;
    }

    public int g1(String p0, String p1, String p2) {
        boolean var1 = p2.startsWith("image");
        if (var1) {
            Object var2 = this.h.get(p1);
            if (var2 != null) {
                boolean var3 = var2.booleanValue();
                if (var3 == 1) {
                    a var4 = new a(p1);
                    int var5 = var4.l("Orientation", 0);
                    return var5;
                }
            }
        }
        return -1;
    }

    public InputStream h1(String p0, String p1, String p2) {
        if (p1 != null) {
            String var1 = p1.toLowerCase();
        } else {
        }
        c0 var2 = d0.h(null);
        if (c0.X != var2) {
            boolean var3 = p2.startsWith("audio");
            if (var3) {
            } else {
                if (c0.Z != var2) {
                    boolean var4 = p2.startsWith("video");
                    if (var4) {
                    } else {
                        if (c0.n0 != var2) {
                            boolean var5 = p2.startsWith("image");
                            if (var5) {
                            } else {
                                if (c0.A0 == var2) { break; }
                                boolean var6 = p2.equals("application/vnd.android.package-archive");
                                if (!var6) { break; }
                                if (c0.v0 != var2) { break; }
                                boolean var7 = t.u1();
                                if (!var7) { break; }
                                InputStream var8 = this.X0(p0);
                                boolean var9 = "epub".equals(null);
                                if (!var9) { break; }
                                Context var10 = this.p();
                                InputStream var11 = c.c(var10, p0);
                                if (var11 != null) { break; }
                                InputStream var12 = b.n();
                                InputStream var13 = this.i1(p0);
                                Context var14 = this.p();
                                InputStream var15 = b.r(var14, p0);
                            }
                        }
                        boolean var16 = d0.Z(null);
                        if (var16) {
                            Context var17 = this.p();
                            float var18 = v.s(var17);
                            InputStream var19 = this.Q0(p0);
                            InputStream var20 = c.e(var19, (var18 * 1124073472));
                            if (var20 != null) { break; }
                            InputStream var21 = b.n();
                        } else {
                            InputStream var22 = this.Q0(p0);
                            InputStream var23 = this.j1(p0);
                            InputStream var24 = this.N0(p0);
                        }
                    }
                }
            }
        }
        if (var24 == null) {
            InputStream var25 = b.n();
        }
        return var25;
    }

    public boolean k1() {
        int var1 = this.i.size();
        if (var1 > 0) {
        } else {
        }
        return false;
        throw var2;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.R1(p0, p1, p2, p3, p4, p5);
        return;
    }

    public void o0(String p0, long p1) {
        j var1 = this.A(p0);
        boolean var2 = var1.Z();
        if (!var2) {
            RandomAccessFile var3 = new RandomAccessFile(p0, "rw");
            var3.setLength(p1, r5);
            var3.close();
            return;
            var3.close();
            throw var4;
        }
        n.P(this, var1, p1, r5);
        return;
        y5.p(var5);
        return;
    }

    public long q() {
        i var1 = this.u();
        int var2 = var1.ordinal();
        switch (s$b.a[var2]) { /* cases omitted */ }
        StringBuilder var3 = new StringBuilder("freespace not reachable : ");
        i var4 = this.u();
        String var5 = var4.A();
        var3.append(var5);
        String var6 = var3.toString();
        b.g(var6);
        StringBuilder var7 = new StringBuilder("INVALID GETFREESPACE CALL FOR LOCATOIN : ");
        i var8 = this.u();
        var7.append(var8);
        String var9 = var7.toString();
        s.r.severe(var9);
        j var10 = new j();
        throw var10;
        String var11 = this.y();
        boolean var12 = TextUtils.isEmpty(var11);
        if (!var12) {
            s1 var13 = this.c1();
            if (var13 != null) {
                if (r5 != 0) {
                    if (var13 >= 0) {
                        return var13.d;
                    }
                }
            }
        }
        return -1L;
        return var9;
    }

    public List u1(j p0, boolean p1, long p2, long p3) {
        Context var1 = this.p();
        StringBuilder var2 = new StringBuilder("_data LIKE '");
        String var3 = p0.v();
        var2.append(var3);
        var2.append("/%'");
        String var4 = var2.toString();
        if (var3 > 0) {
            StringBuilder var5 = new StringBuilder();
            var5.append(var4);
            var5.append(" AND (_size > ");
            var5.append(p3, r2);
            var5.append(" OR _size IS NULL)");
            String var6 = var5.toString();
        }
        ContentResolver var7 = var1.getContentResolver();
        Uri var8 = w1.c("external");
        String[] var9 = s.T0();
        Cursor var10 = var7.query(var8, var9, var6, null, "_data asc");
        if (var10 == null) {
            return null;
        }
        int var11 = var10.getCount();
        if (var11 <= 0) {
            var10.close();
            return null;
        }
        ArrayList var12 = new ArrayList();
        o0 var13 = p0.s0();
        o var14 = new o();
        boolean var15 = var10.moveToNext();
        if (var15) {
            if (var15 > 0) {
                long var16 = var10.getLong(2);
                if (r19 == 0) { break; }
                if (r19 >= 0) { break; }
            } else {
                q0 var17 = this.E0(var13, var10, var14);
                if (0 == 0) { break; }
                boolean var18 = 0.a.equalsIgnoreCase(var17.a);
                if (!var18) { break; }
                if (var18 > 0) {
                    boolean var19 = var12.remove(null);
                } else {
                    continue;
                }
            }
            if (0 != 0) {
                boolean var20 = h1.I(null, var17.a);
                if (var20) {
                } else {
                    if (this.o != null) {
                        boolean var21 = this.o.contains(var17.a);
                        if (var21) {
                        } else {
                            continue;
                        }
                    }
                }
            }
            if (var17.a > 0) {
                if (var17.a < 0) {
                }
            }
            if (var3 > 0) {
                if (var17.a < 0) {
                }
            }
            if (!p1) {
                if (var17.b) {
                } else {
                }
            }
            if (1 == 0) {
                boolean var22 = var12.add(var17);
            }
            continue;
        }
        var10.close();
        return var12;
        return null;
    }

    public boolean v0(j p0) {
        String var1 = p0.K();
        String var2 = h1.R(var1, ".hidden");
        j var3 = this.A(var2);
        boolean var4 = var3.h();
        OutputStream var5 = this.c(var2, true);
        OutputStreamWriter var6 = new OutputStreamWriter(var5);
        if (var4) {
            var6.write("\n");
        } else {
            String var8 = p0.s();
            var6.write(var8);
            var6.close();
            return true;
        }
        boolean var10 = var3.isDirectory();
        if (var10) {
            b var11 = c.h();
            b var12 = var11.f();
            b var13 = var12.d(".hidden foder exists");
            String var14 = var3.v();
            b var15 = var13.g(var14);
            var15.h();
        }
        if (var6 != null) {
            var6.close();
        }
        return false;
        if (var6 != null) {
            var6.close();
        }
        throw var7;
    }

    public void y1(List p0, o0 p1) {
        Iterator var1 = s.t.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            File var4 = new File("/", var3);
            boolean var5 = var4.exists();
            if (!var5) { continue; }
            t var6 = new t(this, var4, p1);
            boolean var7 = p0.add(var6);
            continue;
        }
        return;
    }

    public s1 z() {
        i var1 = this.u();
        int var2 = var1.ordinal();
        switch (s$b.a[var2]) { /* cases omitted */ }
        StringBuilder var3 = new StringBuilder("not reachable storage space : ");
        i var4 = this.u();
        String var5 = var4.A();
        var3.append(var5);
        String var6 = var3.toString();
        b.g(var6);
        StringBuilder var7 = new StringBuilder("INVALID GETSTORAGESPACE CALL FOR LOCATOIN : ");
        i var8 = this.u();
        var7.append(var8);
        String var9 = var7.toString();
        s.r.severe(var9);
        j var10 = new j();
        throw var10;
        s1 var11 = this.c1();
        return var11;
        s1 var12 = this.b1();
        return var12;
    }
}
