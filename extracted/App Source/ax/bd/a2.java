// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.a2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.net.URL;
import java.util.Map;

public final class a2 implements Runnable {

    public final byte[] X;
    public final y1 Y;
    public final String Z;
    public final Map n0;
    public final b2 o0;
    public final URL q;

    public a2(b2 p0, String p1, URL p2, byte[] p3, Map p4, y1 p5) {
        super();
        Object var1 = Objects.requireNonNull(p0);
        this.o0 = p0;
        k.d(p1);
        k.g(p2);
        this.q = p2;
        this.X = p3;
        this.Y = p5;
        this.Z = p1;
        this.n0 = p4;
        return;
    }

    public final void run() {
        d3.m(this.o0.q.p0);
        this.o0.q.p0.m();
        URLConnection var1 = this.q.openConnection();
        if ((var1 instanceof HttpURLConnection)) {
            var1.setDefaultUseCaches(false);
            var1.setConnectTimeout(60000);
            var1.setReadTimeout(61000);
            var1.setInstanceFollowRedirects(false);
            var1.setDoInput(true);
            if (this.n0 != null) {
                Set var2 = this.n0.entrySet();
                Iterator var3 = var2.iterator();
                boolean var4 = var3.hasNext();
                if (var4) {
                    Object var5 = var3.next();
                    Object var6 = var5.getKey();
                    Object var7 = var5.getValue();
                    var1.addRequestProperty(var6, var7);
                    continue;
                } else {
                    if (this.X != null) {
                        b9.T(this.o0.X.p0);
                        byte[] var10 = this.o0.X.p0.P(this.X);
                        d3.m(this.o0.q.o0);
                        Integer var11 = Integer.valueOf(var10.length);
                        this.o0.q.o0.w0.b(var11, "Uploading data. size");
                        var1.setDoOutput(true);
                        var1.addRequestProperty("Content-Encoding", "gzip");
                        var1.setFixedLengthStreamingMode(var10.length);
                        var1.connect();
                        OutputStream var12 = var1.getOutputStream();
                        var12.write(var10);
                        var12.close();
                    }
                    int var15 = var1.getResponseCode();
                    Map var16 = var1.getHeaderFields();
                    ByteArrayOutputStream var17 = new ByteArrayOutputStream();
                    InputStream var18 = var1.getInputStream();
                    int var19 = var18.read(new byte[1024]);
                    if (var19 > 0) {
                        var17.write(new byte[1024], 0, var19);
                        continue;
                    } else {
                        byte[] var21 = var17.toByteArray();
                        var18.close();
                        var1.disconnect();
                        d3.m(this.o0.q.p0);
                        z1 var22 = new z1(this.Z, this.Y, var15, null, var21, var16);
                        this.o0.q.p0.r(var22);
                        return;
                    }
                    if (var18 != null) {
                        var18.close();
                    }
                    throw var20;
                    continue;
                    continue;
                    continue;
                    continue;
                }
            }
            continue;
        } else {
            IOException var32 = new IOException("Failed to obtain HTTP connection");
            throw var32;
            continue;
            if (this.Z != null) {
                this.Z.close();
                d3.m(this.o0.q.o0);
                v1 var36 = w1.m(this.Z);
                this.o0.q.o0.o0.c("Error closing HTTP compressed POST connection output stream. appId", var36, var35);
            }
            if (var1 != null) {
                var1.disconnect();
            }
            d3.m(this.o0.q.p0);
            z1 var37 = new z1(this.Z, this.Y, 0, null, null, null);
            this.o0.q.p0.r(var37);
            throw var13;
        }
        continue;
        if (this.Z != null) {
            this.Z.close();
            d3.m(this.o0.q.o0);
            v1 var39 = w1.m(this.Z);
            this.o0.q.o0.o0.c("Error closing HTTP compressed POST connection output stream. appId", var39, var38);
        }
        if (var1 != null) {
            var1.disconnect();
        }
        d3.m(this.o0.q.p0);
        z1 var40 = new z1(this.Z, this.Y, 0, var14, null, null);
        continue;
    }
}
