// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.q7.c;
import ax.q7.o;
import ax.x0.b;
import ax.x6.a;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.o0;
import ax.xr.i1;
import ax.xr.j1;
import ax.xr.w0;
import ax.xr.y0;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;

public class b extends i {

    private static HashMap A;
    private static HashMap B;
    private static final Logger y;
    private static final Set z;
    private String h;
    private t i;
    private Uri j;
    private int k;
    private ParcelFileDescriptor l;
    private Closeable m;
    private j1 n;
    private boolean o;
    private b$g p;
    private a q;
    private boolean r;
    private int s;
    private boolean t;
    private String u;
    private File v;
    private File w;
    private Object x;

    static {
        Logger var1 = Logger.getLogger("FileManager.ArchiveFileHelper");
        b.y = var1;
        List var2 = Arrays.asList(var1);
        HashSet var3 = new HashSet(var2);
        Set var4 = DesugarCollections.unmodifiableSet(var3);
        b.z = var4;
        HashMap var5 = new HashMap();
        b.A = var5;
        HashMap var6 = new HashMap();
        b.B = var6;
        return;
    }

    public b() {
        super();
        Object var1 = new Object();
        this.x = var1;
        this.r = false;
        return;
    }

    public static int A0(b p0) {
        return p0.k;
    }

    public static void A1(w0 p0, long p1) {
        FileTime var1 = FileTime.fromMillis(p1, r2);
        ZipEntry var2 = p0.setLastModifiedTime(var1);
        return;
    }

    public static ParcelFileDescriptor B0(b p0) {
        return p0.l;
    }

    public static boolean B1(j p0, long p1) {
        if (r2 == 0) {
            return false;
        }
        String var1 = p0.r();
        boolean var2 = b.z.contains(var1);
        return var2;
    }

    public static ParcelFileDescriptor C0(b p0, ParcelFileDescriptor p1) {
        p0.l = p1;
        return p1;
    }

    private static void C1(InputStream p0, long p1) {
        if (r2 > 0) {
            long var1 = p0.skip(p1, r7);
            if (r4 > 0) {
                continue;
            }
            int var2 = p0.read();
            if (var2 < 0) {
            } else {
                continue;
            }
        }
        return;
    }

    public static t D0(b p0) {
        return p0.i;
    }

    public static b$e D1(j1 p0, String p1) {
        ArrayList var1 = new ArrayList();
        Enumeration var2 = p0.r();
        boolean var3 = var2.hasMoreElements();
        if (var3) {
            int var4 = var1.size();
            if (var4 < 10) {
                Object var5 = var2.nextElement();
                w var6 = var5.p();
                boolean var7 = var6.i();
                if (!var7) { continue; }
                boolean var8 = var5.isDirectory();
                if (var8) { continue; }
                boolean var9 = var1.add(var5);
                continue;
            }
        }
        boolean var10 = var1.isEmpty();
        if (var10) {
            return b$e.X;
        }
        int var11 = var1.size();
        if (0 < var11) {
            Object var12 = var1.get(0);
            b$e var13 = b.I0(p0, var12, p1, false);
            if (var13 == b$e.q) { continue; }
            return var13;
        }
        int var14 = var1.size();
        if (var14 >= 3) {
            return b$e.q;
        }
        int var15 = var1.size();
        if (0 < var15) {
            Object var16 = var1.get(0);
            boolean var17 = b.i1(var16);
            if (var17) { continue; }
            long var18 = var16.getSize();
            if (r9 == 0) {
                continue;
            }
            if (0 != 0) {
                long var19 = b.e1(var16);
                long var20 = b.e1(null);
                if (r9 >= 0) { continue; }
            }
            continue;
        }
        if (0 != 0) {
            long var21 = 0.getCompressedSize();
            if (0 <= 0) {
                long var22 = b.e1(null);
                if (0 <= 0) {
                    b$e var23 = b.I0(p0, null, p1, true);
                    return var23;
                }
            }
        }
        return b$e.q;
    }

    public static File E0(b p0, File p1) {
        p0.v = p1;
        return p1;
    }

    public static File F0(b p0) {
        File var1 = p0.X0();
        return var1;
    }

    private void G0(a p0, w0 p1, w0 p2) {
        long var1 = p0.i();
        boolean var2 = b.B1(p0, var1, r1);
        if (!var2) {
        } else {
            if ((p1 instanceof b$d)) {
                File var3 = this.Q0(p0);
                boolean var4 = var3.exists();
                if (!var4) { break; }
                boolean var5 = var3.isDirectory();
                if (var5) {
                } else {
                    long var6 = e0.c(var3);
                    long var7 = p1.getCrc();
                    if (r4 >= 0) { break; }
                }
            }
        }
        return;
        p2.setMethod(0);
        p2.setSize(var1, r1);
        p2.setCompressedSize(var1, r1);
        p2.setCrc(var6, var5);
        return;
    }

