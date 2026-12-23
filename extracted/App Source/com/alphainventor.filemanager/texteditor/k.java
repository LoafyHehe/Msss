// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        Object var2 = new Object();
        this.e = var2;
        File var4 = p0.getNoBackupFilesDir();
        File var5 = new File(var4, "text-editor-autosave");
        this.a = var5;
        this.d = p1;
        File var8 = k.i(var5, p1);
        String var9 = l.l(p2, ".autosave");
        File var10 = new File(var8, var9);
        this.b = var10;
        String var12 = l.l(p2, ".meta");
        File var13 = new File(var8, var12);
        this.c = var13;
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        long var5 = System.currentTimeMillis();
        if (0 >= 604800000L) {
            // jump to target [offset 46]
        }
        File[] var9 = var1[0].listFiles();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        if (0 >= r7) {
            // jump to target [offset 24]
        }
        long var16 = var9[0].lastModified();
        if (r13 < 0) {
            // jump to target [offset 4]
        }
        boolean var20 = var9[0].delete();
        if (var20 != null && var20 != 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        boolean var27 = var1[0].delete();
        return;
    }

    private static File i(File p0, String p1) {
        MessageDigest var1 = MessageDigest.getInstance("SHA-256");
        byte[] var2 = p1.getBytes(StandardCharsets.UTF_8);
        byte[] var3 = var1.digest(var2);
        if (0 >= r3) {
            // jump to target [offset 25]
        }
        new char[var1][r5] = new char[16][r4];
        new char[var1][r5] = new char[16][var3[0]];
        String var9 = new String(new char[var1]);
        File var10 = new File(p0, var9);
        return var10;
        d.o("SHA-256 is not supported", p0);
        return 0;
    }

    private void k() {
        StringBuilder var1 = new StringBuilder();
        String var2 = this.b.getPath();
        StringBuilder var3 = var1.append(var2);
        StringBuilder var4 = var1.append(".new");
        String var5 = var1.toString();
        File var6 = new File(var5);
        StringBuilder var7 = new StringBuilder();
        String var8 = this.b.getPath();
        StringBuilder var9 = var7.append(var8);
        StringBuilder var10 = var7.append(".bak");
        String var11 = var7.toString();
        File var12 = new File(var11);
        boolean var13 = this.b.delete();
        boolean var14 = var6.delete();
        boolean var15 = var12.delete();
        StringBuilder var16 = new StringBuilder();
        String var17 = this.c.getPath();
        StringBuilder var18 = var16.append(var17);
        StringBuilder var19 = var16.append(".new");
        String var20 = var16.toString();
        File var21 = new File(var20);
        StringBuilder var22 = new StringBuilder();
        String var23 = this.c.getPath();
        StringBuilder var24 = var22.append(var23);
        StringBuilder var25 = var22.append(".bak");
        String var26 = var22.toString();
        File var27 = new File(var26);
        boolean var28 = this.c.delete();
        boolean var29 = var21.delete();
        boolean var30 = var27.delete();
        File var31 = this.b.getParentFile();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 5]
        }
        boolean var35 = var31.delete();
        return;
    }

    private boolean n(int p0) {
        if (p0 != this.f) {
            // jump to target [offset 4]
        }
        return 0;
        throw 0;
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        p5.R();
        return;
        this.u(p1, p2, p3, r5, p4, r7, p5);
        boolean var8 = this.n(p0);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 9]
        }
        this.k();
        p5.R();
        return;
        p5.R();
        throw var1;
    }

    private void u(Charset p0, String p1, long p2, long p3, g p4) {
        File var1 = this.b.getParentFile();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 83]
        }
        boolean var5 = var1.exists();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 9]
        }
        boolean var9 = var1.mkdirs();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        a var13 = new a(this.b);
        FileOutputStream var14 = var13.d();
        k$a var15 = new k$a(this, var14);
        TextEditorActivity.Q0(var15, p0, p1, p4);
        var13.b(var14);
        this.w(p0, p1, p2, r8, p3, r10);
        return;
        if (var14 == null || var14 == 0) {
            // jump to target [offset 6]
        }
        var13.a(var14);
        this.k();
        b var25 = c.q("TextEditor autosave failed");
        String var26 = var15.getMessage();
        String var27 = String.valueOf(var26);
        b var28 = var25.g(var27);
        var28.h();
        return;
    }

    private void w(Charset p0, String p1, long p2, long p3) {
        a var1 = new a(this.c);
        FileOutputStream var2 = var1.d();
        DataOutputStream var3 = new DataOutputStream(var2);
        var3.writeInt(1);
        var3.writeUTF(this.d);
        String var6 = p0.name();
        var3.writeUTF(var6);
        var3.writeUTF(p1);
        var3.writeLong(p2, r8);
        var3.writeLong(p3, r10);
        long var11 = System.currentTimeMillis();
        var3.writeLong(var11, p1);
        var3.flush();
        var1.b(var2);
        return;
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var1.a(var2);
        throw var11;
    }

    public void f() {
        Object var1 = new Object();
        Future var2 = k.g.submit(var1);
        Object var3 = var2.get();
        return;
        b var5 = c.q("TextEditor autosave wait failed");
        String var6 = var2.getMessage();
        String var7 = String.valueOf(var6);
        b var8 = var5.g(var7);
        var8.h();
        Thread var10 = Thread.currentThread();
        var10.interrupt();
        return;
    }

    public void g() {
        k.h(this.a);
        return;
    }

    public void j() {
        this.f = this.f;
        this.k();
        i var3 = new i(this);
        k.g.execute(var3);
        return;
        throw var3;
    }

    public boolean l() {
        boolean var1 = this.b.isFile();
        return var1;
    }

    public File m() {
        return this.b;
    }

    public boolean o(k$b p0, long p1, long p2) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 50]
        }
        if (r2 < 0) {
            // jump to target [offset 44]
        }
        if (r2 < 0) {
            // jump to target [offset 40]
        }
        boolean var10 = this.d.equals(p0.a);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 30]
        }
        if (r2 != null && r2 != 0) {
            // jump to target [offset 24]
        }
        if (p0.d != null && p0.d != 0) {
            // jump to target [offset 18]
        }
        long var20 = System.currentTimeMillis();
        if (r8 < 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public k$b t() {
        StringBuilder var1 = new StringBuilder();
        String var2 = this.c.getPath();
        StringBuilder var3 = var1.append(var2);
        StringBuilder var4 = var1.append(".new");
        String var5 = var1.toString();
        File var6 = new File(var5);
        StringBuilder var7 = new StringBuilder();
        String var8 = this.c.getPath();
        StringBuilder var9 = var7.append(var8);
        StringBuilder var10 = var7.append(".bak");
        String var11 = var7.toString();
        File var12 = new File(var11);
        boolean var13 = var12.exists();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 5]
        }
        a.c(var12, this.c);
        boolean var18 = var6.exists();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 33]
        }
        boolean var22 = this.c.exists();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 27]
        }
        boolean var26 = var6.delete();
        if (var26 != null && var26 != 0) {
            // jump to target [offset 21]
        }
        StringBuilder var30 = new StringBuilder("Failed to delete outdated new file ");
        StringBuilder var31 = var30.append(var6);
        String var32 = var30.toString();
        int var33 = Log.e("AtomicFile", var32);
        FileInputStream var34 = new FileInputStream(this.c);
        DataInputStream var35 = new DataInputStream(var34);
        int var36 = var35.readInt();
        if (var36 == 1) {
            // jump to target [offset 6]
        }
        var35.close();
        return 0;
        String var42 = var35.readUTF();
        String var43 = var35.readUTF();
        Charset var44 = Charset.forName(var43);
        String var45 = var35.readUTF();
        long var46 = var35.readLong();
        long var47 = var35.readLong();
        long var48 = var35.readLong();
        boolean var49 = "\n".equals(var45);
        if (var49 != null && var49 != 0) {
            // jump to target [offset 19]
        }
        boolean var53 = "\r\n".equals(var45);
        if (var53 != null && var53 != 0) {
            // jump to target [offset 11]
        }
        var35.close();
        return 0;
        k$b var59 = new k$b(var42, var44, var45, var46, r9, var47, r11, var48, r13);
        var35.close();
        return var59;
        if (var35 == null || var35 == 0) {
            // jump to target [offset 5]
        }
        var35.close();
        throw var53;
        if (var35 == null || var35 == 0) {
            // jump to target [offset 5]
        }
        var35.close();
        return var35;
    }

    public void v(Charset p0, String p1, long p2, long p3, g p4) {
        this.f = this.f;
        f var2 = new f(this, this.f, p0, p1, p2, r6, p3, r8, p4);
        k.g.execute(var2);
        return;
        throw var2;
    }
}
