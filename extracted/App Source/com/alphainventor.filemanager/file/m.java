// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.kf.a;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.g1;
import ax.x6.h0;
import ax.x6.k0;
import ax.x6.s1;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.logging.Logger;

public class m extends i {

    private static final Logger n;
    private static m$c o;
    private a h;
    private String i;
    private boolean j;
    private ConcurrentHashMap k;
    private ConcurrentHashMap l;
    private m$e m;

    static {
        Logger var1 = Logger.getLogger("FileManager.GoogleDriveFileHelper");
        m.n = var1;
        return;
    }

    public m() {
        super();
        ConcurrentHashMap var1 = new ConcurrentHashMap();
        this.k = var1;
        ConcurrentHashMap var2 = new ConcurrentHashMap();
        this.l = var2;
        return;
    }

    private String A0(String p0) {
        String var1 = p0.replace("'", "\\'");
        return var1;
    }

    private String B0() {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("GoogleDrivePrefs", 0);
        int var3 = this.t();
        g1 var4 = new g1(i.W0);
        String var5 = m.E0(var2, var4, var3, "account_name_");
        return var5;
    }

    private HashSet C0(ArrayList p0, String p1) {
        Stack var1 = new Stack();
        HashSet var2 = new HashSet();
        boolean var3 = var2.add(p1);
        boolean var4 = var1.add(p1);
        int var5 = var1.size();
        if (var5 > 0) {
            Object var6 = var1.pop();
            int var7 = p0.size();
            if (0 >= var7) { continue; }
            Object var8 = p0.get(0);
            boolean var9 = var8.b.equals(var6);
            if (!var9) { continue; }
            String var10 = var8.a.m();
            boolean var11 = var2.add(var10);
            String var12 = var8.a.m();
            boolean var13 = var1.add(var12);
            continue;
        }
        return var2;
    }

    private static String E0(SharedPreferences p0, g1 p1, int p2, String p3) {
        int var1 = i.d("version_", p2, p0, 0);
        if (var1 == 0) {
            StringBuilder var2 = new StringBuilder();
            var2.append(p3);
            var2.append(p2);
            String var3 = var2.toString();
            String var4 = p0.getString(var3, null);
            m.N0(p0, p1, p2);
            return var4;
        }
        int var5 = m.F0(var1);
        a var6 = a.a();
        String var7 = var6.b(i.W0);
        StringBuilder var8 = new StringBuilder();
        var8.append(p3);
        var8.append(p2);
        String var9 = var8.toString();
        String var10 = p0.getString(var9, null);
        String var11 = p1.a(var5, var7, var10);
        return var11;
    }

    private static int F0(int p0) {
        if (p0 != 3) {
            if (p0 == 4) {
            } else {
                if (p0 == 0) {
                    return 0;
                }
                StringBuilder var1 = new StringBuilder("invalid pref version:");
                var1.append(p0);
                String var2 = var1.toString();
                b.g(var2);
            }
        }
        return 0;
    }

    private String G0(h0 p0) {
        boolean var1 = p0.g();
        if (var1) {
            ax.lf.c var2 = p0.X();
            if (var2 != null) {
                c$f var3 = var2.r();
                if (var3 != null) {
                    c$f var4 = var2.r();
                    String var5 = var4.k();
                } else {
                }
            }
        }
        if (0 == 0) {
            String var6 = p0.n();
            return var6;
        }
        return null;
    }

    private String H0(ax.lf.c p0) {
        List var1 = p0.q();
        if (var1 != null) {
            List var2 = p0.q();
            int var3 = var2.size();
            if (var3 > 0) {
                List var4 = p0.q();
                Object var5 = var4.get(0);
                boolean var6 = this.M0(var5);
                if (var6) {
                    return "root";
                }
                return var5;
            }
        }
        return "root";
    }

    public static m$c I0(Context p0) {
        if (m.o == null) {
            Context var1 = p0.getApplicationContext();
            m$c var2 = new m$c(var1);
            m.o = var2;
        }
        return var2;
    }

    private String J0(j p0) {
        String var1 = p0.Y();
        if (var1 == null) {
            String var2 = p0.K();
            j var3 = this.A(var2);
            boolean var4 = var3.h();
            if (!var4) {
                return null;
            }
            String var5 = this.G0(var3);
        }
        String var6 = this.w0(var5);
        return var6;
    }