    private void G1(a p0, y0 p1, Integer[] p2, ax.c7.i p3) {
        if (p0 != null) {
            w0 var1 = p0.c0();
            if (var1 != null) {
                String var2 = p0.n();
                b$d var3 = new b$d(var2, var1);
                long var4 = p0.j();
                if (r8 >= 0) {
                    long var5 = p0.j();
                    b.A1(var3, var5, r5);
                } else {
                    boolean var10 = p0.isDirectory();
                    if (!var10) {
                        this.G0(p0, var1, var3);
                    }
                    p1.F0(var3);
                    boolean var11 = p0.isDirectory();
                    if (!var11) {
                        if ((var1 instanceof b$d)) {
                            File var12 = this.Q0(p0);
                            boolean var13 = var12.exists();
                            if (var13) {
                                FileInputStream var14 = new FileInputStream(var12);
                            } else {
                                b.e("Edit copy does not exist");
                                t var19 = new t("Archive entry input edit copy does not exist");
                                throw var19;
                                InputStream var20 = this.h1(var1);
                                if (var20 == null) { break; }
                                long var21 = j0.b(var20, p1);
                                if (p3 == null) { break; }
                                int var22 = p2[0].intValue();
                                Integer var23 = Integer.valueOf((var22 + 1));
                                p2[0] = var23;
                                int var24 = p2[1].intValue();
                                p3.a((var22 + 1), var23, 0L, r7);
                                t var25 = new t("Archive entry input stream is null");
                                throw var25;
                                p1.n();
                                if (0 == 0) { break; }
                                0.close();
                                boolean var26 = p0.isDirectory();
                                if (!var26) { break; }
                                List var27 = p0.Z();
                                Iterator var28 = var27.iterator();
                                boolean var29 = var28.hasNext();
                                if (!var29) { break; }
                                Object var30 = var28.next();
                                this.G1(var30, p1, p2, p3);
                                continue;
                                return;
                                f0 var31 = new f0(var7);
                                throw var31;
                                b var32 = c.h();
                                b var33 = var32.d("AFWE:");
                                StringBuilder var34 = new StringBuilder();
                                long var35 = var1.getSize();
                                var34.append(var35, var5);
                                var34.append(":");
                                String var36 = var1.getName();
                                var34.append(var36);
                                String var37 = var34.toString();
                                b var38 = var33.g(var37);
                                var38.h();
                                j var39 = new j(var8);
                                throw var39;
                            }
                        }
                    }
                }
                var9.printStackTrace();
                j var40 = d.a("write entry error", var9);
                throw var40;
                if (0 != 0) {
                    0.close();
                }
                if (0 != 0) {
                    p1.n();
                }
                throw var6;
            }
            a.m("zipEntry == null");
            return;
        }
        a.m("fileinfo == null");
        return;
    }

    private static b$e I0(j1 p0, w0 p1, String p2, boolean p3) {
        InputStream var1 = b.W0(p0, p1, p2);
        if (p3) {
            if (p3 <= 0) {
                int var2 = var1.read(new byte[8192]);
                if (var2 >= 0) {
                    continue;
                } else {
                    j0.a(var1);
                    return b$e.q;
                    j0.a(var1);
                    return b$e.Y;
                }
            }
        }
        a$a var5 = var4.a();
        if (var5 == a$a.q) {
            j0.a(var1);
            return b$e.X;
        }
        j0.a(var1);
        return b$e.Y;
        j0.a(var1);
        throw var3;
    }

    private static void J0(File p0) {
        if (p0 == null) {
        } else {
            boolean var1 = p0.exists();
            if (var1) {
                boolean var2 = p0.isDirectory();
                if (var2) {
                    String[] var3 = p0.list();
                    if (var3 == null) { break; }
                    if (var3.length != 0) { break; }
                    boolean var4 = b.N0(p0);
                    return;
                }
                boolean var5 = p0.delete();
            }
        }
        return;
    }

    private void K0(i1 p0) {
        w0 var1 = this.M0("/");
        a var2 = new a(this, var1, null);
        this.q = var2;
        Enumeration var3 = p0.r();
        boolean var4 = var3.hasMoreElements();
        if (var4) {
            Object var5 = var3.nextElement();
            boolean var6 = var5.isDirectory();
            if (var6) {
                String var7 = var5.getName();
                String[] var8 = var7.split(File.separator);
                StringBuilder var9 = new StringBuilder();
                if (0 < (var8.length + var8.length)) {
                    boolean var10 = TextUtils.isEmpty(var8[0]);
                    if (var10) {
                        b var11 = c.q("ARCHIVE INVALID SEGMENT 1");
                        StringBuilder var12 = new StringBuilder("Entry:");
                        String var13 = var5.getName();
                        var12.append(var13);
                        var12.append(",Length:");
                        String var14 = var5.getName();
                        int var15 = var14.length();
                        var12.append(var15);
                        String var16 = var12.toString();
                        b var17 = var11.g(var16);
                        var17.h();
                    } else {
                        var9.append(var8[0]);
                        var9.append(File.separator);
                        a var18 = this.q.Y(var8[0]);
                        if (var18 == null) {
                            String var19 = var9.toString();
                            w0 var20 = this.M0(var19);
                            a var21 = new a(this, var20, this.q);
                            this.q.V(var21);
                        }
                    }
                    continue;
                }
                boolean var22 = var7.endsWith("//");
                if (var22) { break; }
                boolean var23 = var7.endsWith("///");
                if (var23) { break; }
                a var24 = new a(this, var5, this.q);
                String var25 = var24.b0();
                boolean var26 = TextUtils.isEmpty(var25);
                if (!var26) {
                    String var27 = var24.b0();
                    a var28 = this.q.Y(var27);
                    if (var28 != null) {
                        boolean var29 = var28.isDirectory();
                        if (var29) {
                            List var30 = var28.Z();
                            String var31 = var24.b0();
                            a var32 = new a(this, this.q, var5, var30, var31);
                            var32.h0();
                        } else {
                        }
                    }
                    this.q.V(var24);
                } else {
                    boolean var33 = "/".equals(var7);
                    if (!var33) {
                        String var34 = "Invalid entry:".concat(var7);
                        Exception var35 = new Exception(var34);
                        d.d("archivefileinfo name", var35);
                    }
                }
            }
            continue;
        }
        Enumeration var36 = p0.r();
        boolean var37 = var36.hasMoreElements();
        if (var37) {
            Object var38 = var36.nextElement();
            boolean var39 = var38.isDirectory();
            if (!var39) {
                String var40 = var38.getName();
                String[] var41 = var40.split(File.separator);
                StringBuilder var42 = new StringBuilder();
                if (0 < (var41.length + var41.length)) {
                    boolean var43 = TextUtils.isEmpty(var41[0]);
                    if (var43) {
                        b var44 = c.q("ARCHIVE INVALID SEGMENT 2");
                        StringBuilder var45 = l.m("Entry:", var40, ",Length:");
                        int var46 = var40.length();
                        var45.append(var46);
                        String var47 = var45.toString();
                        b var48 = var44.g(var47);
                        var48.h();
                    } else {
                        var42.append(var41[0]);
                        var42.append(File.separator);
                        a var49 = this.q.Y(var41[0]);
                        if (var49 == null) {
                            String var50 = var42.toString();
                            boolean var51 = var50.endsWith("//");
                            if (var51) {
                                b var52 = c.q("ARCHIVE ENTRY ERROR");
                                StringBuilder var53 = l.m("Entry:", var40, ",");
                                int var54 = var40.length();
                                var53.append(var54);
                                var53.append(",");
                                var53.append(var50);
                                String var55 = var53.toString();
                                b var56 = var52.g(var55);
                                var56.h();
                            } else {
                            }
                            w0 var57 = this.M0(var50);
                            a var58 = new a(this, var57, this.q);
                            this.q.V(var58);
                        } else {
                        }
                    }
                    continue;
                }
                a var59 = new a(this, var38, this.q);
                String var60 = var59.b0();
                boolean var61 = TextUtils.isEmpty(var60);
                if (!var61) {
                    this.q.V(var59);
                } else {
                    String var62 = "Invalid entry:".concat(var40);
                    Exception var63 = new Exception(var62);
                    d.d("archivefileinfo name", var63);
                }
            }
            continue;
        }
        return;
    }

