// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.l$j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.ts.r;
import java.net.Socket;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;

class l$j extends r implements l$h {

    int A0;
    Object B0;
    Object C0;
    int D0;
    private int w0;
    String x0;
    boolean y0;
    int z0;

    public l$j(boolean p0, int p1) {
        super(p0);
        this.D0 = p1;
        return;
    }

    public l$j(boolean p0, SSLContext p1, int p2) {
        super(p0, p1);
        this.D0 = p2;
        this.V1(p1);
        return;
    }

    private boolean U1(Socket p0) {
        if (Build$VERSION.SDK_INT <= 28) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        SSLSession var1 = p0.getSession();
        Class var2 = var1.getClass();
        String var3 = var2.getName();
        boolean var4 = "com.android.org.conscrypt.Java8ExtendedSSLSession".equals(var3);
        if (var4) {
            return false;
        }
        boolean var5 = "com.google.android.gms.org.conscrypt.Java8ExtendedSSLSession".equals(var3);
        if (var5) {
            return true;
        }
        b.e("new session class detected");
        boolean var6 = var3.contains("gms");
        if (var6) {
            return true;
        }
        return false;
    }

    private void V1(SSLContext p0) {
        SSLSocketFactory var1 = p0.getSocketFactory();
        Socket var2 = var1.createSocket();
        boolean var3 = this.U1(var2);
        if (var3) {
            this.w0 = 1;
        } else {
            this.w0 = 2;
        }
        var2.close();
        return;
    }

    private boolean W1(SSLSocket p0) {
        if (this.b == null) {
            return false;
        }
        SSLSession var1 = this.b.getSession();
        boolean var2 = var1.isValid();
        if (!var2) {
            return false;
        }
        SSLSessionContext var3 = var1.getSessionContext();
        Class var4 = var3.getClass();
        Field var5 = var4.getDeclaredField("sessionsByHostAndPort");
        var5.setAccessible(true);
        Object var6 = var5.get(var3);
        int var7 = var1.getPeerPort();
        Set var8 = var6.keySet();
        int var9 = var8.size();
        if (var9 == 0) {
            Logger var10 = l.p0();
            var10.severe("invalid SSL session 1");
            return false;
        } else {
            Object[] var13 = var8.toArray();
            Class var14 = var13[0].getClass();
            Field var15 = var14.getDeclaredField("port");
            var15.setAccessible(true);
            int var16 = var8.size();
            if (0 < var16) {
                Object[] var17 = var8.toArray();
                Object var18 = var15.get(var17[0]);
                int var19 = var18.intValue();
                if (var19 != var7) {
                    continue;
                }
            }
            int var20 = var8.size();
            if (0 < var20) {
                Object[] var21 = var8.toArray();
                Class var22 = var21[0].getClass();
                new Class[2][0] = String.class;
                new Class[2][1] = Integer.TYPE;
                Constructor var23 = var22.getDeclaredConstructor(new Class[2]);
                var23.setAccessible(true);
                InetAddress var24 = p0.getInetAddress();
                String var25 = var24.getHostName();
                int var26 = p0.getPort();
                Integer var27 = Integer.valueOf(var26);
                new Object[2][0] = var25;
                new Object[2][1] = var27;
                Object var28 = var23.newInstance(new Object[2]);
                InetAddress var29 = p0.getInetAddress();
                String var30 = var29.getHostAddress();
                int var31 = p0.getPort();
                Integer var32 = Integer.valueOf(var31);
                new Object[2][0] = var30;
                new Object[2][1] = var32;
                Object var33 = var23.newInstance(new Object[2]);
                Object var34 = var6.get(var21[0]);
                if ((var34 instanceof ArrayList)) {
                    this.C0 = var21[0];
                    ArrayList var35 = new ArrayList(var34);
                    this.B0 = var35;
                }
                Class var36 = var6.getClass();
                new Class[2][0] = Object.class;
                new Class[2][1] = Object.class;
                Method var37 = var36.getDeclaredMethod("put", new Class[2]);
                var37.setAccessible(true);
                new Object[2][0] = var28;
                new Object[2][1] = var34;
                Object var38 = var37.invoke(var6, new Object[2]);
                new Object[2][0] = var33;
                new Object[2][1] = var34;
                Object var39 = var37.invoke(var6, new Object[2]);
                return true;
            }
            if (this.B0 != null) {
                if (this.C0 != null) {
                    Class var40 = this.C0.getClass();
                    new Class[2][0] = String.class;
                    new Class[2][1] = Integer.TYPE;
                    Constructor var41 = var40.getDeclaredConstructor(new Class[2]);
                    var41.setAccessible(true);
                    InetAddress var42 = p0.getInetAddress();
                    String var43 = var42.getHostName();
                    int var44 = p0.getPort();
                    Integer var45 = Integer.valueOf(var44);
                    new Object[2][0] = var43;
                    new Object[2][1] = var45;
                    Object var46 = var41.newInstance(new Object[2]);
                    InetAddress var47 = p0.getInetAddress();
                    String var48 = var47.getHostAddress();
                    int var49 = p0.getPort();
                    Integer var50 = Integer.valueOf(var49);
                    new Object[2][0] = var48;
                    new Object[2][1] = var50;
                    Object var51 = var41.newInstance(new Object[2]);
                    Class var52 = var6.getClass();
                    new Class[2][0] = Object.class;
                    new Class[2][1] = Object.class;
                    Method var53 = var52.getDeclaredMethod("put", new Class[2]);
                    var53.setAccessible(true);
                    new Object[2][0] = var46;
                    new Object[2][1] = this.B0;
                    Object var54 = var53.invoke(var6, new Object[2]);
                    new Object[2][0] = var51;
                    new Object[2][1] = this.B0;
                    Object var55 = var53.invoke(var6, new Object[2]);
                    return true;
                }
            }
            Logger var56 = l.p0();
            var56.severe("invalid SSL session 2");
            return false;
            var11.printStackTrace();
            Logger var57 = l.p0();
            var57.severe("Session reuse : unknown exception");
            var11.printStackTrace();
            return false;
        }
        var12.printStackTrace();
        Logger var58 = l.p0();
        StringBuilder var59 = new StringBuilder("This device is not supported!!!! : api ");
        var59.append(Build$VERSION.SDK_INT);
        String var60 = var59.toString();
        var58.severe(var60);
        return false;
    }

