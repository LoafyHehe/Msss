// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import android.content.Context;
import ax.st.i;
import ax.x6.o0;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;
import java.io.BufferedOutputStream;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.security.KeyPair;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;

public class a {

    private static final Logger E;
    private static final String[] F;
    private static final Map G;
    private long A;
    private boolean B;
    private boolean C;
    private SSLContext D;
    private Context a;
    private Socket b;
    private BufferedOutputStream c;
    private j d;
    private j e;
    private String f;
    private boolean g;
    private ServerSocket h;
    private InetAddress i;
    private int j;
    private boolean k;
    private String l;
    private String m;
    private String n;
    private HashSet o;
    private j p;
    private SimpleDateFormat q;
    private SimpleDateFormat r;
    private SimpleDateFormat s;
    private SimpleDateFormat t;
    private Map u;
    private Map v;
    private List w;
    private Map x;
    private boolean y;
    private boolean z;

    static {
        Logger var1 = j.a(a.class);
        a.E = var1;
        a.F = var1;
        ConcurrentHashMap var2 = new ConcurrentHashMap();
        a.G = var2;
        return;
    }

    public a(Context p0, Socket p1, BufferedOutputStream p2, boolean p3, String p4) {
        super();
        this.g = false;
        HashSet var1 = new HashSet();
        this.o = var1;
        SimpleDateFormat var2 = new SimpleDateFormat(" MMM dd HH:mm ", Locale.US);
        this.q = var2;
        SimpleDateFormat var3 = new SimpleDateFormat(" MMM dd  yyyy ", Locale.US);
        this.r = var3;
        SimpleDateFormat var4 = new SimpleDateFormat("yyyyMMddHHmmss.SSS", Locale.US);
        this.s = var4;
        ConcurrentHashMap var5 = new ConcurrentHashMap();
        this.u = var5;
        ConcurrentHashMap var6 = new ConcurrentHashMap();
        this.v = var6;
        ArrayList var7 = new ArrayList();
        this.w = var7;
        ConcurrentHashMap var8 = new ConcurrentHashMap();
        this.x = var8;
        this.a = p0;
        this.b = p1;
        this.z = p3;
        this.c = p2;
        TimeZone var9 = DesugarTimeZone.getTimeZone("GMT");
        this.s.setTimeZone(var9);
        this.m = p4;
        boolean var10 = TextUtils.isEmpty(p4);
        if (var10) {
            this.k = true;
        }
        return;
    }