    private int L0(a p0) {
        boolean var1 = p0.isDirectory();
        if (!var1) {
            return 1;
        }
        Stack var2 = new Stack();
        Object var3 = var2.push(p0);
        boolean var4 = var2.isEmpty();
        if (!var4) {
            Object var5 = var2.pop();
            boolean var6 = var5.isDirectory();
            if (!var6) { continue; }
            List var7 = var5.Z();
            Iterator var8 = var7.iterator();
            boolean var9 = var8.hasNext();
            if (!var9) { continue; }
            Object var10 = var8.next();
            if (var10 == null) {
                Exception var11 = new Exception("archive child null");
                d.d("null archive child", var11);
                continue;
            }
            boolean var12 = var10.isDirectory();
            if (var12) {
                Object var13 = var2.push(var10);
                continue;
            }
            continue;
        }
        return 0;
    }

    private w0 M0(String p0) {
        b$d var1 = new b$d(p0);
        return var1;
    }

    public static boolean N0(File p0) {
        if (p0 != null) {
            boolean var1 = p0.exists();
            if (!var1) {
            } else {
                boolean var2 = p0.isDirectory();
                if (var2) {
                    String[] var3 = p0.list();
                    if (var3 != null) {
                        if (0 < var3.length) {
                            File var4 = new File(p0, var3[0]);
                            boolean var5 = b.N0(var4);
                            if (!var5) {
                                return false;
                            }
                            continue;
                        }
                    }
                }
                boolean var6 = p0.delete();
                return var6;
            }
        }
        return false;
    }

    private void O0(a p0) {
        File var1 = this.Q0(p0);
        boolean var2 = var1.exists();
        if (!var2) {
            return;
        }
        boolean var3 = var1.isDirectory();
        if (var3) {
            boolean var4 = b.N0(var1);
            return;
        }
        boolean var5 = var1.delete();
        return;
    }

    private static File R0(k p0, String p1, String p2, String p3) {
        String var1 = l.l(p2, p3);
        File var2 = new File(p1, var1);
        String var3 = var2.getAbsolutePath();
        j var4 = p0.A(var3);
        boolean var5 = var4.h();
        if (var5) {
            if (1 <= 100) {
                StringBuilder var6 = new StringBuilder();
                var6.append(p2);
                var6.append(".");
                var6.append(1);
                var6.append(p3);
                String var7 = var6.toString();
                File var8 = new File(p1, var7);
                continue;
            }
            a.m("Could not find an unused archive temp name");
            return null;
        }
        return var2;
    }

    public static int S0(Uri p0) {
        if (p0 != null) {
            String var1 = p0.toString();
            Object var2 = b.B.get(var1);
            if (var2 != null) {
                int var3 = var2.intValue();
                return var3;
            } else {
                int var5 = var1.hashCode();
                int var6 = Math.abs(var5);
                Integer var7 = Integer.valueOf(var6);
                boolean var8 = b.A.containsKey(var7);
                if (var8) {
                    int var9 = var7.intValue();
                    Integer var10 = Integer.valueOf((var9 + var9));
                    continue;
                }
                Object var11 = b.B.put(var1, var7);
                Object var12 = b.A.put(var7, var1);
                int var13 = var7.intValue();
                return var13;
                b.f();
                return 0;
            }
        }
        throw var4;
    }