    private h0 K0(ax.lf.c p0, String p1, String p2, String p3) {
        List var1 = p0.q();
        if (var1 != null) {
            List var2 = p0.q();
            int var3 = var2.size();
            if (var3 > 0) {
                List var4 = p0.q();
                Object var5 = var4.get(0);
                boolean var6 = this.M0(var5);
                if (var6) {
                    h0 var7 = new h0(this, "/");
                    return var7;
                }
                if (p3 != null) {
                    boolean var8 = p3.equals(var5);
                    if (var8) {
                    } else {
                        Object var9 = this.l.get(var5);
                    }
                }
                if (var9 != null) {
                    boolean var10 = this.k.containsKey(var9);
                    if (var10) {
                        Object var11 = this.k.get(var9);
                        return var11;
                    }
                }
                a$c var12 = this.h.n();
                a$c$c var13 = var12.d(var5);
                a$c$c var14 = var13.A("kind,id,name,mimeType,parents,capabilities/canDownload,capabilities/canEdit,size,modifiedTime,createdTime,webContentLink,thumbnailLink,webViewLink,shortcutDetails,trashed");
                Object var15 = var14.execute();
                h0 var16 = this.K0(var15, p1, p2, p3);
                String var17 = var16.v();
                String var18 = m.S0(var15);
                String var19 = h1.R(var17, var18);
                String var20 = var16.n();
                String var21 = this.G0(var16);
                h0 var22 = new h0(this, var20, var21, var15, var19);
                Object var23 = this.k.put(var19, var22);
                String var24 = var22.n();
                String var25 = var22.v();
                Object var26 = this.l.put(var24, var25);
                return var22;
            }
        }
        h0 var27 = this.y0();
        return var27;
    }

    private String L0(ArrayList p0, String p1, String p2, String p3, String p4) {
        StringBuilder var1 = new StringBuilder();
        if (p1 != null) {
            boolean var2 = p1.equals(p4);
            if (var2) {
                StringBuilder var3 = var1.insert(0, p3);
            } else {
                int var4 = p0.size();
                if (0 < var4) {
                    Object var5 = p0.get(0);
                    String var6 = var5.a.m();
                    boolean var7 = p1.equals(var6);
                    if (!var7) { continue; }
                    String var8 = var5.a.p();
                    StringBuilder var9 = var1.insert(0, var8);
                    StringBuilder var10 = var1.insert(0, "/");
                } else {
                }
                if (p1 == null) {
                    b.e("what case is this?");
                } else {
                    boolean var11 = p1.equals(this.i);
                    if (!var11) {
                        boolean var12 = p1.equals("root");
                        if (var12) {
                        } else {
                            boolean var13 = "no-parent-id".equals(p1);
                            if (var13) {
                                StringBuilder var14 = var1.insert(0, ".hidden-system-folder");
                                StringBuilder var15 = var1.insert(0, "/");
                            } else {
                                boolean var16 = p1.equals(p1);
                                if (!var16) { break; }
                                b.e("what case is this?");
                                continue;
                            }
                        }
                    }
                }
            }
        }
        int var17 = var1.length();
        if (var17 == 0) {
            return null;
        }
        String var18 = var1.toString();
        return var18;
    }