    private static String A(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1) {
            return "127.0.0.1";
        }
        int var2 = p0.indexOf(37);
        if (var2 >= 0) {
            String var3 = p0.substring(0, var2);
        }
        return var3;
    }

    private Socket B() {
        if (this.h == null) {
            Socket var1 = new Socket(this.i, this.j);
            var1.setSoTimeout(30000);
            Socket var2 = this.E(var1);
            return var2;
            var3.printStackTrace();
            this.d();
        } else {
            Socket var4 = this.h.accept();
            this.d();
            Socket var5 = this.E(var4);
            return var5;
            var6.printStackTrace();
        }
        return null;
    }

    private void D(String p0, a$a p1) {
        String var1 = p0.toUpperCase(Locale.US);
        boolean var2 = "TLS".equals(var1);
        if (!var2) {
            boolean var3 = "SSL".equals(var1);
            if (!var3) {
                this.O("504 Unsupported AUTH type\r\n");
                return;
            }
        }
        if (this.B) {
            this.O("503 Control connection is already protected\r\n");
            return;
        }
        String var4 = this.r();
        SSLContext var5 = a.s(this.a, var4);
        this.D = var5;
        if (var5 == null) {
            this.O("431 TLS is not available\r\n");
            return;
        }
        this.O("234 AUTH TLS OK\r\n");
        SSLSocketFactory var6 = this.D.getSocketFactory();
        InetAddress var7 = this.b.getInetAddress();
        String var8 = var7.getHostAddress();
        int var9 = this.b.getPort();
        Socket var10 = var6.createSocket(this.b, var8, var9, false);
        var10.setUseClientMode(false);
        var10.setNeedClientAuth(false);
        var10.startHandshake();
        this.b = var10;
        OutputStream var11 = var10.getOutputStream();
        BufferedOutputStream var12 = new BufferedOutputStream(var11);
        this.c = var12;
        this.B = true;
        p1.c = true;
        return;
        var13.printStackTrace();
        return;
    }

    private Socket E(Socket p0) {
        if (!this.C) {
            return p0;
        }
        if (this.D == null) {
            this.f(p0);
            return null;
        }
        SSLSocketFactory var1 = this.D.getSocketFactory();
        InetAddress var2 = p0.getInetAddress();
        String var3 = var2.getHostAddress();
        int var4 = p0.getPort();
        Socket var5 = var1.createSocket(p0, var3, var4, false);
        var5.setUseClientMode(false);
        var5.setNeedClientAuth(false);
        return var5;
    }

    private void F(j p0, boolean p1, long p2) {
        Socket var1 = this.B();
        if (var1 == null) {
            this.O("425 Error opening data socket\r\n");
            this.f(var1);
            return;
        }
        if (r4 > 0) {
            long var2 = p0.i();
            if (r5 < 0) {
                this.O("451 File IO error\r\n");
                return;
            }
        }
        if (this.g) {
        } else {
        }
        StringBuilder var3 = new StringBuilder("150 Opening ");
        var3.append("ASCII");
        var3.append(" mode data connection for writing\r\n");
        String var4 = var3.toString();
        this.O(var4);
        boolean var5 = this.N(var1);
        if (!var5) {
            this.O("426 Data socket or network error\r\n");
            this.f(var1);
            return;
        }
        k var6 = this.p(p0);
        i var7 = var6.u();
        InputStream var8 = var1.getInputStream();
        if (r4 > 0) {
            String var9 = p0.v();
            var7.o0(var9, p2, r11);
            String var10 = p0.v();
            OutputStream var11 = var7.c(var10, true);
        } else {
            String var14 = p0.v();
            OutputStream var15 = var7.c(var14, p1);
            continue;
            if (var11 != null) {
                int var16 = var8.read(new byte[65536]);
                if (var16 >= 0) {
                    if (var16 == 0) {
                        Thread.sleep(5L, p2);
                        continue;
                    }
                    var11.write(new byte[65536], 0, var16);
                    continue;
                }
                var11.flush();
                this.O("226 Data transmission for writing succeeded\r\n");
            } else {
                this.O("451 Permission denied\r\n");
            }
            if (var8 != null) {
                var8.close();
            }
            if (var11 == null) { break; }
            var11.close();
            var13.printStackTrace();
            this.O("451 File IO error\r\n");
            if (var8 != null) {
                var8.close();
            }
            if (var8 == null) { break; }
            var8.close();
        }
        this.O("550 No such file or directory.\r\n");
        if (var8 != null) {
            var8.close();
        }
        if (var8 != null) {
            var8.close();
        }
        return;
        if (var8 != null) {
            var8.close();
        }
        if (var11 != null) {
            var11.close();
        }
        throw var12;
    }

    private static void G(Context p0, String p1, KeyStore p2) {
        ByteArrayOutputStream var1 = new ByteArrayOutputStream();
        p2.store(var1, new char[11]);
        byte[] var2 = var1.toByteArray();
        String var3 = Base64.encodeToString(var2, 2);
        e.h(p0, p1, var3);
        return;
        var4.printStackTrace();
        return;
    }

    private boolean H(Socket p0, byte[] p1) {
        boolean var1 = this.I(p0, p1, 0, p1.length);
        return var1;
    }

    private boolean I(Socket p0, byte[] p1, int p2, int p3) {
        OutputStream var1 = p0.getOutputStream();
        var1.write(p1, p2, p3);
        return true;
        var2.printStackTrace();
        return false;
    }

    private void J(j p0, long p1) {
        k var1 = this.p(p0);
        Socket var2 = this.B();
        if (var2 == null) {
            this.O("425 Error opening data socket\r\n");
            this.f(var2);
            return;
        }
        this.O("150 Sending file\r\n");
        boolean var3 = this.N(var2);
        if (!var3) {
            this.O("426 Data socket or network error\r\n");
            this.f(var2);
            return;
        }
        InputStream var4 = var1.H(p0, p1, r7);
        int var5 = var4.read(new byte[65536]);
        if (var5 >= 0) {
            boolean var6 = this.I(var2, new byte[65536], 0, var5);
            if (var6) { continue; }
            this.O("426 Data socket or network error\r\n");
        } else {
            this.O("226 File transmission succeeded\r\n");
            var4.close();
            this.O("426 Data socket or network error\r\n");
            if (var4 != null) {
                continue;
                this.O("550 Operation on invalid file\r\n");
                if (var4 != null) {
                    continue;
                }
            }
            this.f(var2);
            return;
        }
        if (var4 != null) {
            var4.close();
        }
        throw var7;
    }

    private void K(String p0, String p1) {
        Socket var1 = this.B();
        if (var1 == null) {
            this.O("425 Error opening data socket\r\n");
            this.f(var1);
            return;
        }
        if (this.g) {
        } else {
        }
        String var2 = e.k("150 Opening ", "ASCII", " mode data connection for ", p0, "\r\n");
        this.O(var2);
        boolean var3 = this.N(var1);
        if (!var3) {
            this.O("426 Data socket or network error\r\n");
            this.f(var1);
            return;
        }
        byte[] var4 = p1.getBytes();
        boolean var5 = this.H(var1, var4);
        if (var5) {
            this.O("226 Data transmission succeeded\r\n");
        } else {
            this.O("426 Data socket or network error\r\n");
        }
        this.f(var1);
        return;
    }

    private int L() {
        this.d();
        ServerSocket var1 = new ServerSocket(0, 5);
        this.h = var1;
        int var2 = var1.getLocalPort();
        return var2;
        var3.printStackTrace();
        return var2;
    }

    private void M(j p0, String p1) {
        this.e = p0;
        this.f = p1;
        return;
    }

    private boolean N(Socket p0) {
        if (!(p0 instanceof SSLSocket)) {
            return true;
        }
        p0.startHandshake();
        return true;
        var1.printStackTrace();
        return false;
    }

    private void a(StringBuilder p0, boolean p1, j p2, String p3) {
        if (p1) {
            p0.append(" ");
        }
        boolean var1 = p2.isDirectory();
        if (var1) {
            p0.append("Type=dir;Modify=");
            long var2 = p2.j();
            Date var3 = new Date(var2, r2);
            String var4 = this.s.format(var3);
            p0.append(var4);
            p0.append(";Perm=el; ");
            if (p3 == null) {
                String var5 = p2.s();
                p0.append(var5);
            } else {
                p0.append(p3);
                p0.append("Type=file;Size=");
                long var6 = p2.i();
                p0.append(var6, r1);
                p0.append(";Modify=");
                long var7 = p2.j();
                Date var8 = new Date(var7, r2);
                String var9 = this.s.format(var8);
                p0.append(var9);
                p0.append(";Perm=");
                p0.append("r");
                i var10 = p2.G();
                if (var10 == i.w0) {
                    p0.append("w");
                } else {
                    boolean var11 = p2.f();
                    if (var11) {
                        p0.append("w");
                    }
                }
                p0.append("; ");
                if (p3 == null) {
                    String var12 = p2.s();
                    p0.append(var12);
                } else {
                    p0.append(p3);
                }
            }
        }
        p0.append("\r\n");
        return;
    }

    private void b(o0 p0, String p1) {
        i var1 = p0.d();
        boolean var2 = i.R(var1);
        if (!var2) {
            b.g("Not local file location in FTP!");
            return;
        }
        k var3 = z.e(p0);
        boolean var4 = var3.a();
        if (!var4) {
            var3.h(null);
            boolean var5 = var3.a();
            if (!var5) {
                return;
            }
        }
        var3.n0();
        String var6 = p0.e();
        j var7 = var3.A(var6);
        Object var8 = this.u.put(p0, var3);
        Object var9 = this.v.put(p0, var7);
        Object var10 = this.x.put(p0, p1);
        boolean var11 = this.w.add(p0);
        return;
        var3.k0(false);
        return;
    }

    private boolean c(String p0, String p1) {
        boolean var1 = TextUtils.isEmpty(this.n);
        if (!var1) {
            boolean var2 = this.n.equals(p0);
            if (!var2) {
                return false;
            }
        }
        boolean var3 = TextUtils.isEmpty(this.m);
        if (!var3) {
            boolean var4 = this.m.equals(p1);
            if (!var4) {
                return false;
            }
        }
        return true;
    }

    private void d() {
        if (this.h != null) {
            this.h.close();
            var1.printStackTrace();
            this.h = null;
        }
        return;
    }

    private void f(Socket p0) {
        if (p0 != null) {
            boolean var1 = p0.isClosed();
            if (!var1) {
                OutputStream var2 = p0.getOutputStream();
                var2.close();
                p0.close();
                return;
                var3.printStackTrace();
            }
        }
        return;
    }

    private String g(j p0, boolean p1, boolean p2) {
        String var1 = p0.s();
        boolean var2 = var1.contains("*");
        if (!var2) {
            String var3 = p0.s();
            boolean var4 = var3.contains(File.separator);
            if (!var4) {
                StringBuilder var5 = new StringBuilder();
                String var6 = this.q(p0);
                if (p1) {
                    this.a(var5, false, p0, var6);
                } else {
                    if (!p2) {
                        boolean var7 = p0.isDirectory();
                        if (var7) {
                            var5.append("drwxr-xr-x 1 owner group");
                        } else {
                            var5.append("-rw-r--r-- 1 owner group");
                        }
                        long var8 = p0.i();
                        Long var9 = Long.valueOf(var8, r4);
                        new Object[1][0] = var9;
                        String var10 = String.format(Locale.US, "%13d", new Object[1]);
                        var5.append(var10);
                        long var11 = System.currentTimeMillis();
                        long var12 = p0.j();
                        if (r4 > 0) {
                        } else {
                        }
                        long var13 = p0.j();
                        Date var14 = new Date(var13, new Object[1]);
                        String var15 = this.q.format(var14);
                        var5.append(var15);
                    }
                    var5.append(var6);
                    var5.append("\r\n");
                }
                String var16 = var5.toString();
                return var16;
            }
        }
        return null;
    }

    private static X509Certificate h(String p0, KeyPair p1) {
        long var1 = System.currentTimeMillis();
        Date var2 = new Date((var1 - 86400000L), r3);
        Date var3 = new Date((var1 + 315360000000L), r1);
        c var4 = new c("CN=Cx File Explorer FTPS Server");
        SecureRandom var5 = new SecureRandom();
        BigInteger var6 = new BigInteger(160, var5);
        PublicKey var7 = p1.getPublic();
        d var8 = new d(var4, var6, var2, var3, var4, var7);
        b var9 = new b(false);
        c var10 = var8.a(e.s0, true, var9);
        k var11 = new k(160);
        c var12 = var8.a(e.o0, true, var11);
        d var13 = new d(j.Z);
        c var14 = var8.a(e.G0, false, var13);
        i var15 = a.k(p0);
        c var16 = var8.a(e.q0, false, var15);
        a var17 = new a("SHA256withRSA");
        PrivateKey var18 = p1.getPrivate();
        a var19 = var17.b(var18);
        c var20 = new c();
        b var21 = var8.b(var19);
        X509Certificate var22 = var20.a(var21);
        return var22;
    }

    private static KeyStore i(String p0) {
        KeyPairGenerator var1 = KeyPairGenerator.getInstance("RSA");
        var1.initialize(2048);
        KeyPair var2 = var1.generateKeyPair();
        X509Certificate var3 = a.h(p0, var2);
        String var4 = KeyStore.getDefaultType();
        KeyStore var5 = KeyStore.getInstance(var4);
        var5.load(null, null);
        PrivateKey var6 = var2.getPrivate();
        new Certificate[1][0] = var3;
        var5.setKeyEntry("ftp_server", var6, new char[11], new Certificate[1]);
        return var5;
    }

    private static SSLContext j(Context p0, String p1) {
        KeyStore var1 = a.x(p0, p1);
        if (var1 == null) {
            KeyStore var2 = a.i(p1);
            a.G(p0, p1, var2);
        }
        String var3 = KeyManagerFactory.getDefaultAlgorithm();
        KeyManagerFactory var4 = KeyManagerFactory.getInstance(var3);
        var4.init(var2, new char[11]);
        SSLContext var5 = SSLContext.getInstance("TLSv1.2");
        KeyManager[] var6 = var4.getKeyManagers();
        SecureRandom var7 = new SecureRandom();
        var5.init(var6, null, var7);
        return var5;
    }

    private static i k(String p0) {
        ArrayList var1 = new ArrayList();
        boolean var2 = TextUtils.isEmpty(p0);
        if (!var2) {
            boolean var3 = "127.0.0.1".equals(p0);
            if (!var3) {
                h var4 = new h(7, p0);
                boolean var5 = var1.add(var4);
            }
        }
        int var6 = var1.size();
        Object[] var7 = var1.toArray(new h[var6]);
        i var8 = new i(var7);
        return var8;
    }

    private String l(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (!var1) {
            boolean var2 = this.v(p0);
            if (var2) {
                return "/";
            }
            boolean var3 = p0.endsWith(File.separator);
            if (var3) {
                String var4 = d.p(1, 0, p0);
            }
            boolean var5 = var4.startsWith(File.separator);
            if (var5) {
                return var4;
            }
            String var6 = h1.R(this.f, var4);
            return var6;
        }
        g.l("Paramater is empty");
        return null;
    }

    private j o(String p0) {
        boolean var1 = this.v(p0);
        if (var1) {
            return this.d;
        }
        Set var2 = this.x.entrySet();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            Object var6 = var5.getKey();
            Object var7 = var5.getValue();
            Object var8 = this.v.get(var6);
            if (var8 == null) {
                StringBuilder var9 = new StringBuilder(":");
                j var10 = j.G();
                String var11 = var10.U();
                var9.append(var11);
                var9.append(":");
                j var12 = j.G();
                boolean var13 = var12.t0();
                var9.append(var13);
                String var14 = var9.toString();
                b.g(var14);
                continue;
            }
            boolean var15 = h1.J(var7, p0);
            if (!var15) {
                boolean var16 = h1.H(var7, p0);
                if (!var16) { continue; }
            }
            String var17 = var8.v();
            boolean var18 = "/".equals(var17);
            if (var18) {
                String var19 = p0.replaceFirst(var7, "");
                boolean var20 = TextUtils.isEmpty(var19);
                if (var20) {
                } else {
                    String var21 = p0.replaceFirst(var7, var17);
                }
            }
        }
        if (0 != 0) {
            Object var22 = this.u.get(null);
            if (var22 != null) {
                j var23 = var22.A(null);
                return var23;
            }
            String var24 = 0.k();
            StringBuilder var25 = new StringBuilder("No file operator available : ");
            var25.append(var24);
            String var26 = var25.toString();
            j var27 = new j(var26);
            throw var27;
        }
        String var28 = e.a("File not exist : ", p0);
        t var29 = new t(var28);
        throw var29;
    }

    private k p(j p0) {
        o0 var1 = p0.I();
        Object var2 = this.u.get(var1);
        return var2;
    }

    private String q(j p0) {
        boolean var1 = h1.F(p0);
        if (var1) {
            o0 var2 = p0.I();
            Object var3 = this.x.get(var2);
            if (var3 != null) {
                String var4 = h1.h(var3);
                return var4;
            }
            b.g("root path is not available");
            String var5 = p0.s();
            return var5;
        }
        String var6 = p0.s();
        return var6;
    }

    private String r() {
        InetAddress var1 = this.b.getLocalAddress();
        if (var1 != null) {
            String var2 = var1.getHostAddress();
            String var3 = a.A(var2);
            return var3;
        }
        return "127.0.0.1";
    }

    private static SSLContext s(Context p0, String p1) {
        String var1 = a.A(p1);
        Object var2 = a.G.get(var1);
        if (var2 != null) {
            return var2;
        }
        Object var3 = a.G.get(var1);
        if (var3 == null) {
            SSLContext var4 = a.j(p0, var1);
            Object var5 = a.G.put(var1, var4);
            var7.printStackTrace();
            return null;
        }
        return var3;
        throw var6;
    }

    private boolean u(j p0) {
        o0 var1 = p0.I();
        if (var1 == o0.h) {
        } else {
            boolean var2 = p0.c();
        }
        boolean var3 = p0.isDirectory();
        if (var3) {
            if (var2) {
                boolean var4 = this.w(p0);
                if (var4) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean v(String p0) {
        boolean var1 = "/".equals(p0);
        return var1;
    }

    private boolean w(j p0) {
        o0 var1 = p0.I();
        String var2 = var1.e();
        String var3 = p0.v();
        boolean var4 = var3.startsWith(var2);
        if (!var4) {
            String var5 = p0.v();
            boolean var6 = "/".equals(var5);
            if (var6) {
            } else {
                return false;
            }
        }
        return true;
    }

    private static KeyStore x(Context p0, String p1) {
        String var1 = e.c(p0, p1);
        boolean var2 = TextUtils.isEmpty(var1);
        if (var2) {
            return null;
        }
        byte[] var3 = Base64.decode(var1, 2);
        String var4 = KeyStore.getDefaultType();
        KeyStore var5 = KeyStore.getInstance(var4);
        ByteArrayInputStream var6 = new ByteArrayInputStream(var3);
        var5.load(var6, new char[11]);
        boolean var7 = var5.containsAlias("ftp_server");
        if (!var7) {
            e.e(p0, p1);
            return null;
        } else {
            return var5;
        }
        var8.printStackTrace();
        e.e(p0, p1);
        return null;
    }

    private String y(String p0) {
        String var1 = e.b("550 ", p0, ": No such file or directory.\r\n");
        return var1;
    }

    private boolean z(String p0) {
        boolean var1 = this.o.contains(p0);
        return var1;
    }

    public void C(String p0, a$a p1, boolean p2) {
        String[] var1 = p0.split(" ", 2);
        if (var1 != null) {
            if (var1.length == 0) {
            } else {
                String var2 = "FTP INPUT : ".concat(p0);
                a.E.fine(var2);
                String var3 = var1[0].trim();
                String var4 = var3.toUpperCase();
                if (var1.length > 1) {
                    String var5 = var1[1].trim();
                } else {
                    continue;
                }
                if (!this.k) {
                    boolean var6 = this.z(var4);
                    if (var6) {
                        this.O("530 Login incorrect\r\n");
                        this.A = 0L;
                        return;
                    } else {
                        boolean var8 = "NOOP".equals(var4);
                        if (var8) {
                            this.O("200 NOOP OK\r\n");
                        } else {
                            boolean var9 = "AUTH".equals(var4);
                            if (var9) {
                                this.D(var5, p1);
                                continue;
                            }
                            boolean var10 = "PBSZ".equals(var4);
                            if (var10) {
                                if (!this.B) { break; }
                                this.O("200 PBSZ=0\r\n");
                                continue;
                                this.O("503 TLS is required\r\n");
                                continue;
                            }
                            boolean var11 = "PROT".equals(var4);
                            if (var11) {
                                if (this.B) { break; }
                                this.O("503 TLS is required\r\n");
                                continue;
                                String var12 = var5.toUpperCase(Locale.US);
                                boolean var13 = "P".equals(var12);
                                if (!var13) { break; }
                                this.C = true;
                                this.O("200 Protection set to Private\r\n");
                                continue;
                                String var14 = var5.toUpperCase(Locale.US);
                                boolean var15 = "C".equals(var14);
                                if (!var15) { break; }
                                this.C = false;
                                this.O("200 Protection set to Clear\r\n");
                                continue;
                                this.O("536 Unsupported PROT level\r\n");
                                continue;
                            }
                            boolean var16 = "OPTS".equals(var4);
                            if (var16) {
                                String var17 = var5.toUpperCase();
                                boolean var18 = "UTF8 ON".equals(var17);
                                if (var18) { break; }
                                String var19 = var5.toUpperCase();
                                boolean var20 = "UTF-8 ON".equals(var19);
                                if (!var20) { break; }
                                boolean var21 = var5.startsWith("MLST");
                                if (!var21) { break; }
                                this.O("501 Unsupported Options\r\n");
                                continue;
                                b var22 = c.h();
                                b var23 = var22.f();
                                b var24 = var23.c("UNSUPPORTED FTP OPTIONS");
                                b var25 = var24.g(p0);
                                var25.h();
                                this.O("501 Unsupported Options\r\n");
                                continue;
                                this.O("200 UTF8 OK\r\n");
                                continue;
                            }
                            boolean var26 = "USER".equals(var4);
                            if (var26) {
                                if (!this.k) { break; }
                                this.O("230 Access granted\r\n");
                                continue;
                                this.l = var5;
                                this.O("331 Password required\r\n");
                                continue;
                            }
                            boolean var27 = "PASS".equals(var4);
                            if (var27) {
                                if (!p2) { break; }
                                this.O("530 Maximum number of login attempts exceeded\r\n");
                                continue;
                                boolean var28 = this.c(this.l, var5);
                                if (!var28) { break; }
                                this.O("230 Access granted\r\n");
                                this.k = true;
                                continue;
                                p1.b = true;
                                this.O("530 Login incorrect\r\n");
                                continue;
                            }
                            boolean var29 = "SYST".equals(var4);
                            if (var29) {
                                this.O("215 UNIX Type: L8\r\n");
                                continue;
                            }
                            boolean var30 = "PWD".equals(var4);
                            if (var30) {
                                StringBuilder var31 = new StringBuilder("257 \"");
                                var31.append(this.f);
                                var31.append("\"\r\n");
                                String var32 = var31.toString();
                                this.O(var32);
                                continue;
                            }
                            boolean var33 = "TYPE".equals(var4);
                            if (var33) {
                                boolean var34 = "I".equals(var5);
                                if (var34) { break; }
                                boolean var35 = "L 8".equals(var5);
                                if (!var35) { break; }
                                boolean var36 = "A".equals(var5);
                                if (var36) { break; }
                                boolean var37 = "A N".equals(var5);
                                if (!var37) { break; }
                                this.O("503 Unknown TYPE command\r\n");
                                continue;
                                this.g = false;
                                this.O("200 ASCII type set\r\n");
                                continue;
                                this.g = true;
                                this.O("200 Binary type set\r\n");
                                continue;
                            }
                            boolean var38 = "PASV".equals(var4);
                            if (var38) {
                                InetAddress var39 = this.b.getLocalAddress();
                                if (var39 == null) { break; }
                                int var40 = this.L();
                                if (var40 > 0) { break; }
                                String var41 = var39.getHostAddress();
                                String var42 = var41.replace(46, 44);
                                StringBuilder var43 = new StringBuilder("227 Entering Passive Mode (");
                                var43.append(var42);
                                var43.append(",");
                                var43.append((46 / var40));
                                var43.append(",");
                                var43.append((var40 % var40));
                                var43.append(").\r\n");
                                String var44 = var43.toString();
                                this.O(var44);
                                continue;
                                this.O("502 Cannot open a port\r\n");
                                continue;
                            }
                            boolean var45 = "PORT".equals(var4);
                            if (var45) {
                                String[] var46 = var5.split(",");
                                if (var46 == null) { break; }
                                if (var46.length == 6) { break; }
                                if (0 >= 4) { break; }
                                int var47 = Integer.parseInt(var46[0]);
                                if (var47 < 128) { break; }
                                new byte[4][0] = (var47 + var47);
                                continue;
                                int var49 = Integer.parseInt(var46[4]);
                                int var50 = Integer.parseInt(var46[5]);
                                this.j = ((var49 * var49) + var50);
                                InetAddress var51 = InetAddress.getByAddress(new byte[4]);
                                this.i = var51;
                                this.O("200 PORT OK\r\n");
                                this.d();
                                continue;
                                var52.printStackTrace();
                                this.O("550 Unknown host\r\n");
                                continue;
                                var48.printStackTrace();
                                this.O("550 Invalid PORT arguments\r\n");
                                continue;
                                this.O("550 Invalid PORT arguments\r\n");
                                continue;
                            }
                            boolean var53 = "SIZE".equals(var4);
                            if (var53) {
                                String var54 = this.l(var5);
                                j var55 = this.o(var54);
                                if (var55 == null) { break; }
                                boolean var56 = var55.h();
                                if (var56) { break; }
                                String var57 = this.y(var5);
                                this.O(var57);
                                continue;
                                if (var55 == null) { break; }
                                boolean var58 = var55.isDirectory();
                                if (!var58) { break; }
                                long var59 = var55.i();
                                StringBuilder var60 = new StringBuilder("213 ");
                                var60.append(var59, "550 MDTM request on an invalid file\r\n");
                                var60.append("\r\n");
                                String var61 = var60.toString();
                                this.O(var61);
                                continue;
                                this.O("550 SIZE request on an invalid file\r\n");
                                continue;
                                this.O("501 Syntax error\r\n");
                                continue;
                                this.O("550 Unknown error.\r\n");
                                continue;
                                String var62 = this.y(var5);
                                this.O(var62);
                                continue;
                            }
                            boolean var63 = "MDTM".equals(var4);
                            if (var63) {
                                String var64 = this.l(var5);
                                j var65 = this.o(var64);
                                if (var65 == null) { break; }
                                boolean var66 = var65.h();
                                if (var66) { break; }
                            }
                        }
                    }
                }
            }
        }
        // ... (1031 additional opcodes)
    }

    public void O(String p0) {
        byte[] var1 = p0.getBytes();
        this.P(var1);
        return;
    }

    public void P(byte[] p0) {
        this.c.write(p0);
        this.c.flush();
        return;
        var1.printStackTrace();
        return;
    }

    public void e() {
        this.d();
        Collection var1 = this.u.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            boolean var5 = t.b2();
            if (var5) {
                boolean var6 = var4.Y();
                if (var6) {
                    var4.n(null);
                }
            }
            var4.k0(true);
            continue;
        }
        this.u.clear();
        this.x.clear();
        this.v.clear();
        this.w.clear();
        return;
    }

    public InputStream m() {
        InputStream var1 = this.b.getInputStream();
        return var1;
    }

    public BufferedOutputStream n() {
        return this.c;
    }

    public void t() {
        List var1 = Arrays.asList(a.F);
        boolean var2 = this.o.addAll(var1);
        j var3 = j.G();
        var3.K0();
        this.b(o0.e, "/device");
        k var4 = z.e(o0.h);
        i var5 = var4.u();
        File var6 = new File("/");
        t var7 = new t(var5, var6, o0.h, true, false, true, false, 0L, r11, 0L, r13);
        this.d = var7;
        this.M(var7, "/");
        j var8 = j.G();
        boolean var9 = var8.t0();
        this.y = var9;
        if (var9) {
            this.b(o0.f, "/sdcard");
        }
        if (this.z) {
            boolean var10 = j.C(this.a);
            if (var10) {
                this.b(o0.h, "/system");
            }
        }
        j var11 = j.G();
        List var12 = var11.B();
        if (var12 != null) {
            Iterator var13 = var12.iterator();
            boolean var14 = var13.hasNext();
            if (var14) {
                Object var15 = var13.next();
                i var16 = var15.d();
                boolean var17 = i.d0(var16);
                if (!var17) {
                    continue;
                }
                StringBuilder var18 = new StringBuilder("/sdcard");
                var18.append(2);
                String var19 = var18.toString();
                this.b(var15, var19);
                continue;
            }
        }
        j var20 = j.G();
        List var21 = var20.C();
        HashSet var22 = new HashSet();
        if (var21 != null) {
            Iterator var23 = var21.iterator();
            boolean var24 = var23.hasNext();
            if (var24) {
                Object var25 = var23.next();
                i var26 = var25.d();
                boolean var27 = i.R(var26);
                if (!var27) {
                    continue;
                }
                String var28 = var25.f(this.a);
                boolean var29 = var22.contains(var28);
                if (var29) {
                    StringBuilder var30 = g.k(var28, " ");
                    var30.append(2);
                    String var31 = var30.toString();
                    continue;
                }
                String var32 = e.a("/", var28);
                this.b(var25, var32);
                boolean var33 = var22.add(var28);
                continue;
            }
        }
        return;
    }
}