    private boolean X1() {
        if (this.w0 == 2) {
            return true;
        }
        return false;
    }

    private boolean Y1() {
        if (this.w0 == 1) {
            return true;
        }
        return false;
    }

    public void F1(Socket p0) {
        if (p0 == null) {
        } else {
            if ((p0 instanceof SSLSocket)) {
                boolean var1 = this.Y1();
                if (var1) {
                    boolean var2 = this.W1(p0);
                }
            }
            int var3 = p0.getSendBufferSize();
            if (var3 > 1048576) {
                p0.setSendBufferSize(524288);
            }
            if (this.y0) {
                if (this.z0 > 0) {
                    p0.setSoLinger(true, this.z0);
                }
            }
        }
        return;
    }

    public Socket J1() {
        boolean var1 = this.X1();
        if (var1) {
            Socket var2 = new Socket();
            j var3 = new j(var2);
            return var3;
        }
        Socket var4 = super.J1();
        return var4;
    }

    public void K1() {
        int var1 = this.R();
        if (var1 == 220) {
            String var2 = this.S();
            this.x0 = var2;
        }
        super.K1();
        return;
    }

    public String Q0() {
        if (this.c != null) {
            return this.c;
        }
        String var1 = super.Q0();
        return var1;
    }

    public Socket R1(String p0, String p1) {
        Socket var1 = super.R1(p0, p1);
        boolean var2 = this.X1();
        if (var2) {
            if ((var1 instanceof j)) {
                SSLContext var3 = this.O1();
                if (var3 != null) {
                    SSLContext var4 = this.O1();
                    SSLSocketFactory var5 = var4.getSocketFactory();
                    Socket var6 = var5.createSocket(var1, this.c, this.D0, true);
                    i var7 = new i(var6, var1);
                    var7.a(this.D0);
                    return var7;
                }
            }
        }
        return var1;
    }

    public void a(int p0) {
        this.y0 = true;
        this.z0 = p0;
        return;
    }

    public void b(int p0) {
        this.A0 = p0;
        return;
    }

    public int c() {
        return this.A0;
    }

    public String e() {
        return this.x0;
    }

    public boolean f() {
        this.E();
        return true;
    }

    public void g() {
        boolean var1 = this.Z0("UTF8");
        if (!var1) {
            boolean var2 = this.Z0("UTF-8");
            if (var2) {
            } else {
                return;
            }
        }
        this.m0("UTF-8");
        InputStream var3 = this.b.getInputStream();
        String var4 = this.O();
        InputStreamReader var5 = new InputStreamReader(var3, var4);
        a var6 = new a(var5);
        this.x = var6;
        OutputStream var7 = this.b.getOutputStream();
        String var8 = this.O();
        OutputStreamWriter var9 = new OutputStreamWriter(var7, var8);
        BufferedWriter var10 = new BufferedWriter(var9);
        this.y = var10;
        return;
    }

    public Socket v0(String p0, String p1) {
        Socket var1 = super.v0(p0, p1);
        boolean var2 = this.X1();
        if (var2) {
            if ((var1 instanceof i)) {
                var1.a(0);
            }
        }
        return var1;
    }
}