    public static Uri V0(o0 p0) {
        int var1 = p0.b();
        Integer var2 = Integer.valueOf(var1);
        Object var3 = b.A.get(var2);
        if (var3 != null) {
            Uri var4 = Uri.parse(var3);
            return var4;
            throw var5;
        }
        return null;
    }

    public static InputStream W0(j1 p0, w0 p1, String p2) {
        w var1 = p1.p();
        boolean var2 = var1.i();
        if (!var2) {
            InputStream var3 = p0.x(p1);
            return var3;
        }
        InputStream var4 = p0.W0(p1);
        char[] var5 = p2.toCharArray();
        h var6 = new h(var4, var5);
        j var7 = new j();
        long var8 = p1.getCrc();
        var7.x(var8, r2);
        boolean var9 = p1.isDirectory();
        var7.z(var9);
        long var10 = p1.getCompressedSize();
        var7.v(var10, r2);
        long var11 = p1.getSize();
        var7.J(var11, var9);
        k var12 = var6.r(var7, false);
        if (var12 != null) {
            return var6;
        }
        f0 var13 = new f0("Could not locate local file header for encrypted entry");
        throw var13;
    }

    private File X0() {
        if (this.h == null) {
            return null;
        }
        StringBuilder var1 = new StringBuilder();
        String var2 = this.h.replace(".", "_");
        var1.append(var2);
        long var3 = System.currentTimeMillis();
        var1.append(var3, ".");
        String var4 = var1.toString();
        Context var5 = this.p();
        File var6 = a.n(var5, "archive-edit");
        File var7 = new File(var6, var4);
        return var7;
    }

    private File Y0(j p0, boolean p1) {
        if (p1) {
            boolean var1 = this.v.exists();
            if (!var1) {
                boolean var2 = this.v.mkdirs();
            }
        }
        String var3 = p0.v();
        String var4 = b.r1(var3);
        File var5 = new File(this.v, var4);
        File var6 = var5.getParentFile();
        if (p1) {
            if (var6 != null) {
                boolean var7 = var6.exists();
                if (!var7) {
                    boolean var8 = var6.mkdirs();
                }
            }
        }
        return var5;
    }

    private static File a1(Context p0, ax.l6.i p1, int p2) {
        File var1 = a.i(p0, p1, p2);
        return var1;
    }

    private a d1(String p0) {
        String[] var1 = p0.split(File.separator);
        if (var1 != null) {
            if (0 < (var1.length + var1.length)) {
                if (var1[0] != null) {
                    int var2 = var1[0].length();
                    if (var2 == 0) {
                    } else {
                        a var3 = this.q.Y(var1[0]);
                        if (var3 == null) {
                            return null;
                        }
                    }
                }
                continue;
            }
            return this.q;
        }
        return null;
    }

    private static long e1(w0 p0) {
        long var1 = p0.getSize();
        if (p0 >= 0) {
            return var1;
        }
        return 9223372036854775807L;
    }

    private InputStream g1(a p0) {
        Bitmap var1 = this.W(p0, null);
        if (var1 == null) {
            Bitmap var2 = a.b();
        }
        ByteArrayOutputStream var3 = new ByteArrayOutputStream(32768);
        boolean var4 = var2.compress(Bitmap$CompressFormat.PNG, 0, var3);
        byte[] var5 = var3.toByteArray();
        ByteArrayInputStream var6 = new ByteArrayInputStream(var5);
        return var6;
    }

    private InputStream h1(w0 p0) {
        if (this.t) {
            boolean var1 = TextUtils.isEmpty(this.u);
            if (!var1) {
                InputStream var2 = b.W0(this.n, p0, this.u);
                return var2;
            }
        }
        InputStream var3 = this.n.x(p0);
        return var3;
    }

    private static boolean i1(w0 p0) {
        int var1 = p0.getMethod();
        int var2 = m1.D0.f();
        if (var1 == var2) {
            return true;
        }
        return false;
    }

    public static boolean l1(i1 p0, c p1) {
        Enumeration var1 = p0.r();
        boolean var2 = var1.hasMoreElements();
        if (var2) {
            if (p1 != null) {
                boolean var3 = p1.isCancelled();
                if (!var3) {
                } else {
                    b.j();
                    return false;
                }
            }
            Object var4 = var1.nextElement();
            w var5 = var4.p();
            boolean var6 = var5.i();
            if (!var6) { continue; }
            return true;
        }
        return false;
    }

    public static void n0(File p0) {
        b.J0(p0);
        return;
    }

