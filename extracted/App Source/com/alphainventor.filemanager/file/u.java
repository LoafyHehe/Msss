// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.q7.c;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.o1;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class u extends i {

    private Map h;

    public u() {
        super();
        this.h = Collections.EMPTY_MAP;
        return;
    }

    private int n0(Uri p0, boolean p1) {
        if (p1) {
            ContentValues var1 = new ContentValues();
            Integer var2 = Integer.valueOf(0);
            var1.put("is_trashed", var2);
            Context var3 = this.p();
            ContentResolver var4 = var3.getContentResolver();
            Bundle var5 = u.v0();
            int var6 = var4.update(p0, var1, var5);
            return var6;
        } else {
            Context var8 = this.p();
            ContentResolver var9 = var8.getContentResolver();
            Bundle var10 = u.v0();
            int var11 = var9.delete(p0, var10);
            return var11;
        }
        j var12 = new j("Could not change MediaStore recycle bin item", var7);
        throw var12;
    }

    private String p0() {
        o0 var1 = this.v();
        int var2 = var1.b();
        if (var2 == 0) {
            return "external";
        }
        if (var2 != 1) {
            if (var2 != 2) {
                if (var2 >= 100) {
                } else {
                    a.m("Invalid MediaStore trash storage key");
                    return null;
                }
            }
        }
        o0 var3 = a.r(var2);
        String var4 = var3.e();
        boolean var5 = TextUtils.isEmpty(var4);
        if (!var5) {
            Context var6 = this.p();
            Object var7 = var6.getSystemService("storage");
            if (var7 != null) {
                File var8 = new File(var4);
                StorageVolume var9 = var7.getStorageVolume(var8);
            } else {
            }
            if (0 != 0) {
                String var10 = 0.getMediaStoreVolumeName();
            } else {
            }
            boolean var11 = TextUtils.isEmpty(null);
            if (!var11) {
                return null;
            }
            a.m("MediaStore trash volume unavailable");
            return null;
        }
        a.m("MediaStore trash storage unavailable");
        return null;
    }

    public static o1 r0(Context p0) {
        boolean var1 = t.k1();
        if (!var1) {
            o1 var2 = new o1(0L, r1, 0L, r1);
            return var2;
        }
        o1 var3 = u.u0(p0);
        return var3;
    }

    private InputStream s0(Uri p0) {
        Context var1 = this.p();
        ContentResolver var2 = var1.getContentResolver();
        Size var3 = new Size(512, 512);
        Bitmap var4 = var2.loadThumbnail(p0, var3, null);
        ByteArrayOutputStream var5 = new ByteArrayOutputStream();
        boolean var6 = var4.compress(Bitmap$CompressFormat.PNG, 100, var5);
        if (!var6) {
            var4.recycle();
            return null;
        }
        byte[] var7 = var5.toByteArray();
        ByteArrayInputStream var8 = new ByteArrayInputStream(var7);
        var4.recycle();
        return var8;
        if (var4 != null) {
            var4.recycle();
        }
        throw var9;
        if (var4 != null) {
            var4.recycle();
        }
        return var9;
    }

    private List t0() {
        ArrayList var1 = new ArrayList();
        Context var2 = this.p();
        ContentResolver var3 = var2.getContentResolver();
        String var4 = this.p0();
        Uri var5 = MediaStore$Files.getContentUri(var4);
        Bundle var6 = u.v0();
        Cursor var7 = var3.query(var5, tmp, var6, null);
        if (var7 != null) {
            boolean var8 = var7.moveToNext();
            if (var8) {
                long var9 = var7.getLong(0);
                String var10 = var7.getString(1);
                String var11 = var7.getString(2);
                String var12 = var7.getString(3);
                boolean var13 = TextUtils.isEmpty(var10);
                if (var13) { continue; }
                boolean var14 = TextUtils.isEmpty(var11);
                if (var14) { continue; }
                boolean var15 = h1.B(var11);
                if (!var15) {
                    continue;
                }
                Uri var16 = MediaStore$Files.getContentUri(var10);
                Uri var17 = ContentUris.withAppendedId(var16, var9, var5);
                StringBuilder var18 = new StringBuilder();
                var18.append("/");
                var18.append(var10);
                var18.append("/");
                var18.append(var9, var5);
                var18.append("/");
                var18.append(var11);
                String var19 = var18.toString();
                StringBuilder var20 = new StringBuilder();
                var20.append("/");
                if (var12 == null) {
                } else {
                    var20.append(var12);
                    var20.append(var11);
                    String var22 = var20.toString();
                    long var23 = var7.getLong(6);
                    long var24 = var7.getLong(7);
                    String var25 = var7.getString(4);
                    long var26 = var7.getLong(5);
                    s0 var27 = new s0(this, var19, var17, var22, var25, var26, r17, (var23 * 1000L), r19, var24, r21);
                    boolean var28 = var1.add(var27);
                    continue;
                    var7.close();
                    return var1;
                    j var30 = new j("Could not query MediaStore recycle bin");
                    throw var30;
                }
            }
        }
        if (var7 != null) {
            var7.close();
            var21.addSuppressed(var31);
        }
        throw var21;
        j var32 = new j("Could not query MediaStore recycle bin", var29);
        throw var32;
    }

    private static o1 u0(Context p0) {
        ContentResolver var1 = p0.getContentResolver();
        Uri var2 = MediaStore$Files.getContentUri("external");
        Bundle var3 = u.v0();
        Cursor var4 = var1.query(var2, var2, var3, null);
        if (var4 != null) {
            boolean var5 = var4.moveToNext();
            if (var5) {
                long var6 = var4.getLong(0);
                continue;
            } else {
                o1 var8 = new o1(0L, var2, 0L, 0);
                var4.close();
                return var8;
                j var10 = new j("Could not query MediaStore recycle bin size");
                throw var10;
            }
        }
        if (var4 != null) {
            var4.close();
            var7.addSuppressed(var11);
        }
        throw var7;
        j var12 = new j("Could not query MediaStore recycle bin size", var9);
        throw var12;
    }

    private static Bundle v0() {
        Bundle var1 = new Bundle();
        var1.putInt("android:query-arg-match-trashed", 3);
        var1.putString("android:query-arg-sql-selection", "is_trashed = 1");
        return var1;
    }

    public j A(String p0) {
        Object var1 = this.h.get(p0);
        if (var1 != null) {
            return var1;
        }
        s0 var2 = new s0(this, p0);
        return var2;
    }

    public InputStream B(String p0, String p1, String p2) {
        boolean var1 = t.k1();
        if (var1) {
            boolean var2 = TextUtils.isEmpty(p2);
            if (var2) {
            } else {
                Uri var3 = Uri.parse(p2);
                InputStream var4 = this.s0(var3);
                return var4;
            }
        }
        return null;
    }

    public boolean C(j p0) {
        return false;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = h1.F(p0);
        if (var1) {
            boolean var2 = t.k1();
            if (!var2) {
                return Collections.EMPTY_LIST;
            }
            List var3 = this.t0();
            HashMap var4 = new HashMap();
            Iterator var5 = var3.iterator();
            boolean var6 = var5.hasNext();
            if (var6) {
                Object var7 = var5.next();
                String var8 = var7.v();
                Object var9 = var4.put(var8, var7);
                continue;
            }
            this.h = var4;
            return var3;
        }
        a.m("MediaStore recycle bin has no subfolders");
        return null;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        boolean var1 = t.k1();
        if (var1) {
            boolean var2 = p0.isDirectory();
            if (!var2) {
                if (!(p0 instanceof s0)) {
                } else {
                    String var3 = p0.m();
                    Uri var4 = p0.W();
                    if (var4 != null) {
                        if (var3 != null) {
                            boolean var5 = var3.startsWith("image/");
                            if (!var5) {
                                boolean var6 = var3.startsWith("video/");
                                if (var6) { break; }
                            } else {
                                String var7 = var4.toString();
                                String var8 = e0.g0(p0, var7);
                                return var8;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public void G(j p0) {
        this.Q(p0);
        return;
    }

    public InputStream H(j p0, long p1) {
        j var1 = new j("Restore the file before opening");
        throw var1;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        this.g0(p2, true, null);
        return;
    }

    public boolean J() {
        return false;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        j var1 = new j("Cannot write to the MediaStore recycle bin");
        throw var1;
    }

    public void L(j p0, j p1, c p2, i p3) {
        j var1 = new j("Restore the file before copying");
        throw var1;
    }

    public void M(j p0, j p1, c p2, i p3) {
        j var1 = new j("Restore the file before moving");
        throw var1;
    }

    public boolean N(j p0) {
        return false;
    }

    public boolean O(j p0) {
        return false;
    }

    public boolean P() {
        return false;
    }

    public void Q(j p0) {
        int var1 = this.o0(p0, false);
        return;
    }

    public boolean R(j p0, j p1) {
        return false;
    }

    public boolean a() {
        return true;
    }

    public void b() {
        this.h = Collections.EMPTY_MAP;
        return;
    }

    public boolean d0(j p0) {
        return false;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        j var1 = new j("Use the recycle bin name filter");
        throw var1;
    }

    public int o0(j p0, boolean p1) {
        boolean var1 = t.k1();
        if (var1) {
            if ((p0 instanceof s0)) {
                o0 var2 = this.v();
                o0 var3 = p0.I();
                boolean var4 = var2.equals(var3);
                if (var4) {
                    Uri var5 = p0.W();
                    if (var5 != null) {
                        int var6 = this.n0(var5, p1);
                        return var6;
                    }
                    a.m("Cannot change the recycle bin root");
                    return 0;
                }
            }
        }
        a.m("Invalid MediaStore recycle bin item");
        return 0;
    }

    public Uri q0(j p0) {
        boolean var1 = t.k1();
        if (var1) {
            if (!(p0 instanceof s0)) {
            } else {
                Uri var2 = p0.W();
                if (var2 == null) {
                    return null;
                }
                Context var3 = this.p();
                ContentResolver var4 = var3.getContentResolver();
                Cursor var5 = var4.query(var2, var4, null, null, null);
                if (var5 != null) {
                    boolean var6 = var5.moveToFirst();
                    if (var6) {
                        int var7 = var5.getInt(1);
                        if (var7 != 0) {
                        } else {
                            String var8 = var5.getString(0);
                            boolean var9 = TextUtils.isEmpty(var8);
                            if (!var9) {
                                boolean var10 = var8.startsWith("/");
                                if (var10) { break; }
                                String var11 = h1.V(var8);
                                String var12 = h1.s(var11);
                                boolean var13 = TextUtils.isEmpty(var12);
                                if (!var13) { break; }
                            }
                            var5.close();
                            return null;
                            j var14 = j.G();
                            o0 var15 = var14.K(var12, null);
                            String var16 = e0.Z(var15, var12);
                            Uri var17 = Uri.parse(var16);
                            var5.close();
                            return var17;
                            var5.close();
                            var18.addSuppressed(var19);
                            throw var18;
                        }
                    }
                }
                if (var5 != null) {
                    continue;
                }
            }
        }
        return null;
    }
}