    private boolean M0(String p0) {
        boolean var1 = "root".equals(p0);
        if (!var1) {
            if (this.i != null) {
                boolean var2 = this.i.equals(p0);
                if (var2) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    private static void N0(SharedPreferences p0, g1 p1, int p2) {
        StringBuilder var1 = new StringBuilder("version_");
        var1.append(p2);
        String var2 = var1.toString();
        int var3 = p0.getInt(var2, 0);
        if (var3 != 0) {
            return;
        }
        StringBuilder var4 = new StringBuilder("account_name_");
        var4.append(p2);
        String var5 = var4.toString();
        String var6 = p0.getString(var5, null);
        if (var6 == null) {
            return;
        }
        String var7 = m.z0(p1, var6);
        boolean var8 = var6.equals(var7);
        if (var8) {
            return;
        }
        SharedPreferences$Editor var9 = p0.edit();
        StringBuilder var10 = new StringBuilder("version_");
        var10.append(p2);
        String var11 = var10.toString();
        SharedPreferences$Editor var12 = var9.putInt(var11, 4);
        StringBuilder var13 = new StringBuilder("account_name_");
        var13.append(p2);
        String var14 = var13.toString();
        SharedPreferences$Editor var15 = var12.putString(var14, var7);
        StringBuilder var16 = new StringBuilder("display_name_");
        var16.append(p2);
        String var17 = var16.toString();
        SharedPreferences$Editor var18 = var15.remove(var17);
        var18.apply();
        return;
        throw var19;
    }

    public static String O0(String p0) {
        if (p0 == null) {
            return null;
        }
        String var1 = p0.replace(47, 95);
        return var1;
    }

    private List Q0(String p0) {
        ArrayList var1 = new ArrayList();
        a$c var2 = this.h.n();
        a$c$d var3 = var2.e();
        a$c$d var4 = var3.B("nextPageToken, files(kind,id,name,mimeType,parents,capabilities/canDownload,capabilities/canEdit,size,modifiedTime,createdTime,webContentLink,thumbnailLink,webViewLink,shortcutDeta");
        a$c$d var5 = var4.D(p0);
        Object var6 = var5.execute();
        List var7 = var6.k();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9) {
            Object var10 = var8.next();
            boolean var11 = var1.add(var10);
            continue;
        } else {
            String var14 = var6.l();
            a$c$d var15 = var5.C(var14);
        }
        var13.printStackTrace();
        a$c$d var16 = var12.C(null);
        String var17 = var12.z();
        if (var17 != null) {
            String var18 = var12.z();
            int var19 = var18.length();
            if (var19 > 0) { continue; }
        }
        return var1;
        throw var12;
    }

    private void R0(String p0) {
        Set var1 = this.k.keySet();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            boolean var5 = var4.startsWith(p0);
            if (!var5) { continue; }
            Object var6 = this.k.remove(var4);
            continue;
        }
        return;
    }

    public static String S0(ax.lf.c p0) {
        String var1 = p0.p();
        String var2 = m.O0(var1);
        return var2;
    }

    private void T0(j p0, k0 p1, String p2, long p3, Long p4, boolean p5, boolean p6, ax.q7.c p7, i p8) {
        ax.lf.c var1 = new ax.lf.c();
        String var2 = p0.s();
        ax.lf.c var3 = var1.z(var2);
        ax.lf.c var4 = var1.x(p2);
        if (p4 != null) {
            long var5 = p4.longValue();
            if (r4 > 0) {
                long var6 = p4.longValue();
                i var7 = new i(var6, r8);
                ax.lf.c var8 = var1.y(var7);
            }
        }
        if (p6) {
            String var9 = p0.n();
            if (var9 != null) {
            } else {
            }
        }
        InputStream var10 = p1.b();
        BufferedInputStream var11 = new BufferedInputStream(var10);
        y var12 = new y(p2, var11);
        if (r0 != 0) {
            y var13 = var12.h(p3, r6);
            continue;
            continue;
            continue;
        }
        y var19 = var12.g(false);
        if (0 != 0) {
            String var20 = this.G0(p0);
            a$c var21 = this.h.n();
            a$c$e var22 = var21.g(var20, var1, var12);
        } else {
            String var23 = this.J0(p0);
            if (var23 == null) { break; }
            List var24 = Arrays.asList(var23);
            ax.lf.c var25 = var1.A(var24);
            a$c var26 = this.h.n();
            a$c$b var27 = var26.c(var1, var12);
        }
        if (p4 != null) {
            long var28 = p4.longValue();
            if (0 > 0) {
                b var29 = var27.x("setModifiedDate", Boolean.TRUE);
            }
        }
        b var30 = var27.m();
        b var31 = var30.n(false);
        b var32 = var30.m(1048576);
        m$a var33 = new m$a(this, p7, var10, p8, p3, r6);
        b var34 = var30.s(var33);
        Object var35 = var27.execute();
        if (p7 != null) {
            boolean var36 = p7.isCancelled();
            if (!var36) {
            } else {
                a var37 = new a();
                throw var37;
                continue;
                continue;
                continue;
            }
        }
        if (var35 != null) {
            if (var10 != null) {
                var10.close();
            }
            return;
        }
        j var43 = new j("GoogleDrive insert() returns null");
        throw var43;
        continue;
        continue;
        continue;
        continue;
        continue;
        j var49 = new j("Dst parent not found");
        throw var49;
        if (p7 != null) {
            boolean var50 = p7.isCancelled();
            if (var50) {
                a var51 = new a();
                throw var51;
            }
        }
        j var52 = this.x0("googledrive write file", var15);
        throw var52;
        if (var10 != null) {
            var10.close();
        }
        throw var14;
    }

    public static a n0(m p0) {
        return p0.h;
    }

    public static a o0(m p0, a p1) {
        p0.h = p1;
        return p1;
    }

    public static String p0(m p0, String p1) {
        p0.i = p1;
        return p1;
    }

    public static Logger q0() {
        return m.n;
    }

    public static boolean r0(m p0, boolean p1) {
        p0.j = p1;
        return p1;
    }

    public static String s0(SharedPreferences p0, g1 p1, int p2, String p3) {
        String var1 = m.E0(p0, p1, p2, p3);
        return var1;
    }

    public static String t0(g1 p0, String p1) {
        String var1 = m.z0(p0, p1);
        return var1;
    }

    private ArrayList u0() {
        ArrayList var1 = new ArrayList();
        a$c var2 = this.h.n();
        a$c$d var3 = var2.e();
        a$c$d var4 = var3.B("nextPageToken, files(id,name,parents)");
        a$c$d var5 = var4.D("trashed = false and mimeType = 'application/vnd.google-apps.folder'");
        Object var6 = var5.execute();
        List var7 = var6.k();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9) {
            Object var10 = var8.next();
            List var11 = var10.q();
            if (var11 != null) {
                int var12 = var11.size();
                if (var12 == 0) {
                } else {
                    int var13 = var11.size();
                    if (var13 == 1) {
                        Object var14 = var11.get(0);
                    } else {
                        StringBuilder var16 = new StringBuilder();
                        var16.append("parent:");
                        int var17 = var11.size();
                        var16.append(var17);
                        String var18 = var16.toString();
                        b.g(var18);
                        Object var19 = var11.get(0);
                        if ("no-parent-id" != null) {
                            String var20 = var10.m();
                            if (var20 == null) {
                            } else {
                                m$d var21 = new m$d(var10, "no-parent-id");
                                boolean var22 = var1.add(var21);
                                continue;
                            }
                        }
                        b.f();
                        continue;
                        String var23 = var6.l();
                        a$c$d var24 = var5.C(var23);
                    }
                }
            }
        }
        var15.printStackTrace();
        a$c$d var25 = var5.C(null);
        String var26 = var5.z();
        if (var26 != null) {
            String var27 = var5.z();
            int var28 = var27.length();
            if (var28 > 0) { continue; }
        }
        return var1;
    }