    public static boolean n1(File p0) {
        String var1 = p0.getName();
        int var2 = var1.length();
        int var3 = var1.length();
        if ((r2 + var2) >= 0) {
            boolean var4 = var1.regionMatches(true, (r2 + var2), ".7z.001", 0, 7);
            if (!var4) {
            } else {
                File var5 = p0.getParentFile();
                String var6 = var1.substring(0, (r6 + var3));
                String var7 = var6.concat(".002");
                if (var5 != null) {
                    File var8 = new File(var5, var7);
                    boolean var9 = var8.isFile();
                    if (var9) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static Object o0(b p0) {
        return p0.x;
    }

    public static boolean o1(File p0) {
        String var1 = p0.getName();
        int var2 = var1.length();
        int var3 = var1.length();
        if ((r2 + var2) >= 0) {
            boolean var4 = var1.regionMatches(true, (r2 + var2), ".zip.001", 0, 8);
            if (!var4) {
            } else {
                File var5 = p0.getParentFile();
                String var6 = var1.substring(0, (r6 + var3));
                String var7 = var6.concat(".002");
                if (var5 != null) {
                    File var8 = new File(var5, var7);
                    boolean var9 = var8.isFile();
                    if (var9) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean p0(b p0, boolean p1) {
        p0.t = p1;
        return p1;
    }

    public static void q0(b p0, i1 p1) {
        p0.K0(p1);
        return;
    }

    public static boolean q1(File p0) {
        String var1 = p0.getName();
        int var2 = var1.length();
        if ((r2 + var2) >= 0) {
            boolean var3 = var1.regionMatches(true, (r2 + var2), ".zip", 0, 4);
            if (!var3) {
            } else {
                File var4 = p0.getParentFile();
                String var5 = var1.substring(0, (r2 + var2));
                String var6 = var5.concat(".z01");
                if (var4 != null) {
                    File var7 = new File(var4, var6);
                    boolean var8 = var7.isFile();
                    if (var8) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static File r0(b p0) {
        return p0.w;
    }

    public static String r1(String p0) {
        StringBuilder var1 = new StringBuilder();
        String[] var2 = p0.split(File.separator);
        if (0 < var2.length) {
            boolean var3 = var2[0].isEmpty();
            if (var3) {
            } else {
                boolean var4 = ".".equals(var2[0]);
                if (var4) {
                } else {
                    boolean var5 = "..".equals(var2[0]);
                    if (var5) {
                    } else {
                        String var6 = var2[0].replace("%", "%25");
                    }
                }
                int var7 = var1.length();
                if (var7 > 0) {
                    var1.append(File.separatorChar);
                }
                var1.append(var6);
            }
            continue;
        }
        String var8 = var1.toString();
        return var8;
    }

    public static File s0(b p0, File p1) {
        p0.w = p1;
        return p1;
    }

    public static String s1(String p0, boolean p1) {
        boolean var1 = p0.startsWith(File.separator);
        if (var1) {
            String var2 = p0.substring(1);
        }
        StringBuilder var3 = new StringBuilder(var2);
        if (p1) {
        } else {
        }
        var3.append("");
        String var4 = var3.toString();
        return var4;
    }

    public static File t0(Context p0, ax.l6.i p1, int p2) {
        File var1 = b.a1(p0, p1, p2);
        return var1;
    }

    private boolean t1(File p0, File p1) {
        boolean var1 = p0.exists();
        if (!var1) {
            return false;
        }
        boolean var2 = p1.exists();
        if (var2) {
            boolean var3 = b.N0(p1);
            if (var3) {
            } else {
                a.m("Could not delete stale edit copy");
                return false;
            }
        }
        boolean var4 = p0.renameTo(p1);
        if (var4) {
            return true;
        }
        a.m("Could not move archive edit copy");
        return false;
    }

    public static boolean u0(b p0, boolean p1) {
        p0.o = p1;
        return p1;
    }

    private void u1(a p0) {
        File var1 = this.Q0(p0);
        boolean var2 = var1.exists();
        if (var2) {
            p0.f0(var1);
        }
        boolean var3 = p0.isDirectory();
        if (var3) {
            List var4 = p0.Z();
            if (var4 != null) {
                Iterator var5 = var4.iterator();
                boolean var6 = var5.hasNext();
                if (var6) {
                    Object var7 = var5.next();
                    this.u1(var7);
                    continue;
                }
            }
        }
        return;
    }

    public static Closeable v0(b p0) {
        return p0.m;
    }

    private boolean v1(k p0, j p1, j p2, File p3) {
        String var1 = p3.getAbsolutePath();
        j var2 = p0.A(var1);
        p0.m0(p1, var2, null, null);
        String var3 = p2.v();
        j var4 = p0.A(var3);
        String var5 = p1.v();
        j var6 = p0.A(var5);
        p0.m0(var4, var6, null, null);
        String var7 = p3.getAbsolutePath();
        j var8 = p0.A(var7);
        boolean var9 = var8.h();
        if (var9) {
            p0.Q(var8);
        }
        this.r = false;
        return true;
        this.w1(1, p1, p3);
        return false;
    }

    public static Closeable w0(b p0, Closeable p1) {
        p0.m = p1;
        return p1;
    }

    private void w1(k p0, j p1, File p2) {
        String var1 = p2.getAbsolutePath();
        j var2 = p0.A(var1);
        boolean var3 = var2.h();
        if (!var3) {
        } else {
            String var4 = p1.v();
            j var5 = p0.A(var4);
            boolean var6 = var5.h();
            if (!var6) { break; }
        }
        return;
        String var7 = p1.v();
        j var8 = p0.A(var7);
        p0.m0(var2, var8, null, null);
        return;
        g.m(var9);
        return;
    }

    public static j1 x0(b p0) {
        return p0.n;
    }

    public static j1 y0(b p0, j1 p1) {
        p0.n = p1;
        return p1;
    }

    public static b$g z0(b p0, b$g p1) {
        p0.p = p1;
        return p1;
    }

    public j A(String p0) {
        if (this.q != null) {
            String[] var1 = p0.split(File.separator);
            if (0 < var1.length) {
                if (var1[0] != null) {
                    boolean var2 = "".equals(var1[0]);
                    if (var2) {
                    } else {
                        if (this.q == null) {
                            b var3 = c.h();
                            b var4 = var3.d("ARFI");
                            b var5 = var4.j();
                            var5.h();
                        }
                        a var6 = this.q.Y(var1[0]);
                        if (var6 == null) {
                            a var7 = new a(this, p0);
                            return var7;
                        }
                    }
                }
                continue;
            }
            return this.q;
        }
        a.m("no root");
        return null;
    }

    public InputStream B(String p0, String p1, String p2) {
        j var1 = this.A(p1);
        c0 var2 = var1.x();
        if (c0.n0 == var2) {
            InputStream var3 = this.H(var1, 0L, r1);
            BufferedInputStream var4 = new BufferedInputStream(var3, 32768);
            long var5 = var1.i();
            a var6 = new a(var4, var1);
            return var6;
        }
        if (c0.Z == var2) {
            boolean var7 = t.e1();
            if (var7) {
                InputStream var8 = this.g1(var1);
            }
            return var8;
        }
        b.f();
        return null;
    }

    public boolean C(j p0) {
        return true;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1) {
            boolean var2 = p0.isDirectory();
            if (var2) {
                List var3 = p0.a0();
                return var3;
            }
            a.m("file is not directory");
            return null;
        }
        e.n();
        return null;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public void E1(String p0, b p1) {
        b$f var1 = new b$f(this, p0, p1);
        o var2 = var1.i(new String[0]);
        return;
    }

    public String F(j p0) {
        c0 var1 = p0.x();
        if (c0.n0 != var1) {
            if (c0.Z != var1) {
                return null;
            }
        }
        String var2 = e0.d0(p0);
        return var2;
    }

    public boolean F1(ax.c7.i p0) {
        if (!this.r) {
            return true;
        }
        if (this.s != 3) {
            if (this.s != 2) { break; }
        }
        if (this.i == null) {
            b.g("not reachable");
            return false;
        }
        boolean var1 = this.H0();
        if (var1) {
            String var2 = this.i.v();
            String var3 = h1.s(var2);
            String var4 = h1.h(var2);
            File var5 = this.i.w0();
            k var6 = z.f(var5);
            i var7 = var6.u();
            j var8 = var6.A(var2);
            File var9 = b.R0(var6, var3, var4, ".tmp.zip");
            String var10 = var9.getAbsolutePath();
            j var11 = var6.A(var10);
            String var12 = var9.getAbsolutePath();
            OutputStream var13 = var7.c(var12, false);
            y0 var14 = new y0(var13);
            Charset var15 = Charset.defaultCharset();
            String var16 = var15.name();
            var14.U0(var16);
            List var17 = this.q.Z();
            if (var17 != null) {
                int var18 = this.L0(this.q);
                if (p0 != null) {
                    p0.a(0L, 1, 0, var8);
                } else {
                    Integer var21 = Integer.valueOf(0);
                    Integer var22 = Integer.valueOf(var18);
                    new Integer[2][0] = var21;
                    new Integer[2][1] = var22;
                    Iterator var23 = var17.iterator();
                    boolean var24 = var23.hasNext();
                    if (var24) {
                        Object var25 = var23.next();
                        this.G1(var25, var14, new Integer[2], p0);
                        continue;
                    }
                    var14.O();
                    var14.close();
                    File var26 = b.R0(var6, var3, var4, ".tmp.zip.bak");
                    boolean var27 = this.v1(var6, var8, var11, var26);
                    j0.a(null);
                    boolean var28 = var9.exists();
                    if (var28) {
                        boolean var29 = var9.delete();
                    }
                    return var27;
                    continue;
                    continue;
                }
            }
            j var36 = d.a("update archive error", var20);
            throw var36;
            continue;
            j0.a(var14);
            if (var9 != null) {
                boolean var38 = var9.exists();
                if (var38) {
                    boolean var39 = var9.delete();
                }
            }
            throw var19;
        }
        a.m("zip file is not writeable");
        return false;
        StringBuilder var40 = new StringBuilder("not reachable : ");
        var40.append(this.s);
        var40.append(",");
        boolean var41 = this.j1();
        var40.append(var41);
        String var42 = var40.toString();
        b.g(var42);
        return false;
    }

    public void G(j p0) {
        boolean var1 = this.H0();
        if (var1) {
            boolean var2 = h1.F(p0);
            if (!var2) {
                String var3 = p0.n();
                String[] var4 = var3.split(File.separator);
                if (var4 != null) {
                    if (0 < var4.length) {
                        int var5 = var4[0].length();
                        if (var5 == 0) {
                        } else {
                            if (this.q == null) { break; }
                            a var6 = this.q.Y(var4[0]);
                        }
                        continue;
                        t var7 = new t("Can not found fileinfo");
                        throw var7;
                    }
                    if (this.q != null) {
                        this.q.d0(this.q);
                        this.O0(this.q);
                        this.r = true;
                        return;
                    }
                }
                t var8 = new t("Could not delete...");
                throw var8;
            }
            a.m("Could not delete root");
            return;
        }
        a.m("zip file is not writeable");
        return;
    }

    public InputStream H(j p0, long p1) {
        w0 var1 = p0.c0();
        if (var1 != null) {
            File var2 = this.Q0(p0);
            boolean var3 = var2.exists();
            if (var3) {
                FileInputStream var4 = new FileInputStream(var2);
                if (var2 != null) {
                    b.C1(var4, p1, r8);
                    return var4;
                } else {
                    return var4;
                    InputStream var7 = this.h1(var1);
                    if (var7 != null) {
                        b$a var8 = new b$a(this, var7);
                        if (var7 != null) {
                            b.C1(var8, p1, r8);
                        }
                        return var8;
                    }
                    IOException var9 = new IOException("ZipFile getInputStream == null");
                    throw var9;
                    t var10 = new t("Zip entry is null");
                    throw var10;
                    f0 var11 = new f0(var5);
                    throw var11;
                    b var12 = c.h();
                    b var13 = var12.d("AFGIS");
                    StringBuilder var14 = new StringBuilder();
                    long var15 = 0.getSize();
                    var14.append(var15, r3);
                    var14.append(":");
                    String var16 = 0.getName();
                    var14.append(var16);
                    String var17 = var14.toString();
                    b var18 = var13.g(var17);
                    var18.h();
                    a.m("Zip entry read error");
                    return null;
                }
            }
        }
        j var19 = d.a("archive getinputstream", var6);
        throw var19;
    }

    public boolean H0() {
        if (!this.t) {
            if (this.p != b$g.q) {
            } else {
                if (this.s != 1) {
                    if (this.s != 2) {
                        if (this.s != 3) {
                            StringBuilder var1 = new StringBuilder("type:");
                            var1.append(this.s);
                            var1.append(",uri:");
                            var1.append(this.j);
                            String var2 = var1.toString();
                            b.g(var2);
                        }
                    }
                    return false;
                }
                if (this.i != null) {
                    boolean var3 = this.i.f();
                    return var3;
                }
            }
        }
        return false;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (this.k == 0) {
            if (this.i == null) {
                b var1 = c.h();
                b var2 = var1.f();
                b var3 = var2.b("ArchiveFileHelper invalid auth");
                b var4 = var3.j();
                var4.h();
            } else {
                b$b var6 = new b$b(this, p2);
                o var7 = var6.i(new String[0]);
                return;
            }
        }
        throw var5;
    }

    public boolean J() {
        return false;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, ax.c7.i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        boolean var2 = this.H0();
        if (var2) {
            String var3 = p0.v();
            j var4 = this.A(var3);
            boolean var5 = var4.h();
            if (var5) {
                boolean var6 = var4.isDirectory();
                boolean var7 = p0.isDirectory();
                if (var6 != var7) {
                }
                f var8 = new f(true);
                throw var8;
            }
            String var9 = p0.v();
            a var10 = this.d1(var9);
            if (var10 != null) {
                String var11 = b.s1(var9, false);
                w0 var12 = this.M0(var11);
                a var13 = new a(this, var12, var10);
                File var14 = this.f1(var13);
                var13.f0(var14);
                boolean var15 = var14.exists();
                if (var15) {
                    boolean var16 = var14.isDirectory();
                    if (var16) {
                        boolean var17 = b.N0(var14);
                        if (var17) {
                        } else {
                            IOException var18 = new IOException("Could not delete stale edit copy");
                            throw var18;
                        }
                    }
                }
                FileOutputStream var23 = new FileOutputStream(var14);
                InputStream var24 = p1.b();
                long var25 = j0.c(var24, var23, p3, r7, p7, p8);
                var23.close();
                var10.V(var13);
                if (p4 != null) {
                    long var26 = p4.longValue();
                    if (p1 >= 0) {
                        long var27 = p4.longValue();
                        boolean var28 = var14.setLastModified(var27, var15);
                        b var31 = c.h();
                        b var32 = var31.f();
                        b var33 = var32.d("set last modified 1");
                        b var34 = var33.l(var30);
                        var34.h();
                        continue;
                        continue;
                        continue;
                    }
                }
                this.r = true;
                if (var24 != null) {
                    var24.close();
                    var38.printStackTrace();
                }
                return;
                continue;
                continue;
                continue;
                continue;
                continue;
                continue;
                continue;
            } else {
                j var50 = new j("Parent not found");
                throw var50;
                if (var19 != null) {
                    boolean var51 = var19.exists();
                    if (var51) {
                        boolean var52 = var19.delete();
                    }
                }
                throw var20;
                if (var19 != null) {
                    boolean var53 = var19.exists();
                    if (var53) {
                        boolean var54 = var19.delete();
                    }
                }
                throw var21;
            }
            if (var19 != null) {
                boolean var55 = var19.exists();
                if (var55) {
                    boolean var56 = var19.delete();
                }
            }
            j var57 = d.a("archive write file", var22);
            throw var57;
            if (0 != 0) {
                0.close();
            } else {
                if (0 == 0) { break; }
                0.close();
            }
            var58.printStackTrace();
            throw var19;
        }
        a.m("zip file is not writeable");
        return;
    }

    public void L(j p0, j p1, c p2, ax.c7.i p3) {
        k0 var1 = this.s(p0);
        String var2 = p0.m();
        long var3 = p0.i();
        long var4 = p0.j();
        Long var5 = Long.valueOf(var4, r1);
        a0 var6 = p0.u();
        this.K(p1, var1, var2, var3, r5, var5, var6, null, p2, p3);
        return;
    }

    public void M(j p0, j p1, c p2, ax.c7.i p3) {
        boolean var1 = this.H0();
        if (var1) {
            boolean var2 = p1.h();
            b.a(var2);
            boolean var3 = p0.h();
            if (var3) {
                long var4 = p0.i();
                String var5 = p0.v();
                j var6 = this.A(var5);
                File var7 = this.Q0(var6);
                File var8 = this.f1(p1);
                String var9 = p0.v();
                a var10 = this.d1(var9);
                String var11 = p1.v();
                a var12 = this.d1(var11);
                if (var12 != null) {
                    if (var10 != null) {
                        boolean var13 = p0.isDirectory();
                        if (var13) {
                            p1.e0();
                        }
                        boolean var14 = var6.h();
                        if (var14) {
                            boolean var15 = this.t1(var7, var8);
                            var10.d0(var6);
                            w0 var16 = var6.c0();
                            List var17 = var6.Z();
                            String var18 = p1.s();
                            a var19 = new a(this, var12, var16, var17, var18);
                            var19.h0();
                            if (var15) {
                                this.u1(var19);
                            } else {
                                var12.V(var19);
                                this.r = true;
                                if (p3 == null) { break; }
                                p3.a(var4, r8, var4, r8);
                                return;
                            }
                            b var21 = l.d("ARCHIVE FILE NO NAME");
                            StringBuilder var22 = new StringBuilder("dst:");
                            String var23 = p1.b0();
                            var22.append(var23);
                            String var24 = var22.toString();
                            b var25 = var21.g(var24);
                            b var26 = var25.l(var20);
                            var26.h();
                            throw var20;
                        }
                        b.g("no zip entry source");
                        t var27 = new t("Source file entry is null");
                        throw var27;
                    }
                    a.m("Source parent does not exist");
                    return;
                }
                a.m("Target parent does not exist");
                return;
            }
            e.n();
            return;
        }
        a.m("zip file is not writeable");
        return;
    }

    public boolean N(j p0) {
        boolean var1 = this.H0();
        if (!var1) {
            return false;
        }
        String var2 = p0.v();
        a var3 = this.d1(var2);
        String var4 = p0.s();
        if (var3 != null) {
            boolean var5 = var3.h();
            if (!var5) {
            } else {
                a var6 = var3.Y(var4);
                if (var6 == null) {
                    String var7 = p0.v();
                    String var8 = b.s1(var7, true);
                    w0 var9 = this.M0(var8);
                    a var10 = new a(this, var9, var3);
                    File var11 = this.f1(var10);
                    boolean var12 = var11.exists();
                    if (var12) {
                        boolean var13 = var11.isDirectory();
                        if (!var13) {
                            boolean var14 = var11.delete();
                            if (!var14) {
                                return false;
                            }
                        }
                    }
                    boolean var15 = var11.exists();
                    if (!var15) {
                        boolean var16 = var11.mkdirs();
                        if (!var16) {
                            return false;
                        }
                    }
                    var10.f0(var11);
                    var3.V(var10);
                    this.r = true;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean O(j p0) {
        boolean var1 = this.H0();
        if (!var1) {
            return false;
        }
        String var2 = p0.v();
        a var3 = this.d1(var2);
        String var4 = p0.s();
        if (var3 != null) {
            boolean var5 = var3.h();
            if (!var5) {
            } else {
                a var6 = var3.Y(var4);
                if (var6 == null) {
                    String var7 = p0.v();
                    String var8 = b.s1(var7, false);
                    w0 var9 = this.M0(var8);
                    a var10 = new a(this, var9, var3);
                    File var11 = this.f1(var10);
                    boolean var12 = var11.exists();
                    if (var12) {
                        boolean var13 = var11.delete();
                        if (var13) {
                        } else {
                            IOException var14 = new IOException("Could not delete stale edit copy");
                            throw var14;
                        }
                    }
                    FileOutputStream var16 = new FileOutputStream(var11, false);
                    var16.close();
                    var10.f0(var11);
                    var3.V(var10);
                    this.r = true;
                    return true;
                    var15.printStackTrace();
                }
            }
        }
        return false;
    }

    public boolean P() {
        return true;
    }

    public o P0() {
        this.o = false;
        Context var1 = this.p();
        o0 var2 = this.v();
        b$c var3 = new b$c(var1, var2, this.l, this.m, this.i, this.n, this.v, this.w, this.s);
        o var4 = var3.i(new Long[0]);
        return var4;
    }

    public void Q(j p0) {
        this.G(p0);
        return;
    }

    public File Q0(j p0) {
        File var1 = this.Y0(p0, false);
        return var1;
    }

    public boolean R(j p0, j p1) {
        return true;
    }

    public int T0() {
        return this.s;
    }

    public Uri U0() {
        return this.j;
    }

    public int Z0() {
        return this.k;
    }

    public boolean a() {
        if (this.n != null) {
            if (this.o) {
                return true;
            }
        }
        return false;
    }

    public void b() {
        ax.l6.i var1 = this.u();
        int var2 = this.t();
        z.h(var1, var2);
        o var3 = this.P0();
        return;
        throw var4;
    }

    public t b1() {
        return this.i;
    }

    public String c1() {
        return this.h;
    }

    public boolean d0(j p0) {
        boolean var1 = this.H0();
        return var1;
    }

    public File f1(j p0) {
        File var1 = this.Y0(p0, true);
        return var1;
    }

    public boolean j1() {
        return this.r;
    }

    public boolean k1() {
        return this.t;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        return;
    }

    public boolean m1() {
        if (this.s != 0) {
            if (this.j != null) {
                return true;
            }
        }
        return false;
    }

    public boolean p1() {
        boolean var1 = TextUtils.isEmpty(this.u);
        return (var1 ^ var1);
    }

    public void x1(Uri p0, t p1, int p2) {
        this.j = p0;
        this.s = p2;
        this.i = p1;
        String var1 = p1.s();
        this.h = var1;
        return;
    }

    public void y1(Uri p0, String p1, int p2, int p3) {
        this.j = p0;
        this.s = p3;
        this.h = p1;
        this.k = p2;
        ParcelFileDescriptor var1 = ParcelFileDescriptor.fromFd(p2);
        this.l = var1;
        return;
    }

    public void z1(String p0) {
        this.u = p0;
        return;
    }
}
