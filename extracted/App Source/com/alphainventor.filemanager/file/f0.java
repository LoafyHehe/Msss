// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        f0$b var2 = new f0$b();
        f0.A = var2;
        return;
    }

    public f0() {
        super();
        Object var1 = new Object();
        this.h = var1;
        Looper var2 = Looper.getMainLooper();
        Handler var3 = new Handler(var2);
        this.w = var3;
        f0$a var4 = new f0$a(this);
        this.x = var4;
        f0.N0();
        return;
    }

    public static f0$f A0(String p0, String p1, int p2) {
        f0$f var1 = new f0$f(true, true);
        JSch var2 = new JSch();
        Session var3 = var2.l(p0, p1, p2);
        var3.Y(var1);
        var3.q(15000);
        var3.r();
        return var1;
        HostKey var8 = f0$f.d(var1);
        if (var8 != null) {
            if (var3 == null) { break; }
            var3.r();
        } else {
            StringBuilder var9 = new StringBuilder("sftp session error : ");
            String var10 = var5.getMessage();
            var9.append(var10);
            String var11 = var9.toString();
            JSchException var12 = new JSchException(var11, var5);
            throw var12;
            HostKey var13 = f0$f.d(var1);
            if (var13 != null) {
                if (var3 == null) { break; }
                continue;
            }
            StringBuilder var14 = new StringBuilder("unsupported key : ");
            String var15 = var6.getMessage();
            var14.append(var15);
            String var16 = var14.toString();
            JSchException var17 = new JSchException(var16, var6);
            throw var17;
            HostKey var18 = f0$f.d(var1);
            if (var18 == null) { break; }
            if (var3 != null) {
                continue;
            }
        }
        return var1;
        throw var7;
        if (var3 != null) {
            var3.r();
        }
        throw var4;
    }

    private j C0(String p0, SftpException p1) {
        if (p1.q == 3) {
            e var1 = new e(p0, p1);
            return var1;
        }
        if (p1.q == 2) {
            t var2 = new t(p1);
            return var2;
        }
        j var3 = d.b(p0, p1);
        return var3;
    }

    private void D0() {
        if (this.j != null) {
            boolean var1 = this.j.I();
            if (var1) {
                this.j.r();
            }
        }
        if (this.k != null) {
            boolean var2 = this.k.I();
            if (var2) {
                this.k.r();
            }
        }
        return;
    }

    public static String E0(String p0) {
        StringReader var1 = new StringReader(p0);
        BufferedReader var2 = new BufferedReader(var1);
        String var3 = var2.readLine();
        if (var3 != null) {
            String var4 = var3.replaceAll("-", "");
            String var5 = var4.trim();
            boolean var6 = var5.startsWith("BEGIN");
            if (var6) {
                String var7 = var5.substring(5);
                String var8 = var7.trim();
            }
            return var8;
        }
        return "########";
    }

    private f0$e F0(boolean p0) {
        this.Y0(p0);
        if (p0) {
        } else {
            ChannelSftp var2 = this.o.f();
            if (var2 != null) {
                this.z0();
                if (p0) {
                    int var3 = this.l.incrementAndGet();
                    f0$e var4 = new f0$e(this, this.o, var2, this.l);
                    return var4;
                }
                int var5 = this.m.incrementAndGet();
                f0$e var6 = new f0$e(this, this.o, var2, this.m);
                return var6;
            }
            j var7 = new j("open channel returns null");
            throw var7;
        }
        throw var1;
        j var10 = d.b("getChannelWrapper", var8);
        throw var10;
        j var11 = d.b("getChannelWrapper", var9);
        throw var11;
    }

    public static int G0() {
        return 22;
    }

    private static int H0(int p0) {
        if (p0 != 3) {
            if (p0 == 4) {
            } else {
                if (p0 == 2) {
                    return 2;
                }
                if (p0 <= 1) {
                    return 0;
                }
                StringBuilder var1 = new StringBuilder("invalid pref version:");
                var1.append(p0);
                String var2 = var1.toString();
                b.g(var2);
                return 0;
            }
        }
        return 3;
    }

    public static f0$j J0(Context p0) {
        if (f0.z == null) {
            Context var1 = p0.getApplicationContext();
            f0$j var2 = new f0$j(var1);
            f0.z = var2;
        }
        return var2;
    }

    private f0$e K0() {
        f0$e var1 = this.F0(true);
        return var1;
    }

    private static Session L0(String p0, String p1, String p2, int p3, String p4, String p5, f0$f p6, e$a p7) {
        if (p4 != null) {
        } else {
        }
        JSch var1 = new JSch();
        if (p5 != null) {
            n1 var2 = new n1(p5);
            var1.o(var2);
        }
        if (0 != 0) {
            boolean var3 = TextUtils.isEmpty(p1);
            if (!var3) {
                byte[] var4 = p1.getBytes("UTF-8");
            } else {
            }
            boolean var5 = TextUtils.isEmpty(p4);
            if (!var5) {
                byte[] var6 = p4.getBytes("UTF-8");
            } else {
            }
            var1.d("name", null, null, null);
        }
        Session var7 = var1.l(p0, p2, p3);
        if (0 == 0) {
            var7.b0(p1);
            f0$g var8 = new f0$g(p1, null);
            var7.k0(var8);
        }
        if (p6 != null) {
            var7.Y(p6);
        }
        if (p7 != null) {
        } else {
            continue;
        }
        w var9 = new w(var7, 5);
        e var10 = new e(p2, p7, 300000L, var5, var9);
        c var11 = new c(var10);
        var7.V(var11);
        var7.i0(f0.A);
        if (p7 == null) {
        } else {
        }
        var7.q(0);
        boolean var12 = var10.g(true);
        if (var12) {
            boolean var13 = var10.g(false);
            return var7;
        }
        JSchException var14 = new JSchException("SSH browser authentication cancelled or timed out");
        throw var14;
        boolean var16 = var10.g(false);
        var7.r();
        throw var15;
        JSchException var18 = new JSchException("sftp session error", var17);
        throw var18;
        JSchException var20 = new JSchException("unsupported key", var19);
        throw var20;
        JSchException var22 = new JSchException("unsupported encoding", var21);
        throw var22;
    }

    private f0$e M0() {
        f0$e var1 = this.F0(false);
        return var1;
    }

    private static void N0() {
        JSch.n("PreferredAuthentications", "gssapi-with-mic,publickey,password,keyboard-interactive");
        JSch.n("MaxAuthTries", "3");
        AlgorithmParameters var1 = AlgorithmParameters.getInstance("EC");
        if (var1 != null) {
        }
        JSch.n("kex", "curve25519-sha256,curve25519-sha256@libssh.org,ecdh-sha2-nistp256,ecdh-sha2-nistp384,ecdh-sha2-nistp521,diffie-hellman-group-exchange-sha256,diffie-hellman-group16-sha512,diffie-he");
        JSch.n("cipher.s2c", "aes128-ctr,aes192-ctr,aes256-ctr,aes128-gcm@openssh.com,aes256-gcm@openssh.com,chacha20-poly1305@openssh.com");
        JSch.n("cipher.c2s", "aes128-ctr,aes192-ctr,aes256-ctr,aes128-gcm@openssh.com,aes256-gcm@openssh.com,chacha20-poly1305@openssh.com");
        if (0 != 0) {
            JSch.n("server_host_key", "ssh-ed25519,ecdsa-sha2-nistp256,ecdsa-sha2-nistp384,ecdsa-sha2-nistp521,rsa-sha2-512,rsa-sha2-256,ssh-rsa,ssh-dss");
            JSch.n("PubkeyAcceptedAlgorithms", "ssh-ed25519,ecdsa-sha2-nistp256,ecdsa-sha2-nistp384,ecdsa-sha2-nistp521,rsa-sha2-512,rsa-sha2-256,ssh-rsa,ssh-dss");
            JSch.n("PubkeyAcceptedAlgorithmsOldServer", "ssh-ed25519,ecdsa-sha2-nistp256,ecdsa-sha2-nistp384,ecdsa-sha2-nistp521,ssh-rsa,rsa-sha2-256,rsa-sha2-512,ssh-dss");
        } else {
            JSch.n("server_host_key", "ssh-ed25519,rsa-sha2-512,rsa-sha2-256,ssh-rsa,ssh-dss");
            JSch.n("PubkeyAcceptedAlgorithms", "ssh-ed25519,rsa-sha2-512,rsa-sha2-256,ssh-rsa,ssh-dss");
            JSch.n("PubkeyAcceptedAlgorithmsOldServer", "ssh-ed25519,ssh-rsa,rsa-sha2-256,rsa-sha2-512,ssh-dss");
        }
        return;
    }

    private boolean O0() {
        if (this.l != null) {
            int var1 = this.l.get();
            if (var1 == 0) {
            } else {
            }
        }
        if (this.m != null) {
            int var2 = this.m.get();
            if (var2 == 0) {
            } else {
            }
        }
        if (1 != 0) {
            if (1 != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean P0(k p0, j p1) {
        long var1 = p1.i();
        if (r5 > 0) {
            return false;
        }
        InputStream var2 = p0.H(p1, 0L, r1);
        long var3 = p1.i();
        byte[] var4 = j0.h(var2, p1);
        JSch var5 = new JSch();
        KeyPair var6 = KeyPair.u(var5, var4, null);
        if (var6 != null) {
        }
        if (var2 != null) {
            j0.a(var2);
        }
        return true;
        continue;
        continue;
        b var15 = c.h();
        b var16 = var15.f();
        b var17 = var16.b("SSH KEY RUNTIME");
        b var18 = var17.l(var8);
        var18.h();
        if (var2 != null) {
            j0.a(var2);
        }
        return true;
        b var20 = c.h();
        b var21 = var20.f();
        b var22 = var21.b("SSH KEY OOM");
        b var23 = var22.l(var9);
        var23.h();
        if (var2 != null) {
            j0.a(var2);
        }
        return true;
        var10.printStackTrace();
        if (var2 != null) {
            j0.a(var2);
        }
        return true;
        if (var2 != null) {
            j0.a(var2);
        }
        throw var7;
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
        if (var1) {
            StringBuilder var2 = new StringBuilder("sftp banner : ");
            var2.append(p1);
            String var3 = var2.toString();
            f0.y.fine(var3);
        }
        return;
    }

    private void S0(boolean p0) {
        this.i = p0;
        return;
    }

    private void V0(Session p0) {
        this.j = p0;
        AtomicInteger var1 = new AtomicInteger(0);
        this.l = var1;
        this.j.h0(15000);
        f0$h var3 = new f0$h(this.j);
        this.n = var3;
        this.X0();
        return;
        throw var2;
    }

    private void W0(Session p0) {
        this.k = p0;
        AtomicInteger var1 = new AtomicInteger(0);
        this.m = var1;
        this.k.h0(15000);
        f0$h var3 = new f0$h(this.k);
        this.o = var3;
        this.X0();
        return;
        throw var2;
    }

    private void X0() {
        this.w.removeCallbacks(this.x);
        boolean var1 = this.O0();
        if (var1) {
            boolean var2 = this.w.postDelayed(this.x, 180000L, r3);
        }
        return;
    }

    private void Y0(boolean p0) {
        if (p0) {
        } else {
        }
        if (this.k != null) {
            boolean var1 = this.k.I();
            if (!var1) {
            } else {
                return;
            }
        }
        f0.y.fine("SFTP session created");
        if (this.v != null) {
        } else {
        }
        f0$f var2 = new f0$f(false, false);
        Session var3 = f0.L0(this.q, this.r, this.s, this.t, this.u, this.v, var2, null);
        if (p0) {
            this.V0(var3);
            return;
        }
        this.W0(var3);
        return;
    }

    private void Z0(j p0, k0 p1, long p2, Long p3, boolean p4, c p5, i p6) {
        f0$e var1 = this.M0();
        InputStream var2 = p1.b();
        f0$c var3 = new f0$c(this, p6, p2, r7, p5);
        if (p4) {
            String var4 = p0.v();
            var1.g(var2, var4, var3);
        } else {
            String var7 = p0.v();
            var1.h(var2, var7, var3);
            if (p5 != null) {
                boolean var8 = p5.isCancelled();
                if (!var8) {
                } else {
                    a var9 = new a();
                    throw var9;
                }
            }
            if (p3 != null) {
                long var10 = p3.longValue();
                if (r13 > 0) {
                    String var11 = p0.v();
                    long var12 = p3.longValue();
                    var1.n(var11, p2);
                }
            }
            if (var2 != null) {
                var2.close();
                var13.printStackTrace();
            }
            var1.j();
            return;
        }
        j var14 = this.C0("sftp writeFile", var6);
        throw var14;
        if (var2 != null) {
            var2.close();
            var15.printStackTrace();
        }
        var1.j();
        throw var5;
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
        var5.printStackTrace();
        if (var5.q == 2) {
            g0 var6 = new g0(this, var4);
            var1.j();
            return var6;
        }
        if (var5.q == 4) {
            var1.a();
            j var7 = new j(var5);
            throw var7;
        }
        j var8 = this.C0("getFileInfo", var5);
        throw var8;
        var1.j();
        throw var4;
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
        continue;
        var5.printStackTrace();
        if (p0 != null) {
            p0.H();
            String var7 = var5.getMessage();
            p0.W(false, var7);
        }
        return;
    }

    public boolean C(j p0) {
        return true;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1) {
            boolean var2 = p0.isDirectory();
            b.c(var2);
            String var3 = p0.v();
            f0$e var4 = this.K0();
            ArrayList var5 = new ArrayList();
            Vector var6 = var4.d(var3);
            Iterator var7 = var6.iterator();
            boolean var8 = var7.hasNext();
            if (var8) {
                Object var9 = var7.next();
                if (!(var9 instanceof ChannelSftp$LsEntry)) { continue; }
                String var10 = var9.g();
                boolean var11 = h1.D(var10);
                if (var11) { continue; }
                boolean var12 = TextUtils.isEmpty(var10);
                if (!var12) {
                    boolean var13 = var10.startsWith("/");
                    if (!var13) {
                        boolean var14 = var10.endsWith("/");
                        if (var14) {
                        } else {
                            String var15 = h1.R(var3, var10);
                            SftpATTRS var16 = var9.f();
                            g0 var17 = new g0(this, var4, var16, var15);
                            boolean var18 = var5.add(var17);
                            continue;
                        }
                    }
                }
                b var21 = c.h();
                b var22 = var21.d("SFTP CHILD NAME:");
                b var23 = var22.j();
                StringBuilder var24 = new StringBuilder();
                var24.append(var3);
                var24.append(":");
                var24.append(var10);
                String var25 = var24.toString();
                b var26 = var23.g(var25);
                var26.h();
                continue;
            }
            var4.j();
            return var5;
            if (var20.q != 3) {
                if (var20.q == 4) {
                    var4.a();
                    e0 var27 = new e0(var20);
                    throw var27;
                }
                var4.a();
                j var28 = this.C0("listChildren", var20);
                throw var28;
            }
            e var29 = new e(var20);
            throw var29;
            var4.j();
            throw var19;
        }
        e.n();
        return null;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        boolean var1 = this.c0(p0);
        if (!var1) {
            return null;
        }
        String var2 = i.T(p0);
        return var2;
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
        j var6 = this.C0("sftp getInputStream", var5);
        throw var6;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if ((p1 instanceof e$a)) {
        } else {
        }
        this.B0(p2, null);
        return;
    }

    public String I0() {
        f0$e var1 = this.K0();
        String var2 = var1.c();
        var1.j();
        return var2;
        j var5 = this.C0("getHomePath", var4);
        throw var5;
        var1.j();
        throw var3;
    }

    public boolean J() {
        return true;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        this.Z0(p0, p1, p3, r4, p4, null, p7, p8);
        return;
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
        f0$e var2 = this.K0();
        long var3 = p0.i();
        String var4 = p0.v();
        String var5 = p1.v();
        var2.k(var4, var5);
        if (p3 != null) {
            p3.a(var3, r2, var3, r2);
        } else {
            var2.j();
            return;
        }
        var7.printStackTrace();
        StringBuilder var8 = new StringBuilder("moveFile 2:");
        var8.append(var7.q);
        String var9 = var8.toString();
        j var10 = this.C0(var9, var7);
        throw var10;
        var2.j();
        throw var6;
    }

    public boolean N(j p0) {
        f0$e var1 = this.K0();
        String var2 = p0.v();
        var1.f(var2);
        var1.j();
        return true;
        var4.printStackTrace();
        if (var1 != null) {
            var1.j();
        }
        return false;
        if (var1 != null) {
            var1.j();
        }
        throw var3;
    }

    public boolean O(j p0) {
        boolean var1 = this.l(p0);
        return var1;
    }

    public boolean P() {
        return false;
    }

    public void Q(j p0) {
        f0$e var1 = this.K0();
        String var2 = p0.v();
        SftpATTRS var3 = var1.o(var2);
        boolean var4 = var3.k();
        if (var4) {
            String var5 = p0.v();
            var1.m(var5);
        } else {
            String var8 = p0.v();
            var1.l(var8);
            var1.j();
            return;
        }
        var7.printStackTrace();
        j var9 = this.C0("delete", var7);
        throw var9;
        var1.j();
        throw var6;
    }

    public boolean R(j p0, j p1) {
        return true;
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
        if (var1) {
            String var2 = this.y();
            this.p = var2;
            return;
        }
        this.p = p0;
        return;
    }

    public boolean a() {
        return this.i;
    }

    public void b() {
        this.z0();
        this.S0(false);
        this.D0();
        return;
    }

    public boolean f0() {
        return false;
    }

    public boolean j0() {
        return false;
    }

    public boolean k0() {
        return true;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
        throw var1;
        continue;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.Z0(p0, p1, p3, r5, p4, 1, p7, p8);
        return;
    }

    public String r() {
        return this.p;
    }
}
