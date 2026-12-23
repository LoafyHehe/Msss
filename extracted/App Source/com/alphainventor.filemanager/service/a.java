// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        ConcurrentHashMap var4 = new ConcurrentHashMap();
        a.G = var4;
        return;
    }

    public a(Context p0, Socket p1, BufferedOutputStream p2, boolean p3, String p4) {
        super();
        this.g = 0;
        HashSet var3 = new HashSet();
        this.o = var3;
        SimpleDateFormat var5 = new SimpleDateFormat(" MMM dd HH:mm ", Locale.US);
        this.q = var5;
        SimpleDateFormat var7 = new SimpleDateFormat(" MMM dd  yyyy ", Locale.US);
        this.r = var7;
        SimpleDateFormat var9 = new SimpleDateFormat("yyyyMMddHHmmss.SSS", Locale.US);
        this.s = var9;
        ConcurrentHashMap var11 = new ConcurrentHashMap();
        this.u = var11;
        ConcurrentHashMap var13 = new ConcurrentHashMap();
        this.v = var13;
        ArrayList var15 = new ArrayList();
        this.w = var15;
        ConcurrentHashMap var17 = new ConcurrentHashMap();
        this.x = var17;
        this.a = p0;
        this.b = p1;
        this.z = p3;
        this.c = p2;
        TimeZone var23 = DesugarTimeZone.getTimeZone("GMT");
        this.s.setTimeZone(var23);
        this.m = p4;
        boolean var26 = TextUtils.isEmpty(p4);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 5]
        }
        this.k = 1;
        return;
    }

    private static String A(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return "127.0.0.1";
        int var6 = "127.0.0.1".indexOf(37);
        if (var6 < 0) {
            // jump to target [offset 7]
        }
        String var10 = "127.0.0.1".substring(0, var6);
        return var10;
    }

    private Socket B() {
        if (this.h != null && this.h != 0) {
            // jump to target [offset 29]
        }
        Socket var4 = new Socket(this.i, this.j);
        var4.setSoTimeout(30000);
        Socket var6 = this.E(var4);
        return var6;
        var6.printStackTrace();
        this.d();
        Socket var10 = var6.accept();
        this.d();
        Socket var12 = this.E(var10);
        return var12;
        var12.printStackTrace();
        return 0;
    }

    private void D(String p0, a$a p1) {
        String var1 = p0.toUpperCase(Locale.US);
        boolean var2 = "TLS".equals(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 16]
        }
        boolean var6 = "SSL".equals(var1);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 8]
        }
        this.O("504 Unsupported AUTH type\r\n");
        return;
        if (this.B == null || this.B == 0) {
            // jump to target [offset 8]
        }
        this.O("503 Control connection is already protected\r\n");
        return;
        String var17 = this.r();
        SSLContext var18 = a.s(this.a, var17);
        this.D = var18;
        if (var18 != null && var18 != 0) {
            // jump to target [offset 8]
        }
        this.O("431 TLS is not available\r\n");
        return;
        this.O("234 AUTH TLS OK\r\n");
        SSLSocketFactory var26 = this.D.getSocketFactory();
        InetAddress var27 = this.b.getInetAddress();
        String var28 = var27.getHostAddress();
        int var29 = this.b.getPort();
        Socket var30 = var26.createSocket(this.b, var28, var29, 0);
        var30.setUseClientMode(0);
        var30.setNeedClientAuth(0);
        var30.startHandshake();
        this.b = var30;
        OutputStream var35 = var30.getOutputStream();
        BufferedOutputStream var36 = new BufferedOutputStream(var35);
        this.c = var36;
        this.B = 1;
        p1.c = 1;
        return;
        1.printStackTrace();
        return;
    }

    private Socket E(Socket p0) {
        if (this.C != null && this.C != 0) {
            // jump to target [offset 3]
        }
        return p0;
        if (this.D != null && this.D != 0) {
            // jump to target [offset 7]
        }
        this.f(p0);
        return 0;
        SSLSocketFactory var10 = this.D.getSocketFactory();
        InetAddress var11 = 0.getInetAddress();
        String var12 = var11.getHostAddress();
        int var13 = 0.getPort();
        Socket var14 = var10.createSocket(0, var12, var13, 0);
        var14.setUseClientMode(0);
        var14.setNeedClientAuth(0);
        return var14;
    }

    private void F(j p0, boolean p1, long p2) {
        Socket var1 = this.B();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        this.O("425 Error opening data socket\r\n");
        this.f(var1);
        return;
        if (r4 <= 0) {
            // jump to target [offset 14]
        }
        long var11 = "425 Error opening data socket\r\n".i();
        if (r5 >= 0) {
            // jump to target [offset 6]
        }
        this.O("451 File IO error\r\n");
        return;
        if (this.g == null || this.g == 0) {
            // jump to target [offset 5]
        }
        StringBuilder var20 = new StringBuilder("150 Opening ");
        StringBuilder var21 = var20.append("ASCII");
        StringBuilder var22 = var20.append(" mode data connection for writing\r\n");
        String var23 = var20.toString();
        this.O(var23);
        boolean var25 = this.N(var1);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 11]
        }
        this.O("426 Data socket or network error\r\n");
        this.f(var1);
        return;
        k var32 = this.p("426 Data socket or network error\r\n");
        i var33 = var32.u();
        InputStream var34 = var1.getInputStream();
        if (r4 <= 0) {
            // jump to target [offset 33]
        }
        String var38 = "426 Data socket or network error\r\n".v();
        var33.o0(var38, p2, r11);
        String var40 = "426 Data socket or network error\r\n".v();
        OutputStream var41 = var33.c(var40, 1);
        String var42 = var34.v();
        OutputStream var43 = var33.c(var42, var34);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 34]
        }
        int var47 = var34.read(new byte[65536]);
        if (var47 < 0) {
            // jump to target [offset 15]
        }
        if (var47 != null && var47 != 0) {
            // jump to target [offset 8]
        }
        Thread.sleep(5L, p2);
        var34.write(new byte[65536], 0, 5L);
        var34.flush();
        this.O("226 Data transmission for writing succeeded\r\n");
        this.O("451 Permission denied\r\n");
        if (var34 == null || var34 == 0) {
            // jump to target [offset 7]
        }
        var34.close();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 52]
        }
        var34.close();
        var34.printStackTrace();
        this.O("451 File IO error\r\n");
        if (var34 == null || var34 == 0) {
            // jump to target [offset 7]
        }
        var34.close();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 25]
        }
        var34.close();
        this.O("550 No such file or directory.\r\n");
        if (var34 == null || var34 == 0) {
            // jump to target [offset 7]
        }
        var34.close();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 5]
        }
        var34.close();
        return;
        if (var34 == null || var34 == 0) {
            // jump to target [offset 7]
        }
        var34.close();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 5]
        }
        var34.close();
        throw "550 No such file or directory.\r\n";
    }

    private static void G(Context p0, String p1, KeyStore p2) {
        ByteArrayOutputStream var1 = new ByteArrayOutputStream();
        p2.store(var1, new char[11]);
        byte[] var3 = var1.toByteArray();
        String var4 = Base64.encodeToString(var3, 2);
        e.h(p0, p1, var4);
        return;
        p0.printStackTrace();
        return;
    }

    private boolean H(Socket p0, byte[] p1) {
        boolean var1 = this.I(p0, p1, 0, r1);
        return var1;
    }

    private boolean I(Socket p0, byte[] p1, int p2, int p3) {
        OutputStream var1 = p0.getOutputStream();
        var1.write(p1, p2, p3);
        return 1;
        1.printStackTrace();
        return 0;
    }

    private void J(j p0, long p1) {
        k var1 = this.p(p0);
        Socket var2 = this.B();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 11]
        }
        this.O("425 Error opening data socket\r\n");
        this.f(var2);
        return;
        this.O("150 Sending file\r\n");
        boolean var10 = this.N(var2);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 9]
        }
        this.O("426 Data socket or network error\r\n");
        this.f(var2);
        return;
        InputStream var17 = var1.H("425 Error opening data socket\r\n", p1, r7);
        int var18 = var17.read(new byte[65536]);
        if (var18 < 0) {
            // jump to target [offset 15]
        }
        boolean var22 = this.I(var2, new byte[65536], 0, var18);
        if (var22 != null && var22 != 0) {
            // jump to target [offset -11]
        }
        this.O("426 Data socket or network error\r\n");
        this.O("226 File transmission succeeded\r\n");
        var17.close();
        this.O("426 Data socket or network error\r\n");
        if (var17 == null || var17 == 0) {
            // jump to target [offset 11]
        }
        this.O("550 Operation on invalid file\r\n");
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        this.f(var2);
        return;
        if (var17 == null || var17 == 0) {
            // jump to target [offset 5]
        }
        var17.close();
        throw "550 Operation on invalid file\r\n";
    }

    private void K(String p0, String p1) {
        Socket var1 = this.B();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        this.O("425 Error opening data socket\r\n");
        this.f(var1);
        return;
        if (this.g == null || this.g == 0) {
            // jump to target [offset 5]
        }
        String var11 = e.k("150 Opening ", "ASCII", " mode data connection for ", "425 Error opening data socket\r\n", "\r\n");
        this.O(var11);
        boolean var13 = this.N(var1);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 9]
        }
        this.O("426 Data socket or network error\r\n");
        this.f(var1);
        return;
        byte[] var20 = p1.getBytes();
        boolean var21 = this.H(var1, var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 8]
        }
        this.O("226 Data transmission succeeded\r\n");
        this.O("426 Data socket or network error\r\n");
        this.f(var1);
        return;
    }

    private int L() {
        this.d();
        ServerSocket var2 = new ServerSocket(0, 5);
        this.h = var2;
        int var4 = var2.getLocalPort();
        return var4;
        var2.printStackTrace();
        return var4;
    }

    private void M(j p0, String p1) {
        this.e = p0;
        this.f = p1;
        return;
    }

    private boolean N(Socket p0) {
        if ((p0 instanceof SSLSocket) != null && (p0 instanceof SSLSocket) != 0) {
            // jump to target [offset 3]
        }
        return 1;
        p0.startHandshake();
        return 1;
        p0.printStackTrace();
        return 0;
    }

    private void a(StringBuilder p0, boolean p1, j p2, String p3) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        StringBuilder var4 = p0.append(" ");
        boolean var5 = p2.isDirectory();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 44]
        }
        StringBuilder var9 = p0.append("Type=dir;Modify=");
        long var10 = p2.j();
        Date var11 = new Date(var10, r2);
        String var12 = this.s.format(var11);
        StringBuilder var13 = p0.append(var12);
        StringBuilder var14 = p0.append(";Perm=el; ");
        if (p3 != null && p3 != 0) {
            // jump to target [offset 10]
        }
        String var18 = p2.s();
        StringBuilder var19 = p0.append(var18);
        StringBuilder var20 = p0.append(p3);
        StringBuilder var21 = p0.append("Type=file;Size=");
        long var22 = p2.i();
        StringBuilder var23 = p0.append(var22, var10);
        StringBuilder var24 = p0.append(";Modify=");
        long var25 = p2.j();
        Date var26 = new Date(var25, r2);
        String var27 = this.s.format(var26);
        StringBuilder var28 = p0.append(var27);
        StringBuilder var29 = p0.append(";Perm=");
        StringBuilder var30 = p0.append("r");
        i var31 = p2.G();
        if (var31 != i.w0) {
            // jump to target [offset 6]
        }
        StringBuilder var35 = p0.append("w");
        boolean var36 = p2.f();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 5]
        }
        StringBuilder var40 = p0.append("w");
        StringBuilder var41 = p0.append("; ");
        if (p3 != null && p3 != 0) {
            // jump to target [offset 10]
        }
        String var45 = p2.s();
        StringBuilder var46 = p0.append(var45);
        StringBuilder var47 = p0.append(p3);
        StringBuilder var48 = p0.append("\r\n");
        return;
    }

    private void b(o0 p0, String p1) {
        i var1 = p0.d();
        boolean var2 = i.R(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 8]
        }
        b.g("Not local file location in FTP!");
        return;
        k var8 = z.e("Not local file location in FTP!");
        boolean var9 = var8.a();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 13]
        }
        var8.h(0);
        boolean var14 = var8.a();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 3]
        }
        return;
        var8.n0();
        String var20 = "Not local file location in FTP!".e();
        j var21 = var8.A(var20);
        Object var22 = this.u.put("Not local file location in FTP!", var8);
        Object var23 = this.v.put("Not local file location in FTP!", var21);
        Object var24 = this.x.put("Not local file location in FTP!", p1);
        boolean var25 = this.w.add("Not local file location in FTP!");
        return;
        var8.k0(0);
        return;
    }

    private boolean c(String p0, String p1) {
        boolean var1 = TextUtils.isEmpty(this.n);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        boolean var5 = this.n.equals(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var10 = TextUtils.isEmpty(this.m);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 11]
        }
        boolean var14 = this.m.equals(p1);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private void d() {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 13]
        }
        this.h.close();
        this.h.printStackTrace();
        this.h = 0;
        return;
    }

    private void f(Socket p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 23]
        }
        boolean var4 = p0.isClosed();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 17]
        }
        OutputStream var8 = p0.getOutputStream();
        var8.close();
        p0.close();
        return;
        p0.printStackTrace();
        return;
    }

    private String g(j p0, boolean p1, boolean p2) {
        String var1 = p0.s();
        boolean var2 = var1.contains("*");
        if (var2 != null && var2 != 0) {
            // jump to target [offset 125]
        }
        String var6 = p0.s();
        boolean var7 = var6.contains(File.separator);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 113]
        }
        StringBuilder var11 = new StringBuilder();
        String var12 = this.q(p0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        this.a(var11, 0, p0, var12);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 82]
        }
        boolean var20 = p0.isDirectory();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 8]
        }
        StringBuilder var24 = var11.append("drwxr-xr-x 1 owner group");
        StringBuilder var25 = var11.append("-rw-r--r-- 1 owner group");
        long var26 = p0.i();
        Long var27 = Long.valueOf(var26, r4);
        new Object[1][0] = var27;
        String var29 = String.format(Locale.US, "%13d", new Object[1]);
        StringBuilder var30 = var11.append(var29);
        long var31 = System.currentTimeMillis();
        long var32 = p0.j();
        if (r4 <= 0) {
            // jump to target [offset 5]
        }
        long var36 = p0.j();
        Date var37 = new Date(var36, new Object[1]);
        String var38 = this.q.format(var37);
        StringBuilder var39 = var11.append(var38);
        StringBuilder var40 = var11.append(var12);
        StringBuilder var41 = var11.append("\r\n");
        String var42 = var11.toString();
        return var42;
        return 0;
    }

    private static X509Certificate h(String p0, KeyPair p1) {
        long var1 = System.currentTimeMillis();
        Date var2 = new Date(86400000L, r3);
        Date var3 = new Date(var1, r1);
        c var4 = new c("CN=Cx File Explorer FTPS Server");
        SecureRandom var5 = new SecureRandom();
        BigInteger var6 = new BigInteger(160, var5);
        PublicKey var7 = p1.getPublic();
        d var8 = new d(var4, var6, var2, var3, var4, var7);
        b var9 = new b(0);
        c var10 = var8.a(e.s0, 1, var9);
        k var11 = new k(160);
        c var12 = var8.a(e.o0, 1, var11);
        d var13 = new d(j.Z);
        c var14 = var8.a(e.G0, 0, var13);
        i var15 = a.k(p0);
        c var16 = var8.a(e.q0, 0, var15);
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
        KeyPair var3 = var1.generateKeyPair();
        X509Certificate var4 = a.h(p0, var3);
        String var5 = KeyStore.getDefaultType();
        KeyStore var6 = KeyStore.getInstance(var5);
        var6.load(0, 0);
        PrivateKey var8 = var3.getPrivate();
        new Certificate[1][0] = var4;
        var6.setKeyEntry("ftp_server", var8, new char[11], new Certificate[1]);
        return var6;
    }

    private static SSLContext j(Context p0, String p1) {
        KeyStore var1 = a.x(p0, p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 9]
        }
        KeyStore var5 = a.i(p1);
        a.G(p0, p1, var5);
        String var7 = KeyManagerFactory.getDefaultAlgorithm();
        KeyManagerFactory var8 = KeyManagerFactory.getInstance(var7);
        var8.init(var5, new char[11]);
        SSLContext var10 = SSLContext.getInstance("TLSv1.2");
        KeyManager[] var11 = var8.getKeyManagers();
        SecureRandom var12 = new SecureRandom();
        var10.init(var11, 0, var12);
        return var10;
    }

    private static i k(String p0) {
        ArrayList var1 = new ArrayList();
        boolean var2 = TextUtils.isEmpty(p0);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 19]
        }
        boolean var6 = "127.0.0.1".equals(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 11]
        }
        h var10 = new h(7, p0);
        boolean var11 = var1.add(var10);
        int var12 = var1.size();
        Object[] var13 = var1.toArray(new h[var12]);
        i var14 = new i(var13);
        return var14;
    }

    private String l(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 39]
        }
        boolean var5 = this.v(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        return "/";
        boolean var10 = "/".endsWith(File.separator);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 8]
        }
        String var14 = d.p(1, 0, "/");
        boolean var15 = var14.startsWith(File.separator);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        return var14;
        String var20 = h1.R(this.f, var14);
        return var20;
        g.l("Paramater is empty");
        return 0;
    }

    private j o(String p0) {
        boolean var1 = this.v(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return this.d;
        Set var6 = this.x.entrySet();
        Iterator var7 = var6.iterator();
        boolean var8 = var7.hasNext();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 114]
        }
        Object var12 = var7.next();
        Object var13 = var12.getKey();
        Object var14 = var12.getValue();
        Object var15 = this.v.get(var13);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 42]
        }
        StringBuilder var19 = new StringBuilder(":");
        j var20 = j.G();
        String var21 = var20.U();
        StringBuilder var22 = var19.append(var21);
        StringBuilder var23 = var19.append(":");
        j var24 = j.G();
        boolean var25 = var24.t0();
        StringBuilder var26 = var19.append(var25);
        String var27 = var19.toString();
        b.g(var27);
        boolean var29 = h1.J(var25, var27);
        if (var29 != null && var29 != 0) {
            // jump to target [offset 8]
        }
        boolean var33 = h1.H(var25, var27);
        if (var33 == null || var33 == 0) {
            // jump to target [offset -84]
        }
        String var37 = var15.v();
        boolean var38 = "/".equals(var37);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 17]
        }
        String var42 = var27.replaceFirst(var25, "");
        boolean var43 = TextUtils.isEmpty(var42);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 3]
        }
        String var47 = var27.replaceFirst(var43, var42);
        if (0 == null || 0 == 0) {
            // jump to target [offset 41]
        }
        Object var51 = this.u.get(0);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 7]
        }
        j var55 = var51.A(0);
        return var55;
        String var57 = 0.k();
        StringBuilder var58 = new StringBuilder("No file operator available : ");
        StringBuilder var59 = var58.append(var57);
        String var60 = var58.toString();
        j var61 = new j(var60);
        throw var61;
        String var63 = e.a("File not exist : ", var61);
        t var64 = new t(var63);
        throw var64;
    }

    private k p(j p0) {
        o0 var1 = p0.I();
        Object var2 = this.u.get(var1);
        return var2;
    }

    private String q(j p0) {
        boolean var1 = h1.F(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 31]
        }
        o0 var5 = p0.I();
        Object var6 = this.x.get(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        String var10 = h1.h(var6);
        return var10;
        b.g("root path is not available");
        String var13 = var10.s();
        return var13;
        String var15 = var13.s();
        return var15;
    }

    private String r() {
        InetAddress var1 = this.b.getLocalAddress();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        String var5 = var1.getHostAddress();
        String var6 = a.A(var5);
        return var6;
        return "127.0.0.1";
    }

    private static SSLContext s(Context p0, String p1) {
        String var1 = a.A(p1);
        Object var2 = a.G.get(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return var2;
        Object var7 = a.G.get(var1);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 19]
        }
        SSLContext var11 = a.j(p0, var1);
        Object var12 = a.G.put(var1, var11);
        p0.printStackTrace();
        return 0;
        return var11;
        throw 0;
    }

    private boolean u(j p0) {
        o0 var1 = p0.I();
        if (var1 != o0.h) {
            // jump to target [offset 4]
        }
        boolean var5 = p0.c();
        boolean var6 = p0.isDirectory();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 11]
        }
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        boolean var13 = this.w(p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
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
        if (var4 != null && var4 != 0) {
            // jump to target [offset 17]
        }
        String var8 = p0.v();
        boolean var9 = "/".equals(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static KeyStore x(Context p0, String p1) {
        String var1 = e.c(p0, p1);
        boolean var2 = TextUtils.isEmpty(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        byte[] var7 = Base64.decode(var1, 2);
        String var8 = KeyStore.getDefaultType();
        KeyStore var9 = KeyStore.getInstance(var8);
        ByteArrayInputStream var10 = new ByteArrayInputStream(var7);
        var9.load(var10, new char[11]);
        boolean var12 = var9.containsAlias("ftp_server");
        if (var12 != null && var12 != 0) {
            // jump to target [offset 8]
        }
        e.e(p0, p1);
        return 0;
        return var9;
        var12.printStackTrace();
        e.e(p0, p1);
        return 0;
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
        if (var1 == null || var1 == 0) {
            // jump to target [offset 2882]
        }
        if (r14 != null && r14 != 0) {
            // jump to target [offset 4]
        }
        String var8 = "FTP INPUT : ".concat(p0);
        a.E.fine(var8);
        String var10 = var1[0].trim();
        String var11 = var10.toUpperCase();
        if (2 <= 1) {
            // jump to target [offset 10]
        }
        String var15 = var1[1].trim();
        if (this.k != null && this.k != 0) {
            // jump to target [offset 20]
        }
        boolean var19 = this.z(var11);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 14]
        }
        this.O("530 Login incorrect\r\n");
        this.A = 0L;
        return;
        boolean var26 = "NOOP".equals(var11);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 11]
        }
        this.O("200 NOOP OK\r\n");
        boolean var31 = "AUTH".equals(var11);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 6]
        }
        this.D("", 0L);
        boolean var36 = "PBSZ".equals(var11);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 16]
        }
        if (this.B == null || this.B == 0) {
            // jump to target [offset 8]
        }
        this.O("200 PBSZ=0\r\n");
        this.O("503 TLS is required\r\n");
        boolean var45 = "PROT".equals(var11);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 60]
        }
        if (this.B != null && this.B != 0) {
            // jump to target [offset 6]
        }
        this.O("503 TLS is required\r\n");
        String var53 = "".toUpperCase(Locale.US);
        boolean var54 = "P".equals(var53);
        if (var54 == null || var54 == 0) {
            // jump to target [offset 11]
        }
        this.C = 1;
        this.O("200 Protection set to Private\r\n");
        String var60 = "".toUpperCase(Locale.US);
        boolean var61 = "C".equals(var60);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 11]
        }
        this.C = 0;
        this.O("200 Protection set to Clear\r\n");
        this.O("536 Unsupported PROT level\r\n");
        boolean var68 = "OPTS".equals(var11);
        if (var68 == null || var68 == 0) {
            // jump to target [offset 73]
        }
        String var72 = "".toUpperCase();
        boolean var73 = "UTF8 ON".equals(var72);
        if (var73 != null && var73 != 0) {
            // jump to target [offset 54]
        }
        String var77 = "".toUpperCase();
        boolean var78 = "UTF-8 ON".equals(var77);
        if (var78 == null || var78 == 0) {
            // jump to target [offset 3]
        }
        boolean var82 = "".startsWith("MLST");
        if (var82 == null || var82 == 0) {
            // jump to target [offset 7]
        }
        this.O("501 Unsupported Options\r\n");
        b var87 = c.h();
        b var88 = var87.f();
        b var89 = var88.c("UNSUPPORTED FTP OPTIONS");
        b var90 = var89.g("536 Unsupported PROT level\r\n");
        var90.h();
        this.O("501 Unsupported Options\r\n");
        this.O("200 UTF8 OK\r\n");
        boolean var94 = "USER".equals(var11);
        if (var94 == null || var94 == 0) {
            // jump to target [offset 20]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 7]
        }
        this.O("230 Access granted\r\n");
        this.l = "";
        this.O("331 Password required\r\n");
        boolean var104 = "PASS".equals(var11);
        if (var104 == null || var104 == 0) {
            // jump to target [offset 35]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 9]
        }
        this.O("530 Maximum number of login attempts exceeded\r\n");
        boolean var112 = this.c(this.l, "");
        if (var112 == null || var112 == 0) {
            // jump to target [offset 10]
        }
        this.O("230 Access granted\r\n");
        this.k = 1;
        0L.b = 1;
        this.O("530 Login incorrect\r\n");
        boolean var120 = "SYST".equals(var11);
        // ... (1238 additional opcodes)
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
        this.c.printStackTrace();
        return;
    }

    public void e() {
        this.d();
        Collection var2 = this.u.values();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 29]
        }
        Object var8 = var3.next();
        boolean var9 = t.b2();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 12]
        }
        boolean var13 = var8.Y();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 6]
        }
        var8.n(0);
        var8.k0(1);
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
        k var6 = z.e(o0.h);
        i var7 = var6.u();
        File var8 = new File("/");
        t var9 = new t(var7, var8, o0.h, 1, 0, 1, 0, 0L, r11, 0L, r13);
        this.d = var9;
        this.M(var9, "/");
        j var12 = j.G();
        boolean var13 = var12.t0();
        this.y = var13;
        if (var13 == null || var13 == 0) {
            // jump to target [offset 7]
        }
        this.b(o0.f, "/sdcard");
        if (this.z == null || this.z == 0) {
            // jump to target [offset 15]
        }
        boolean var22 = j.C(this.a);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 7]
        }
        this.b(o0.h, "/system");
        j var27 = j.G();
        List var28 = var27.B();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 49]
        }
        Iterator var32 = var28.iterator();
        boolean var33 = var32.hasNext();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 38]
        }
        Object var37 = var32.next();
        i var38 = var37.d();
        boolean var39 = i.d0(var38);
        if (var39 != null && var39 != 0) {
            // jump to target [offset 3]
        }
        StringBuilder var43 = new StringBuilder("/sdcard");
        StringBuilder var44 = var43.append(2);
        String var45 = var43.toString();
        this.b(var37, var45);
        j var47 = j.G();
        List var48 = var47.C();
        HashSet var49 = new HashSet();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 71]
        }
        Iterator var53 = var48.iterator();
        boolean var54 = var53.hasNext();
        if (var54 == null || var54 == 0) {
            // jump to target [offset 61]
        }
        Object var58 = var53.next();
        i var59 = var58.d();
        boolean var60 = i.R(var59);
        if (var60 != null && var60 != 0) {
            // jump to target [offset 3]
        }
        String var64 = var58.f(this.a);
        boolean var65 = var49.contains(var64);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 19]
        }
        StringBuilder var69 = g.k(var64, " ");
        StringBuilder var70 = var69.append(2);
        String var71 = var69.toString();
        String var72 = e.a("/", var71);
        this.b(var58, var72);
        boolean var74 = var49.add(var71);
        return;
    }
}