    private String v0(h0 p0) {
        String var1 = p0.n();
        String var2 = this.w0(var1);
        return var2;
    }

    private String w0(String p0) {
        return p0;
    }

    private j x0(String p0, Exception p1) {
        if ((p1 instanceof b)) {
            int var1 = p1.b();
            if (var1 == 403) {
                a var2 = p1.e();
                if (var2 != null) {
                    a var3 = p1.e();
                    List var4 = var3.k();
                    if (var4 == null) { break; }
                    Iterator var5 = var4.iterator();
                    boolean var6 = var5.hasNext();
                    if (!var6) { break; }
                    Object var7 = var5.next();
                    String var8 = var7.k();
                    boolean var9 = "quotaExceeded".equals(var8);
                    if (!var9) {
                        boolean var10 = "storageQuotaExceeded".equals(var8);
                        if (var10) {
                        } else {
                            boolean var11 = "forbidden".equals(var8);
                            if (!var11) {
                                boolean var12 = "insufficientPermissions".equals(var8);
                                if (var12) { break; }
                                boolean var13 = "insufficientParentPermissions".equals(var8);
                                if (!var13) { continue; }
                            }
                            e var14 = new e(p1);
                            return var14;
                        }
                    }
                    s var15 = new s(p1);
                    return var15;
                }
            }
            if (var1 != 404) { break; }
            a var16 = p1.e();
            if (var16 == null) { break; }
            a var17 = p1.e();
            List var18 = var17.k();
            if (var18 == null) { break; }
            Iterator var19 = var18.iterator();
            boolean var20 = var19.hasNext();
            if (!var20) { break; }
            Object var21 = var19.next();
            String var22 = var21.k();
            boolean var23 = "notFound".equals(var22);
            if (!var23) { continue; }
            t var24 = new t(p1);
            return var24;
        }
        if ((p1 instanceof t)) {
            String var25 = p1.c();
            int var26 = p1.b();
            if (var26 == 403) {
                boolean var27 = "Forbidden".equalsIgnoreCase(var25);
                if (var27) {
                    e var28 = new e(p1);
                    return var28;
                }
            }
            if (var26 == 404) {
                boolean var29 = "Not Found".equalsIgnoreCase(var25);
                if (var29) {
                    t var30 = new t(p1);
                    return var30;
                }
            }
        }
        String var31 = p1.getMessage();
        if (var31 != null) {
            String var32 = p1.getMessage();
            boolean var33 = var32.startsWith("NetworkError");
            if (var33) {
                q var34 = new q(p1);
                return var34;
            }
        }
        j var35 = d.b(p0, p1);
        return var35;
    }

    private h0 y0() {
        h0 var1 = new h0(this, "/.hidden-system-folder", true, true);
        return var1;
    }

    private static String z0(g1 p0, String p1) {
        a var1 = a.a();
        String var2 = var1.b(i.W0);
        String var3 = p0.e(var2, p1);
        return var3;
    }

