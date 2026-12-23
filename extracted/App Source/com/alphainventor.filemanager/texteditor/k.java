// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.texteditor.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.content.Context;
import ax.vn.g;
import java.io.File;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutorService;

final class k {

    private static final ExecutorService g;
    private final File a;
    private final File b;
    private final File c;
    private final String d;
    private final Object e;
    private int f;

    static {
        Object var1 = new Object();
        ExecutorService var2 = Executors.newSingleThreadExecutor(var1);
        k.g = var2;
        return;
    }

    public k(Context p0, String p1, String p2) {
        super();
        Object var1 = new Object();
        this.e = var1;
        File var2 = p0.getNoBackupFilesDir();
        File var3 = new File(var2, "text-editor-autosave");
        this.a = var3;
        this.d = p1;
        File var4 = k.i(var3, p1);
        String var5 = l.l(p2, ".autosave");
        File var6 = new File(var4, var5);
        this.b = var6;
        String var7 = l.l(p2, ".meta");
        File var8 = new File(var4, var7);
        this.c = var8;
        return;
    }

    public static void a(k p0, int p1, Charset p2, String p3, long p4, long p5, g p6) {
        p0.s(p1, p2, p3, p4, r5, p5, r7, p6);
        return;
    }

    public static void b() {
        k.p();
        return;
    }

    public static void c(k p0) {
        p0.k();
        return;
    }

    public static void d(Runnable p0) {
        k.r(p0);
        return;
    }

    public static Thread e(Runnable p0) {
        Thread var1 = k.q(p0);
        return var1;
    }

    private static void h(File p0) {
        File[] var1 = p0.listFiles();
        if (var1 == null) {
        } else {
            long var2 = System.currentTimeMillis();
            if (0 < var1.length) {
                File[] var3 = var1[0].listFiles();
                if (var3 == null) {
                } else {
                    if (0 < var3.length) {
                        long var4 = var3[0].lastModified();
                        if (r13 >= 0) {
                        } else {
                            boolean var5 = var3[0].delete();
                            if (!var5) {
                                continue;
                            }
                        }
                        continue;
                    }
                    if (1 != 0) {
                        boolean var6 = var1[0].delete();
                    }
                }
                continue;
            }
        }
        return;
    }

    private static File i(File p0, String p1) {
        MessageDigest var1 = MessageDigest.getInstance("SHA-256");
        byte[] var2 = p1.getBytes(StandardCharsets.UTF_8);
        byte[] var3 = var1.digest(var2);
        if (0 < var3.length) {
            new char[(var3.length * var3.length)][(r5 * 0)] = new char[16][((r4 & var3[0]) >>> (r4 & var3[0]))];
            new char[(var3.length * var3.length)][((r5 * 0) + (r5 * 0))] = new char[16][(var3[0] & var3[0])];
            continue;
        }
        String var4 = new String(new char[(var3.length * var3.length)]);
        File var5 = new File(p0, var4);
        return var5;
        d.o("SHA-256 is not supported", var6);
        return null;
    }

    private void k() {
        StringBuilder var1 = new StringBuilder();
        String var2 = this.b.getPath();
        var1.append(var2);
        var1.append(".new");
        String var3 = var1.toString();
        File var4 = new File(var3);
        StringBuilder var5 = new StringBuilder();
        String var6 = this.b.getPath();
        var5.append(var6);
        var5.append(".bak");
        String var7 = var5.toString();
        File var8 = new File(var7);
        boolean var9 = this.b.delete();
        boolean var10 = var4.delete();
        boolean var11 = var8.delete();
        StringBuilder var12 = new StringBuilder();
        String var13 = this.c.getPath();
        var12.append(var13);
        var12.append(".new");
        String var14 = var12.toString();
        File var15 = new File(var14);
        StringBuilder var16 = new StringBuilder();
        String var17 = this.c.getPath();
        var16.append(var17);
        var16.append(".bak");
        String var18 = var16.toString();
        File var19 = new File(var18);
        boolean var20 = this.c.delete();
        boolean var21 = var15.delete();
        boolean var22 = var19.delete();
        File var23 = this.b.getParentFile();
        if (var23 != null) {
            boolean var24 = var23.delete();
        }
        return;
    }

    private boolean n(int p0) {
        if (p0 == this.f) {
        } else {
        }
        return false;
        throw var1;
    }

    private static void p() {
        return;
    }

    private static Thread q(Runnable p0) {
        j var1 = new j(p0);
        Thread var2 = new Thread(var1, "TextEditorAutoSave");
        return var2;
    }

    private static void r(Runnable p0) {
        Process.setThreadPriority(10);
        p0.run();
        return;
    }

    private void s(int p0, Charset p1, String p2, long p3, long p4, g p5) {
        boolean var1 = this.n(p0);
        if (!var1) {
            p5.R();
            return;
        }
        this.u(p1, p2, p3, r5, p4, r7, p5);
        boolean var2 = this.n(p0);
        if (!var2) {
            this.k();
        } else {
            p5.R();
            return;
        }
        p5.R();
        throw var3;
    }

