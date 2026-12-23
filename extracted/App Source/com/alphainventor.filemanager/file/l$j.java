// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (Build$VERSION.SDK_INT > 28) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        SSLSession var9 = p0.getSession();
        Class var10 = var9.getClass();
        String var11 = var10.getName();
        boolean var12 = "com.android.org.conscrypt.Java8ExtendedSSLSession".equals(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var17 = "com.google.android.gms.org.conscrypt.Java8ExtendedSSLSession".equals(var11);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        b.e("new session class detected");
        boolean var23 = var11.contains("gms");
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private void V1(SSLContext p0) {
        SSLSocketFactory var1 = p0.getSocketFactory();
        Socket var2 = var1.createSocket();
        boolean var3 = this.U1(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 6]
        }
        this.w0 = 1;
        this.w0 = 2;
        var2.close();
        return;
    }

    private boolean W1(SSLSocket p0) {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 3]
        }
        return 0;
        SSLSession var5 = this.b.getSession();
        boolean var6 = var5.isValid();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        SSLSessionContext var11 = var5.getSessionContext();
        Class var12 = var11.getClass();
        Field var13 = var12.getDeclaredField("sessionsByHostAndPort");
        var13.setAccessible(1);
        Object var15 = var13.get(var11);
        int var16 = var5.getPeerPort();
        Set var17 = var15.keySet();
        int var18 = var17.size();
        if (var18 != null && var18 != 0) {
            // jump to target [offset 18]
        }
        Logger var22 = l.p0();
        var22.severe("invalid SSL session 1");
        return 0;
        Object[] var25 = var17.toArray();
        Class var26 = var25[0].getClass();
        Field var27 = var26.getDeclaredField("port");
        var27.setAccessible(1);
        int var29 = var17.size();
        if (0 >= var29) {
            // jump to target [offset 23]
        }
        Object[] var33 = var17.toArray();
        Object var34 = var27.get(var33[0]);
        int var35 = var34.intValue();
        if (var35 == "invalid SSL session 1") {
            // jump to target [offset 5]
        }
        int var39 = var17.size();
        if (0 >= var39) {
            // jump to target [offset 136]
        }
        Object[] var43 = var17.toArray();
        Class var44 = var43[0].getClass();
        new Class[2][0] = String.class;
        new Class[2][1] = Integer.TYPE;
        Constructor var47 = var44.getDeclaredConstructor(new Class[2]);
        var47.setAccessible(1);
        InetAddress var49 = var22.getInetAddress();
        String var50 = var49.getHostName();
        int var51 = var22.getPort();
        Integer var52 = Integer.valueOf(var51);
        new Object[2][0] = var50;
        new Object[2][1] = var52;
        Object var55 = var47.newInstance(new Object[2]);
        InetAddress var56 = var22.getInetAddress();
        String var57 = var56.getHostAddress();
        int var58 = var22.getPort();
        Integer var59 = Integer.valueOf(var58);
        new Object[2][0] = var57;
        new Object[2][1] = var59;
        Object var62 = var47.newInstance(new Object[2]);
        Object var63 = var15.get(var43[0]);
        if ((var63 instanceof ArrayList) == null || (var63 instanceof ArrayList) == 0) {
            // jump to target [offset 14]
        }
        this.C0 = var43[0];
        ArrayList var68 = new ArrayList(var63);
        this.B0 = var68;
        Class var70 = var15.getClass();
        new Class[2][0] = Object.class;
        new Class[2][1] = Object.class;
        Method var73 = var70.getDeclaredMethod("put", new Class[2]);
        var73.setAccessible(1);
        new Object[2][0] = var55;
        new Object[2][1] = var63;
        Object var77 = var73.invoke(var15, new Object[2]);
        new Object[2][0] = var62;
        new Object[2][1] = var63;
        Object var80 = var73.invoke(var15, new Object[2]);
        return 1;
        if (this.B0 == null || this.B0 == 0) {
            // jump to target [offset 115]
        }
        if (this.C0 == null || this.C0 == 0) {
            // jump to target [offset 111]
        }
        Class var88 = this.C0.getClass();
        new Class[new Object[2]][0] = new Object[2];
        new Class[new Object[2]][1] = new Class[2];
        Constructor var91 = var88.getDeclaredConstructor(new Class[new Object[2]]);
        var91.setAccessible(1);
        InetAddress var93 = var62.getInetAddress();
        String var94 = var93.getHostName();
        int var95 = var62.getPort();
        Integer var96 = Integer.valueOf(var95);
        new Object[new Object[2]][0] = var94;
        new Object[new Object[2]][1] = var96;
        Object var99 = var91.newInstance(new Object[new Object[2]]);
        InetAddress var100 = var62.getInetAddress();
        String var101 = var100.getHostAddress();
        int var102 = var62.getPort();
        Integer var103 = Integer.valueOf(var102);
        new Object[new Object[2]][0] = var101;
        new Object[new Object[2]][1] = var103;
        Object var106 = var91.newInstance(new Object[new Object[2]]);
        Class var107 = var15.getClass();
        new Class[new Object[2]][0] = new Object[2];
        new Class[new Object[2]][1] = new Object[2];
        Method var110 = var107.getDeclaredMethod("put", new Class[new Object[2]]);
        var110.setAccessible(1);
        new Object[new Object[2]][0] = var99;
        new Object[new Object[2]][1] = this.B0;
        Object var114 = var110.invoke(var15, new Object[new Object[2]]);
        new Object[new Object[2]][0] = var106;
        new Object[new Object[2]][1] = this.B0;
        Object var117 = var110.invoke(var15, new Object[new Object[2]]);
        return 1;
        Logger var119 = l.p0();
        var119.severe("invalid SSL session 2");
        // ... (20 additional opcodes)
    }

    private boolean X1() {
        if (this.w0 != 2) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean Y1() {
        if (this.w0 != 1) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public void F1(Socket p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        if ((p0 instanceof SSLSocket) == null || (p0 instanceof SSLSocket) == 0) {
            // jump to target [offset 14]
        }
        boolean var7 = this.Y1();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 8]
        }
        boolean var11 = this.W1(p0);
        int var12 = p0.getSendBufferSize();
        if (var12 <= 1048576) {
            // jump to target [offset 7]
        }
        p0.setSendBufferSize(524288);
        if (this.y0 == null || this.y0 == 0) {
            // jump to target [offset 10]
        }
        if (this.z0 <= 0) {
            // jump to target [offset 6]
        }
        p0.setSoLinger(1, this.z0);
        return;
    }

    public Socket J1() {
        boolean var1 = this.X1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        Socket var5 = new Socket();
        j var6 = new j(var5);
        return var6;
        Socket var8 = super.J1();
        return var8;
    }

    public void K1() {
        int var1 = this.R();
        if (var1 != 220) {
            // jump to target [offset 8]
        }
        String var5 = this.S();
        this.x0 = var5;
        super.K1();
        return;
    }

    public String Q0() {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 3]
        }
        return this.c;
        String var5 = super.Q0();
        return var5;
    }

    public Socket R1(String p0, String p1) {
        Socket var1 = super.R1(p0, p1);
        boolean var2 = this.X1();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 42]
        }
        if ((var1 instanceof j) == null || (var1 instanceof j) == 0) {
            // jump to target [offset 38]
        }
        SSLContext var9 = this.O1();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 32]
        }
        SSLContext var13 = this.O1();
        SSLSocketFactory var14 = var13.getSocketFactory();
        Socket var15 = var14.createSocket(var1, this.c, this.D0, 1);
        i var16 = new i(var15, var1);
        var16.a(this.D0);
        return var16;
        return this.D0;
    }

    public void a(int p0) {
        this.y0 = 1;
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
        return 1;
    }

    public void g() {
        boolean var1 = this.Z0("UTF8");
        if (var1 != null && var1 != 0) {
            // jump to target [offset 10]
        }
        boolean var5 = this.Z0("UTF-8");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.m0("UTF-8");
        InputStream var11 = this.b.getInputStream();
        String var12 = this.O();
        InputStreamReader var13 = new InputStreamReader(var11, var12);
        a var14 = new a(var13);
        this.x = var14;
        OutputStream var16 = this.b.getOutputStream();
        String var17 = this.O();
        OutputStreamWriter var18 = new OutputStreamWriter(var16, var17);
        BufferedWriter var19 = new BufferedWriter(var18);
        this.y = var19;
        return;
    }

    public Socket v0(String p0, String p1) {
        Socket var1 = super.v0(p0, p1);
        boolean var2 = this.X1();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 13]
        }
        if ((var1 instanceof i) == null || (var1 instanceof i) == 0) {
            // jump to target [offset 9]
        }
        var1.a(0);
        return var1;
    }
}