    public j A(String p0) {
        if (this.h != null) {
            boolean var1 = this.k.containsKey(p0);
            if (var1) {
                Object var2 = this.k.get(p0);
                return var2;
            }
            boolean var3 = h1.a.equals(p0);
            if (var3) {
                h0 var4 = new h0(this, p0);
                return var4;
            }
            boolean var5 = "/.hidden-system-folder".equals(p0);
            if (var5) {
                h0 var6 = this.y0();
                return var6;
            }
            String var7 = h1.s(p0);
            j var8 = this.A(var7);
            String var9 = h1.h(p0);
            String var10 = this.A0(var9);
            boolean var11 = var8.h();
            if (var11) {
                boolean var12 = var8.isDirectory();
                if (var12) {
                    String var13 = this.G0(var8);
                    StringBuilder var14 = new StringBuilder("'");
                    var14.append(var13);
                    var14.append("' in parents and name = '");
                    var14.append(var10);
                    var14.append("' and trashed = false");
                    String var15 = var14.toString();
                    List var16 = this.Q0(var15);
                    if (var16 != null) {
                        int var17 = var16.size();
                        if (var17 > 0) {
                            Object var18 = var16.get(0);
                            String var19 = var8.n();
                            String var20 = this.G0(var8);
                            h0 var21 = new h0(this, var19, var20, var18, p0);
                            boolean var22 = var21.isDirectory();
                            if (var22) {
                                Object var23 = this.k.put(p0, var21);
                                String var24 = var21.n();
                                String var25 = var21.v();
                                Object var26 = this.l.put(var24, var25);
                                return var21;
                                continue;
                                continue;
                            } else {
                                return var21;
                                boolean var31 = var9.contains("_");
                                if (!var31) { break; }
                                StringBuilder var32 = new StringBuilder("'");
                                var32.append(var13);
                                var32.append("' in parents and trashed = false");
                                String var33 = var32.toString();
                                List var34 = this.Q0(var33);
                                if (var34 == null) { break; }
                                int var35 = var34.size();
                                if (var35 <= 0) { break; }
                                Iterator var36 = var34.iterator();
                                boolean var37 = var36.hasNext();
                                if (!var37) { break; }
                                Object var38 = var36.next();
                                String var39 = m.S0(var38);
                                boolean var40 = var39.equals(var9);
                                if (!var40) { continue; }
                                String var41 = var8.n();
                                String var42 = this.G0(var8);
                                h0 var43 = new h0(this, var41, var42, var38, p0);
                                boolean var44 = var43.isDirectory();
                                if (!var44) { break; }
                                Object var45 = this.k.put(p0, var43);
                                String var46 = var43.n();
                                String var47 = var43.v();
                                Object var48 = this.l.put(var46, var47);
                                return var43;
                                String var49 = var8.n();
                                String var50 = this.G0(var8);
                                h0 var51 = new h0(this, var49, var50, p0);
                                return var51;
                                h0 var52 = new h0(this, p0);
                                return var52;
                                var27.printStackTrace();
                                j var53 = this.x0("GoogleDrive getFileInfo", var27);
                                throw var53;
                            }
                        }
                    }
                }
            }
            b var54 = ax.jm.c.h();
            b var55 = var54.f();
            b var56 = var55.b("GoogleDrive queryFiles null");
            b var57 = var56.l(var30);
            var57.h();
            j var58 = this.x0("GoogleDrive getFileInfo null", var30);
            throw var58;
        }
        h var59 = new h("Service is not connected!");
        throw var59;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (p2 != null) {
            boolean var1 = p2.startsWith("url=");
            if (!var1) {
            } else {
                String var2 = p2.substring(4);
            }
        }
        j var5 = this.A(p1);
        String var6 = var5.Z();
        if (var6 == null) {
            return null;
        }
        String var7 = var5.Z();
        q var8 = this.h.e();
        g var9 = new g(var7);
        p var10 = var8.a(var9);
        s var11 = var10.b();
        ByteArrayOutputStream var12 = new ByteArrayOutputStream();
        var11.b(var12);
        byte[] var13 = var12.toByteArray();
        ByteArrayInputStream var14 = new ByteArrayInputStream(var13);
        return var14;
        var3.printStackTrace();
        return null;
    }