    private void u(Charset p0, String p1, long p2, long p3, g p4) {
        File var1 = this.b.getParentFile();
        if (var1 != null) {
            boolean var2 = var1.exists();
            if (!var2) {
                boolean var3 = var1.mkdirs();
                if (!var3) {
                } else {
                    a var4 = new a(this.b);
                    FileOutputStream var5 = var4.d();
                    k$a var6 = new k$a(this, var5);
                    TextEditorActivity.Q0(var6, p0, p1, p4);
                    var4.b(var5);
                    this.w(p0, p1, p2, r8, p3, r10);
                    return;
                    continue;
                    continue;
                    if (0 != 0) {
                        var4.a(null);
                    } else {
                        this.k();
                    }
                    b var11 = c.q("TextEditor autosave failed");
                    String var12 = var7.getMessage();
                    String var13 = String.valueOf(var12);
                    b var14 = var11.g(var13);
                    var14.h();
                }
            }
        }
        return;
    }

    private void w(Charset p0, String p1, long p2, long p3) {
        a var1 = new a(this.c);
        FileOutputStream var2 = var1.d();
        DataOutputStream var3 = new DataOutputStream(var2);
        var3.writeInt(1);
        var3.writeUTF(this.d);
        String var4 = p0.name();
        var3.writeUTF(var4);
        var3.writeUTF(p1);
        var3.writeLong(p2, r8);
        var3.writeLong(p3, r10);
        long var5 = System.currentTimeMillis();
        var3.writeLong(var5, p1);
        var3.flush();
        var1.b(var2);
        return;
        if (var2 != null) {
            var1.a(var2);
        }
        throw var6;
    }

    public void f() {
        Object var1 = new Object();
        Future var2 = k.g.submit(var1);
        Object var3 = var2.get();
        return;
        b var5 = c.q("TextEditor autosave wait failed");
        String var6 = var4.getMessage();
        String var7 = String.valueOf(var6);
        b var8 = var5.g(var7);
        var8.h();
        Thread var9 = Thread.currentThread();
        var9.interrupt();
        return;
    }

    public void g() {
        k.h(this.a);
        return;
    }

    public void j() {
        this.f = (this.f + this.f);
        this.k();
        i var1 = new i(this);
        k.g.execute(var1);
        return;
        throw var2;
    }

    public boolean l() {
        boolean var1 = this.b.isFile();
        return var1;
    }

    public File m() {
        return this.b;
    }

    public boolean o(k$b p0, long p1, long p2) {
        if (p0 != null) {
            if (r2 >= 0) {
                if (r2 >= 0) {
                    boolean var1 = this.d.equals(p0.a);
                    if (var1) {
                        if (r2 == 0) {
                            if (p0.d == 0) {
                                long var2 = System.currentTimeMillis();
                                if (r8 < 0) { break; }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public k$b t() {
        StringBuilder var1 = new StringBuilder();
        String var2 = this.c.getPath();
        var1.append(var2);
        var1.append(".new");
        String var3 = var1.toString();
        File var4 = new File(var3);
        StringBuilder var5 = new StringBuilder();
        String var6 = this.c.getPath();
        var5.append(var6);
        var5.append(".bak");
        String var7 = var5.toString();
        File var8 = new File(var7);
        boolean var9 = var8.exists();
        if (var9) {
            a.c(var8, this.c);
        }
        boolean var10 = var4.exists();
        if (var10) {
            boolean var11 = this.c.exists();
            if (var11) {
                boolean var12 = var4.delete();
                if (!var12) {
                    StringBuilder var13 = new StringBuilder("Failed to delete outdated new file ");
                    var13.append(var4);
                    String var14 = var13.toString();
                    int var15 = Log.e("AtomicFile", var14);
                }
            }
        }
        FileInputStream var16 = new FileInputStream(this.c);
        DataInputStream var17 = new DataInputStream(var16);
        int var18 = var17.readInt();
        if (var18 != 1) {
            var17.close();
            return null;
        }
        String var19 = var17.readUTF();
        String var20 = var17.readUTF();
        Charset var21 = Charset.forName(var20);
        String var22 = var17.readUTF();
        long var23 = var17.readLong();
        long var24 = var17.readLong();
        long var25 = var17.readLong();
        boolean var26 = "\n".equals(var22);
        if (!var26) {
            boolean var27 = "\r\n".equals(var22);
            if (!var27) {
                var17.close();
                return null;
            } else {
                k$b var29 = new k$b(var19, var21, var22, var23, r9, var24, r11, var25, r13);
                var17.close();
                return var29;
                if (var17 != null) {
                    var17.close();
                }
                throw var28;
            }
        }
        if (var17 != null) {
            var17.close();
        }
        return var17;
    }

    public void v(Charset p0, String p1, long p2, long p3, g p4) {
        this.f = (this.f + this.f);
        f var1 = new f(this, (this.f + this.f), p0, p1, p2, r6, p3, r8, p4);
        k.g.execute(var1);
        return;
        throw var2;
    }
}
