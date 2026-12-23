// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.f0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.e7.e;
import ax.q7.c;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.k0;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
import com.jcraft.jsch.SocketFactory;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class f0 extends i {

    static SocketFactory A;
    private static final Logger y;
    static f0$j z;
    private final Object h;
    private boolean i;
    private Session j;
    private Session k;
    private AtomicInteger l;
    private AtomicInteger m;
    private f0$h n;
    private f0$h o;
    private String p;
    private String q;
    private String r;
    private String s;
    private int t;
    private String u;
    private String v;
    private Handler w;
    private Runnable x;

    static {
        Logger var1 = Logger.getLogger("FileManager.SftpFileHelper");
        f0.y = var1;
        f0$b var3 = new f0$b();
        f0.A = var3;
        return;
    }

    public f0() {
        super();
        Object var2 = new Object();
        this.h = var2;
        Looper var4 = Looper.getMainLooper();
        Handler var5 = new Handler(var4);
        this.w = var5;
        f0$a var7 = new f0$a(this);
        this.x = var7;
        f0.N0();
        return;
    }

    public static f0$f A0(String p0, String p1, int p2) {
        f0$f var1 = new f0$f(1, 1);
        JSch var2 = new JSch();
        Session var3 = var2.l(p0, p1, p2);
        var3.Y(var1);
        var3.q(15000);
        var3.r();
        return var1;
        HostKey var8 = f0$f.d(var1);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 8]
        }
        if (var3 == null || var3 == 0) {
            // jump to target [offset 68]
        }
        var3.r();
        StringBuilder var16 = new StringBuilder("sftp session error : ");
        String var17 = 15000.getMessage();
        StringBuilder var18 = var16.append(var17);
        String var19 = var16.toString();
        JSchException var20 = new JSchException(var19, 15000);
        throw var20;
        HostKey var22 = f0$f.d(var1);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        if (var3 == null || var3 == 0) {
            // jump to target [offset 34]
        }
        StringBuilder var29 = new StringBuilder(var17);
        String var30 = 15000.getMessage();
        StringBuilder var31 = var29.append(var30);
        String var32 = var29.toString();
        JSchException var33 = new JSchException(var32, 15000);
        throw var33;
        HostKey var35 = f0$f.d(var1);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 6]
        }
        if (var3 == null || var3 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        throw 15000;
        if (var3 == null || var3 == 0) {
            // jump to target [offset 5]
        }
        var3.r();
        throw 15000;
    }

    private j C0(String p0, SftpException p1) {
        if (p1.q != 3) {
            // jump to target [offset 8]
        }
        e var4 = new e(p0, p1);
        return var4;
        if (var4 != 2) {
            // jump to target [offset 8]
        }
        t var9 = new t(p1);
        return var9;
        j var11 = d.b(var9, p1);
        return var11;
    }

    private void D0() {
        if (this.j == null || this.j == 0) {
            // jump to target [offset 13]
        }
        boolean var4 = this.j.I();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 7]
        }
        this.j.r();
        if (this.k == null || this.k == 0) {
            // jump to target [offset 13]
        }
        boolean var12 = this.k.I();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 7]
        }
        this.k.r();
        return;
    }

    public static String E0(String p0) {
        StringReader var1 = new StringReader(p0);
        BufferedReader var2 = new BufferedReader(var1);
        String var3 = var2.readLine();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 32]
        }
        String var7 = var3.replaceAll("-", "");
        String var8 = var7.trim();
        boolean var9 = var8.startsWith("BEGIN");
        if (var9 == null || var9 == 0) {
            // jump to target [offset 11]
        }
        String var13 = var8.substring(5);
        String var14 = var13.trim();
        return var14;
        return "########";
    }

    private f0$e F0(boolean p0) {
        this.Y0(p0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        ChannelSftp var5 = this.o.f();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 35]
        }
        this.z0();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 16]
        }
        int var13 = this.l.incrementAndGet();
        f0$e var14 = new f0$e(this, this.o, var5, this.l);
        return var14;
        int var16 = this.m.incrementAndGet();
        f0$e var17 = new f0$e(this, this.o, var5, this.m);
        return var17;
        j var19 = new j("open channel returns null");
        throw var19;
        throw var19;
        j var22 = d.b("getChannelWrapper", var19);
        throw var22;
        j var24 = d.b("getChannelWrapper", var22);
        throw var24;
    }

    public static int G0() {
        return 22;
    }

    private static int H0(int p0) {
        if (p0 == 3) {
            // jump to target [offset 33]
        }
        if (p0 != 4) {
            // jump to target [offset 3]
        }
        if (p0 != 2) {
            // jump to target [offset 3]
        }
        return 2;
        if (p0 > 1) {
            // jump to target [offset 3]
        }
        return 0;
        StringBuilder var15 = new StringBuilder("invalid pref version:");
        StringBuilder var16 = var15.append(p0);
        String var17 = var15.toString();
        b.g(var17);
        return 0;
        return var15;
    }

    public static f0$j J0(Context p0) {
        if (f0.z != null && f0.z != 0) {
            // jump to target [offset 13]
        }
        Context var4 = p0.getApplicationContext();
        f0$j var5 = new f0$j(var4);
        f0.z = var5;
        return var5;
    }

    private f0$e K0() {
        f0$e var1 = this.F0(1);
        return var1;
    }

    private static Session L0(String p0, String p1, String p2, int p3, String p4, String p5, f0$f p6, e$a p7) {
        if (p4 == null || p4 == 0) {
            // jump to target [offset 4]
        }
        JSch var4 = new JSch();
        if (p5 == null || p5 == 0) {
            // jump to target [offset 10]
        }
        n1 var8 = new n1(p5);
        var4.o(var8);
        if (0 == null || 0 == 0) {
            // jump to target [offset 33]
        }
        boolean var13 = TextUtils.isEmpty(p1);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 7]
        }
        byte[] var17 = p1.getBytes("UTF-8");
        boolean var18 = TextUtils.isEmpty(p4);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 7]
        }
        byte[] var22 = p4.getBytes("UTF-8");
        var4.d("name", 0, 0, 0);
        Session var24 = var4.l(p0, p2, p3);
        if (0 != null && 0 != 0) {
            // jump to target [offset 13]
        }
        var24.b0(p1);
        f0$g var29 = new f0$g(p1, 0);
        var24.k0(var29);
        if (p6 == null || p6 == 0) {
            // jump to target [offset 5]
        }
        var24.Y(p6);
        if (p7 == null || p7 == 0) {
            // jump to target [offset 7]
        }
        w var38 = new w(var24, 5);
        e var39 = new e(p2, p7, 300000L, var18, var38);
        c var40 = new c(var39);
        var24.V(var40);
        var24.i0(f0.A);
        if (p7 != null && p7 != 0) {
            // jump to target [offset 5]
        }
        var24.q(0);
        boolean var47 = var39.g(1);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 6]
        }
        boolean var51 = var39.g(0);
        return var24;
        JSchException var53 = new JSchException("SSH browser authentication cancelled or timed out");
        throw var53;
        boolean var55 = var39.g(0);
        var24.r();
        throw 1;
        JSchException var58 = new JSchException("sftp session error", 1);
        throw var58;
        JSchException var60 = new JSchException("unsupported key", 1);
        throw var60;
        JSchException var62 = new JSchException("unsupported encoding", 1);
        throw var62;
    }

    private f0$e M0() {
        f0$e var1 = this.F0(0);
        return var1;
    }

    private static void N0() {
        JSch.n("PreferredAuthentications", "gssapi-with-mic,publickey,password,keyboard-interactive");
        JSch.n("MaxAuthTries", "3");
        AlgorithmParameters var3 = AlgorithmParameters.getInstance("EC");
        if (var3 == null || var3 == 0) {
            // jump to target [offset 5]
        }
        JSch.n("kex", "curve25519-sha256,curve25519-sha256@libssh.org,ecdh-sha2-nistp256,ecdh-sha2-nistp384,ecdh-sha2-nistp521,diffie-hellman-group-exchange-sha256,diffie-hellman-group16-sha512,diffie-he");
        JSch.n("cipher.s2c", "aes128-ctr,aes192-ctr,aes256-ctr,aes128-gcm@openssh.com,aes256-gcm@openssh.com,chacha20-poly1305@openssh.com");
        JSch.n("cipher.c2s", "aes128-ctr,aes192-ctr,aes256-ctr,aes128-gcm@openssh.com,aes256-gcm@openssh.com,chacha20-poly1305@openssh.com");
        if (1 == null || 1 == 0) {
            // jump to target [offset 16]
        }
        JSch.n("server_host_key", "ssh-ed25519,ecdsa-sha2-nistp256,ecdsa-sha2-nistp384,ecdsa-sha2-nistp521,rsa-sha2-512,rsa-sha2-256,ssh-rsa,ssh-dss");
        JSch.n("PubkeyAcceptedAlgorithms", "ssh-ed25519,ecdsa-sha2-nistp256,ecdsa-sha2-nistp384,ecdsa-sha2-nistp521,rsa-sha2-512,rsa-sha2-256,ssh-rsa,ssh-dss");
        JSch.n("PubkeyAcceptedAlgorithmsOldServer", "ssh-ed25519,ecdsa-sha2-nistp256,ecdsa-sha2-nistp384,ecdsa-sha2-nistp521,ssh-rsa,rsa-sha2-256,rsa-sha2-512,ssh-dss");
        JSch.n("server_host_key", "ssh-ed25519,rsa-sha2-512,rsa-sha2-256,ssh-rsa,ssh-dss");
        JSch.n("PubkeyAcceptedAlgorithms", "ssh-ed25519,rsa-sha2-512,rsa-sha2-256,ssh-rsa,ssh-dss");
        JSch.n("PubkeyAcceptedAlgorithmsOldServer", "ssh-ed25519,ssh-rsa,rsa-sha2-256,rsa-sha2-512,ssh-dss");
        return;
    }

    private boolean O0() {
        if (this.l == null || this.l == 0) {
            // jump to target [offset 11]
        }
        int var4 = this.l.get();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        if (this.m == null || this.m == 0) {
            // jump to target [offset 11]
        }
        int var11 = this.m.get();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 5]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static boolean P0(k p0, j p1) {
        long var1 = p1.i();
        if (r5 <= 0) {
            // jump to target [offset 3]
        }
        return 0;
        InputStream var6 = p0.H(p1, 0L, r1);
        long var7 = p1.i();
        byte[] var8 = j0.h(var6, p1);
        JSch var9 = new JSch();
        KeyPair var10 = KeyPair.u(var9, var8, 0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        j0.a(var6);
        return 1;
        b var19 = c.h();
        b var20 = var19.f();
        b var21 = var20.b("SSH KEY RUNTIME");
        b var22 = var21.l(var10);
        var22.h();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        j0.a(var6);
        return 1;
        b var29 = c.h();
        b var30 = var29.f();
        b var31 = var30.b("SSH KEY OOM");
        b var32 = var31.l(var10);
        var32.h();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        j0.a(var6);
        return 1;
        var10.printStackTrace();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        j0.a(var6);
        return 1;
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        j0.a(var6);
        throw var10;
    }

    private static void Q0(Session p0) {
        Executor var1 = t.f(o$e.n0);
        Object var2 = Objects.requireNonNull(p0);
        h var3 = new h(p0, 2);
        var1.execute(var3);
        return;
    }

    private static void R0(e p0, String p1) {
        boolean var1 = p0.s(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 21]
        }
        StringBuilder var5 = new StringBuilder("sftp banner : ");
        StringBuilder var6 = var5.append(p1);
        String var7 = var5.toString();
        f0.y.fine(var7);
        return;
    }

    private void S0(boolean p0) {
        this.i = p0;
        return;
    }

    private void V0(Session p0) {
        this.j = p0;
        AtomicInteger var2 = new AtomicInteger(0);
        this.l = var2;
        this.j.h0(15000);
        f0$h var5 = new f0$h(this.j);
        this.n = var5;
        this.X0();
        return;
        throw var5;
    }

    private void W0(Session p0) {
        this.k = p0;
        AtomicInteger var2 = new AtomicInteger(0);
        this.m = var2;
        this.k.h0(15000);
        f0$h var5 = new f0$h(this.k);
        this.o = var5;
        this.X0();
        return;
        throw var5;
    }

    private void X0() {
        this.w.removeCallbacks(this.x);
        boolean var2 = this.O0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 12]
        }
        boolean var6 = this.w.postDelayed(this.x, 180000L, r3);
        return;
    }

    private void Y0(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 10]
        }
        boolean var7 = this.k.I();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        return;
        f0.y.fine("SFTP session created");
        if (this.v == null || this.v == 0) {
            // jump to target [offset 4]
        }
        f0$f var16 = new f0$f(0, 0);
        Session var17 = f0.L0(this.q, this.r, this.s, this.t, this.u, this.v, var16, 0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 6]
        }
        this.V0(var17);
        return;
        this.W0(var17);
        return;
    }

    private void Z0(j p0, k0 p1, long p2, Long p3, boolean p4, c p5, i p6) {
        f0$e var1 = this.M0();
        InputStream var2 = p1.b();
        f0$c var3 = new f0$c(this, p6, p2, r7, p5);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 16]
        }
        String var7 = p0.v();
        var1.g(var2, var7, var3);
        String var9 = r0.v();
        var1.h(var2, var9, var3);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 15]
        }
        boolean var14 = p5.isCancelled();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 3]
        }
        a var18 = new a();
        throw var18;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 29]
        }
        long var23 = p3.longValue();
        if (r13 <= 0) {
            // jump to target [offset 19]
        }
        String var27 = var18.v();
        long var28 = p3.longValue();
        var1.n(var27, p2);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        var2.close();
        r0.printStackTrace();
        var1.j();
        return;
        j var37 = this.C0("sftp writeFile", r0);
        throw var37;
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        var2.close();
        r0.printStackTrace();
        var1.j();
        throw var37;
    }

    public static void n0(Session p0) {
        f0.Q0(p0);
        return;
    }

    public static void o0(e p0, String p1) {
        f0.R0(p0, p1);
        return;
    }

    public static Object p0(f0 p0) {
        return p0.h;
    }

    public static boolean q0(f0 p0) {
        boolean var1 = p0.O0();
        return var1;
    }

    public static void r0(f0 p0) {
        p0.X0();
        return;
    }

    public static Logger s0() {
        return f0.y;
    }

    public static void t0(f0 p0) {
        p0.D0();
        return;
    }

    public static int u0(int p0) {
        int var1 = f0.H0(p0);
        return var1;
    }

    public static void v0() {
        f0.N0();
        return;
    }

    public static Session w0(String p0, String p1, String p2, int p3, String p4, String p5, f0$f p6, e$a p7) {
        Session var1 = f0.L0(p0, p1, p2, p3, p4, p5, p6, p7);
        return var1;
    }

    public static void x0(f0 p0, Session p1) {
        p0.V0(p1);
        return;
    }

    public static void y0(f0 p0, boolean p1) {
        p0.S0(p1);
        return;
    }

    private void z0() {
        this.w.removeCallbacks(this.x);
        return;
    }

    public j A(String p0) {
        f0$e var1 = this.K0();
        SftpATTRS var2 = var1.e(p0);
        g0 var3 = new g0(this, var1, var2, p0);
        var1.j();
        return var3;
        var2.printStackTrace();
        if (var2.q != 2) {
            // jump to target [offset 11]
        }
        g0 var10 = new g0(this, p0);
        var1.j();
        return var10;
        if (var2.q != 4) {
            // jump to target [offset 11]
        }
        var1.a();
        j var17 = new j(var10);
        throw var17;
        j var19 = this.C0("getFileInfo", var10);
        throw var19;
        var1.j();
        throw var19;
    }

    public InputStream B(String p0, String p1, String p2) {
        InputStream var1 = this.x(p0, p1);
        return var1;
    }

    public void B0(c$a p0, e$a p1) {
        Context var1 = this.p();
        int var2 = this.t();
        f0$d var3 = new f0$d(var1, this, p0, var2, p1);
        o var4 = var3.i(new Object[0]);
        return;
        r0.printStackTrace();
        if (r0 == null || r0 == 0) {
            // jump to target [offset 12]
        }
        r0.H();
        String var11 = r0.getMessage();
        r0.W(0, var11);
        return;
    }

    public boolean C(j p0) {
        return 1;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 179]
        }
        boolean var5 = p0.isDirectory();
        b.c(var5);
        String var7 = p0.v();
        f0$e var8 = this.K0();
        ArrayList var9 = new ArrayList();
        Vector var10 = var8.d(var7);
        Iterator var11 = var10.iterator();
        boolean var12 = var11.hasNext();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 104]
        }
        Object var16 = var11.next();
        if ((var16 instanceof ChannelSftp$LsEntry) == null || (var16 instanceof ChannelSftp$LsEntry) == 0) {
            // jump to target [offset -12]
        }
        String var20 = var16.g();
        boolean var21 = h1.D(var20);
        if (var21 != null && var21 != 0) {
            // jump to target [offset -24]
        }
        boolean var25 = TextUtils.isEmpty(var20);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 36]
        }
        boolean var29 = var20.startsWith("/");
        if (var29 != null && var29 != 0) {
            // jump to target [offset 30]
        }
        boolean var33 = var20.endsWith("/");
        if (var33 == null || var33 == 0) {
            // jump to target [offset 3]
        }
        String var37 = h1.R(var7, var20);
        SftpATTRS var38 = var16.f();
        g0 var39 = new g0(this, var8, var38, var37);
        boolean var40 = var9.add(var39);
        b var41 = c.h();
        b var42 = var41.d("SFTP CHILD NAME:");
        b var43 = var42.j();
        StringBuilder var44 = new StringBuilder();
        StringBuilder var45 = var44.append(var7);
        StringBuilder var46 = var44.append(":");
        StringBuilder var47 = var44.append(var37);
        String var48 = var44.toString();
        b var49 = var43.g(var48);
        var49.h();
        var8.j();
        return var9;
        if (var7.q == 3) {
            // jump to target [offset 24]
        }
        if (var7.q != 4) {
            // jump to target [offset 11]
        }
        var8.a();
        e0 var60 = new e0(var7);
        throw var60;
        var8.a();
        j var63 = this.C0("listChildren", var7);
        throw var63;
        e var65 = new e(var63);
        throw var65;
        var8.j();
        throw var63;
        e.n();
        return 0;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        boolean var1 = this.c0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var6 = i.T(0);
        return var6;
    }

    public void G(j p0) {
        b.g("not support delete file recursively");
        return;
    }

    public InputStream H(j p0, long p1) {
        f0$e var1 = this.K0();
        String var2 = p0.v();
        InputStream var3 = var1.b(var2, p1, r5);
        f0$i var4 = new f0$i(this, var1, var3);
        return var4;
        j var6 = this.C0("sftp getInputStream", var3);
        throw var6;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if ((p1 instanceof e$a) == null || (p1 instanceof e$a) == 0) {
            // jump to target [offset 5]
        }
        this.B0(p2, 0);
        return;
    }

    public String I0() {
        f0$e var1 = this.K0();
        String var2 = var1.c();
        var1.j();
        return var2;
        j var5 = this.C0("getHomePath", var2);
        throw var5;
        var1.j();
        throw var5;
    }

    public boolean J() {
        return 1;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        this.Z0(p0, p1, p3, r4, p4, 0, p7, p8);
        return;
    }

    public void L(j p0, j p1, c p2, i p3) {
        k0 var1 = this.s(p0);
        String var2 = p0.m();
        long var3 = p0.i();
        long var4 = p0.j();
        Long var5 = Long.valueOf(var4, r1);
        a0 var6 = p0.u();
        this.K(p1, var1, var2, var3, r5, var5, var6, 0, p2, p3);
        return;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        f0$e var3 = this.K0();
        long var4 = p0.i();
        String var5 = p0.v();
        String var6 = p1.v();
        var3.k(var5, var6);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 10]
        }
        p3.a(var4, r2, var4, r2);
        var3.j();
        return;
        var5.printStackTrace();
        StringBuilder var15 = new StringBuilder("moveFile 2:");
        StringBuilder var16 = var15.append(var5.q);
        String var17 = var15.toString();
        j var18 = this.C0(var17, var5);
        throw var18;
        var3.j();
        throw var18;
    }

    public boolean N(j p0) {
        f0$e var1 = this.K0();
        String var2 = p0.v();
        var1.f(var2);
        var1.j();
        return 1;
        1.printStackTrace();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        var1.j();
        return 0;
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        var1.j();
        throw 0;
    }

    public boolean O(j p0) {
        boolean var1 = this.l(p0);
        return var1;
    }

    public boolean P() {
        return 0;
    }

    public void Q(j p0) {
        f0$e var1 = this.K0();
        String var2 = p0.v();
        SftpATTRS var3 = var1.o(var2);
        boolean var4 = var3.k();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 14]
        }
        String var8 = p0.v();
        var1.m(var8);
        String var10 = var8.v();
        var1.l(var10);
        var1.j();
        return;
        var10.printStackTrace();
        j var15 = this.C0("delete", var10);
        throw var15;
        var1.j();
        throw var15;
    }

    public boolean R(j p0, j p1) {
        return 1;
    }

    public void T0(String p0, String p1, String p2, int p3, String p4, String p5) {
        this.q = p0;
        this.r = p1;
        this.s = p2;
        this.t = p3;
        this.u = p4;
        this.v = p5;
        return;
    }

    public void U0(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        String var5 = this.y();
        this.p = var5;
        return;
        this.p = var5;
        return;
    }

    public boolean a() {
        return this.i;
    }

    public void b() {
        this.z0();
        this.S0(0);
        this.D0();
        return;
    }

    public boolean f0() {
        return 0;
    }

    public boolean j0() {
        return 0;
    }

    public boolean k0() {
        return 1;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
        throw r0;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.Z0(p0, p1, p3, r5, p4, 1, p7, p8);
        return;
    }

    public String r() {
        return this.p;
    }
}