    public boolean C(j p0) {
        return true;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1) {
            String var2 = p0.v();
            boolean var3 = "/.hidden-system-folder".equals(var2);
            if (!var3) {
                boolean var4 = p0.isDirectory();
                b.c(var4);
                List var5 = this.D0(p0);
                Iterator var6 = var5.iterator();
                boolean var7 = var6.hasNext();
                if (var7) {
                    Object var8 = var6.next();
                    boolean var9 = var8.isDirectory();
                    if (!var9) { continue; }
                    String var10 = var8.v();
                    Object var11 = this.k.put(var10, var8);
                    String var12 = var8.n();
                    String var13 = var8.v();
                    Object var14 = this.l.put(var12, var13);
                    continue;
                }
                return var5;
            }
            e var15 = new e();
            throw var15;
        }
        e.n();
        return null;
    }

    public List D0(h0 p0) {
        ArrayList var1 = new ArrayList();
        String var2 = this.G0(p0);
        boolean var3 = this.a();
        if (var3) {
            a$c var4 = this.h.n();
            a$c$d var5 = var4.e();
            a$c$d var6 = var5.B("nextPageToken, files(kind,id,name,mimeType,parents,capabilities/canDownload,capabilities/canEdit,size,modifiedTime,createdTime,webContentLink,thumbnailLink,webViewLink,shortcutDeta");
            StringBuilder var7 = new StringBuilder("'");
            var7.append(var2);
            var7.append("' in parents and trashed = false");
            String var8 = var7.toString();
            a$c$d var9 = var6.D(var8);
            Object var10 = var9.execute();
            List var11 = var10.k();
            Iterator var12 = var11.iterator();
            boolean var13 = var12.hasNext();
            if (var13) {
                Object var14 = var12.next();
                String var15 = p0.n();
                String var16 = this.G0(p0);
                String var17 = p0.v();
                String var18 = m.S0(var14);
                String var19 = h1.R(var17, var18);
                h0 var20 = new h0(this, var15, var16, var14, var19);
                boolean var21 = var1.add(var20);
                continue;
                continue;
                continue;
            }
            String var27 = var10.l();
            a$c$d var28 = var9.C(var27);
            String var29 = var9.z();
            if (var29 != null) {
                String var30 = var9.z();
                int var31 = var30.length();
                if (var31 > 0) { continue; }
                b var32 = ax.jm.c.h();
                b var33 = var32.f();
                b var34 = var33.d("GoogleDrive: getChildFileList : OOM");
                b var35 = var34.l(var22);
                var35.h();
                g.m(var22);
                return null;
                b var36 = ax.jm.c.h();
                b var37 = var36.f();
                b var38 = var37.d("GoogleDrive: getChildFileList");
                b var39 = var38.l(var23);
                var39.h();
                g.m(var23);
                return null;
                j var40 = this.x0("GD getChildList", var25);
                throw var40;
            }
        }
        return var1;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        String var1 = p0.Z();
        if (var1 == null) {
            return null;
        }
        StringBuilder var2 = new StringBuilder("url=");
        String var3 = p0.Z();
        String var4 = Uri.encode(var3);
        var2.append(var4);
        String var5 = var2.toString();
        boolean var6 = d0.N(p0);
        if (var6) {
            String var7 = e0.g0(p0, var5);
            return var7;
        }
        return null;
    }

    public void G(j p0) {
        if (this.h != null) {
            boolean var1 = p0.h();
            if (var1) {
                String var2 = p0.v();
                this.R0(var2);
                ax.lf.c var3 = new ax.lf.c();
                ax.lf.c var4 = var3.B(Boolean.TRUE);
                a$c var5 = this.h.n();
                String var6 = p0.n();
                a$c$e var7 = var5.f(var6, var3);
                Object var8 = var7.execute();
                return;
            } else {
                t var11 = new t();
                throw var11;
                g.m(var9);
                return;
            }
            var10.printStackTrace();
            j var12 = this.x0("GoogleDrive deleteFileRecursively", var10);
            throw var12;
        }
        h var13 = new h("Service is not connected!");
        throw var13;
    }

    public InputStream H(j p0, long p1) {
        if (this.h != null) {
            ax.lf.c var1 = p0.X();
            if (var1 != null) {
                String var2 = this.G0(p0);
                a$c var3 = this.h.n();
                a$c$c var4 = var3.d(var2);
                if (r3 != 0) {
                    m var5 = var4.n();
                    StringBuilder var6 = new StringBuilder("bytes=");
                    var6.append(p1, r7);
                    var6.append("-");
                    String var7 = var6.toString();
                    m var8 = var5.H(var7);
                } else {
                    InputStream var12 = var4.i();
                    return var12;
                    StringBuilder var13 = new StringBuilder("The file doesn't have any content stored on Drive : ");
                    boolean var14 = p0.h();
                    var13.append(var14);
                    String var15 = var13.toString();
                    j var16 = new j(var15);
                    throw var16;
                    g.m(var9);
                    return null;
                }
            }
            j var17 = this.x0("googledrive getInputstream", var10);
            throw var17;
        }
        h var18 = new h("Service is not connected!");
        throw var18;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        p2.H();
        String var1 = this.B0();
        m$e var2 = new m$e(this, p1, var1, p2);
        o var3 = var2.i(new Object[0]);
        this.m = var2;
        return;
    }

    public boolean J() {
        return false;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, ax.q7.c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        this.T0(p0, p1, p2, p3, r6, p4, p6, null, p7, p8);
        return;
    }

    public void L(j p0, j p1, ax.q7.c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var2 = p0.h();
        if (var2) {
            ax.lf.c var3 = new ax.lf.c();
            long var4 = p0.j();
            if (r5 >= 0) {
                i var5 = new i(var4, r2);
                ax.lf.c var6 = var3.y(var5);
            }
            String var7 = p1.s();
            ax.lf.c var8 = var3.z(var7);
            String var9 = p0.K();
            String var10 = p1.K();
            boolean var11 = var9.equals(var10);
            if (!var11) {
                String var12 = this.J0(p1);
                if (var12 != null) {
                    List var13 = Arrays.asList(var12);
                    ax.lf.c var14 = var3.A(var13);
                } else {
                    a.m("Dst parent not found");
                    return;
                }
            }
            long var15 = p0.i();
            a$c var16 = this.h.n();
            String var17 = this.v0(p0);
            a$c$a var18 = var16.a(var17, var3);
            Object var19 = var18.execute();
            if (var19 != null) {
                if (p3 != null) {
                    p3.a(var15, p1, var15, p1);
                    return;
                } else {
                    return;
                    j var22 = new j("GoogleDrive copy returns null");
                    throw var22;
                }
            }
            j var23 = this.x0("GD copyFile", var20);
            throw var23;
        }
        t var24 = new t("not existing source file");
        throw var24;
    }

    public void M(j p0, j p1, ax.q7.c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var2 = p0.h();
        if (var2) {
            boolean var3 = p0.isDirectory();
            if (var3) {
                String var4 = p0.v();
                this.R0(var4);
            }
            long var5 = p0.i();
            ax.lf.c var6 = new ax.lf.c();
            long var7 = p0.j();
            i var8 = new i(var7, r4);
            ax.lf.c var9 = var6.y(var8);
            String var10 = p1.s();
            ax.lf.c var11 = var6.z(var10);
            a$c var12 = this.h.n();
            String var13 = this.v0(p0);
            a$c$e var14 = var12.f(var13, var6);
            String var15 = p0.K();
            String var16 = p1.K();
            boolean var17 = var15.equals(var16);
            if (!var17) {
                String var18 = this.J0(p0);
                String var19 = this.J0(p1);
                if (var19 != null) {
                    if (var18 != null) {
                        a$c$e var20 = var14.A(var19);
                        a$c$e var21 = var14.C(var18);
                    } else {
                        j var24 = new j("Source parent does not exist");
                        throw var24;
                        j var25 = new j("Target parent does not exist");
                        throw var25;
                        a$c$e var26 = var14.B("name");
                        Object var27 = var14.execute();
                        if (var27 != null) {
                            if (p3 != null) {
                                p3.a(var5, r1, var5, r1);
                            }
                            return;
                        }
                        j var28 = new j("result is null");
                        throw var28;
                    }
                }
            }
            j var29 = this.x0("GD moveFile", var22);
            throw var29;
        }
        e.n();
        return;
    }

    public boolean N(j p0) {
        String var1 = p0.K();
        j var2 = this.A(var1);
        boolean var3 = var2.h();
        if (!var3) {
            return false;
        }
        boolean var4 = p0.h();
        if (var4) {
            return false;
        }
        ax.lf.c var5 = new ax.lf.c();
        String var6 = p0.s();
        ax.lf.c var7 = var5.z(var6);
        ax.lf.c var8 = var5.x("application/vnd.google-apps.folder");
        String var9 = this.G0(var2);
        List var10 = Arrays.asList(var9);
        ax.lf.c var11 = var5.A(var10);
        a$c var12 = this.h.n();
        a$c$b var13 = var12.b(var5);
        Object var14 = var13.execute();
        if (var14 != null) {
            String var15 = p0.v();
            String var16 = var2.n();
            String var17 = this.G0(var2);
            h0 var18 = new h0(this, var16, var17, var14, var15);
            Object var19 = this.k.put(var15, var18);
            String var20 = var18.n();
            String var21 = var18.v();
            Object var22 = this.l.put(var20, var21);
            return true;
            continue;
            continue;
        }
        return false;
        var23.printStackTrace();
        return false;
    }

    public boolean O(j p0) {
        String var1 = p0.K();
        j var2 = this.A(var1);
        boolean var3 = var2.h();
        if (!var3) {
            return false;
        }
        boolean var4 = p0.h();
        if (var4) {
            return false;
        }
        ax.lf.c var5 = new ax.lf.c();
        String var6 = p0.s();
        ax.lf.c var7 = var5.z(var6);
        String var8 = p0.m();
        ax.lf.c var9 = var5.x(var8);
        String var10 = this.G0(var2);
        List var11 = Arrays.asList(var10);
        ax.lf.c var12 = var5.A(var11);
        a$c var13 = this.h.n();
        a$c$b var14 = var13.b(var5);
        Object var15 = var14.execute();
        if (var15 != null) {
            return true;
        }
        return false;
        var16.printStackTrace();
        return false;
    }

    public boolean P() {
        return true;
    }

    public List P0(String p0, ArrayList p1, String p2, String p3, String p4) {
        ArrayList var1 = new ArrayList();
        a$c var2 = this.h.n();
        a$c$d var3 = var2.e();
        a$c$d var4 = var3.B("nextPageToken, files(kind,id,name,mimeType,parents,capabilities/canDownload,capabilities/canEdit,size,modifiedTime,createdTime,webContentLink,thumbnailLink,webViewLink,shortcutDeta");
        a$c$d var5 = var4.D(p0);
        Object var6 = var5.execute();
        List var7 = var6.k();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9) {
            Object var10 = var8.next();
            String var11 = this.H0(var10);
            if (p4 != null) {
                boolean var12 = p4.equals(var11);
                if (var12) {
                } else {
                    if (0 == 0) {
                        if (p1 != null) {
                            String var14 = this.L0(p1, var11, p2, p3, p4);
                            if (var14 != null) {
                            } else {
                            }
                            b.c(false);
                        }
                    }
                    if (var14 == null) {
                        h0 var15 = this.K0(var10, p2, p3, p4);
                        String var16 = var15.v();
                    } else {
                        continue;
                        String var18 = m.S0(var10);
                        String var19 = h1.R(var16, var18);
                        h0 var20 = new h0(this, var11, var11, var10, var19);
                        boolean var21 = var1.add(var20);
                        continue;
                        String var22 = var6.l();
                        a$c$d var23 = var5.C(var22);
                    }
                }
            }
        }
        var13.printStackTrace();
        a$c$d var24 = var5.C(null);
        String var25 = var5.z();
        if (var25 != null) {
            String var26 = var5.z();
            int var27 = var26.length();
            if (var27 > 0) { continue; }
        }
        return var1;
    }

    public void Q(j p0) {
        this.G(p0);
        return;
    }

    public boolean R(j p0, j p1) {
        return true;
    }

    public boolean a() {
        return this.j;
    }

    public void b() {
        this.k.clear();
        this.l.clear();
        return;
    }

    public boolean b0() {
        return true;
    }

    public boolean j0() {
        return true;
    }

    public boolean k0() {
        return true;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, ax.q7.c p5) {
        if (!p3) {
            this.o(p0, p1, p2, p3, p4, p5);
            return;
        } else {
            String var2 = this.A0(p1);
            boolean var3 = h1.F(p0);
            if (var3) {
                StringBuilder var4 = new StringBuilder("name contains '");
                var4.append(var2);
                var4.append("' and trashed = false");
                String var5 = var4.toString();
                List var6 = this.P0(var5, null, null, null, null);
            } else {
                b var9 = b.k();
                List var10 = var9.g(p0);
                if (var10 != null) {
                    ArrayList var11 = new ArrayList(var10);
                    u var12 = u.c("Search");
                    List var13 = u.g(var11, var12);
                    List var14 = e0.k(var13, p1, p2, false);
                    if (var14 != null) {
                        boolean var15 = var14.isEmpty();
                        if (!var15) {
                            p4.c0(var14, false);
                        }
                    }
                }
                String var16 = p0.v();
                String var17 = p0.n();
                String var18 = this.G0(p0);
                ArrayList var19 = this.u0();
                HashSet var20 = this.C0(var19, var18);
                StringBuilder var21 = new StringBuilder();
                Iterator var22 = var20.iterator();
                boolean var23 = var22.hasNext();
                if (var23) {
                    Object var24 = var22.next();
                    if (1 != 0) {
                    } else {
                        var21.append(" or ");
                    }
                    var21.append("'");
                    var21.append(var24);
                    var21.append("' in parents");
                    if ((0 + 0) >= 300) {
                        StringBuilder var25 = new StringBuilder();
                        var25.append("name contains '");
                        var25.append(var2);
                        var25.append("' and (");
                        String var26 = var21.toString();
                        var25.append(var26);
                        var25.append(") and trashed = false");
                        String var27 = var25.toString();
                        ArrayList var28 = new ArrayList();
                        List var29 = this.P0(var27, var19, var17, var16, var18);
                        boolean var30 = var28.addAll(var29);
                        List var31 = e0.k(var28, null, p2, false);
                        if (var31 != null) {
                            boolean var32 = var31.isEmpty();
                            if (!var32) {
                                p4.c0(var31, false);
                                continue;
                            }
                        }
                        var21.setLength(0);
                    }
                    continue;
                }
                ArrayList var36 = new ArrayList();
                int var37 = var21.length();
                if (var37 > 0) {
                    StringBuilder var38 = new StringBuilder();
                    var38.append("name contains '");
                    var38.append(var2);
                    var38.append("' and (");
                    String var39 = var21.toString();
                    var38.append(var39);
                    var38.append(") and trashed = false");
                    String var40 = var38.toString();
                    List var41 = this.P0(var40, var19, var17, var16, var18);
                    boolean var42 = var36.addAll(var41);
                } else {
                }
                if (var36 == null) {
                    return;
                }
                List var43 = e0.k(var36, null, p2, false);
                p4.c0(var43, true);
                return;
            }
            j var44 = this.x0("do search", var7);
            throw var44;
        }
        throw var1;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, ax.q7.c p7, i p8) {
        this.T0(p0, p1, p2, p3, r5, p4, p6, 1, p7, p8);
        return;
    }

    public void n(j p0) {
        if ((p0 instanceof h0)) {
            boolean var1 = p0.g();
            if (var1) {
                ax.lf.c var2 = p0.X();
                if (var2 != null) {
                    c$f var3 = var2.r();
                    if (var3 != null) {
                        c$f var4 = var2.r();
                        String var5 = var4.k();
                        a$c var6 = this.h.n();
                        a$c$c var7 = var6.d(var5);
                        a$c$c var8 = var7.A("size");
                        Object var9 = var8.execute();
                        if (var9 != null) {
                            Long var10 = var9.s();
                            if (var10 != null) {
                                Long var11 = var9.s();
                                long var12 = var11.longValue();
                                p0.c0(var12, var10);
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                }
            }
            g.m(var13);
            return;
        }
        Class var14 = p0.getClass();
        String var15 = var14.getName();
        String var16 = "Invalid File Type :".concat(var15);
        j var17 = new j(var16);
        throw var17;
    }

    public s1 z() {
        a$a var1 = this.h.m();
        a$a$a var2 = var1.a();
        a$a$a var3 = var2.A("storageQuota");
        Object var4 = var3.execute();
        if (var4 != null) {
            a$b var5 = var4.k();
            if (var5 != null) {
                a$b var6 = var4.k();
                Long var7 = var6.k();
                a$b var8 = var4.k();
                Long var9 = var8.l();
                if (var7 != null) {
                    if (var9 != null) {
                        long var10 = var7.longValue();
                        long var11 = var9.longValue();
                        s1 var12 = new s1(var10, r3, var11, r5);
                        return var12;
                    } else {
                        StringBuilder var15 = new StringBuilder("no total :");
                        var15.append(var7);
                        var15.append(",");
                        var15.append(var9);
                        String var16 = var15.toString();
                        j var17 = new j(var16);
                        throw var17;
                        j var18 = new j("No storage Quota");
                        throw var18;
                    }
                }
            }
        }
        j var19 = this.x0("GD getStorageSpace", var13);
        throw var19;
    }
}
