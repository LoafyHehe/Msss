// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.d6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public final class d6 implements Runnable {

    public final byte[] X;
    public final b6 Y;
    public final String Z;
    public final Map n0;
    public final e6 o0;
    public final URL q;

    public d6(e6 p0, String p1, URL p2, byte[] p3, HashMap p4, b6 p5) {
        super();
        Object var1 = Objects.requireNonNull(p0);
        this.o0 = p0;
        k.d(p1);
        this.q = p2;
        this.X = p3;
        this.Y = p5;
        this.Z = p1;
        this.n0 = p4;
        return;
    }

    public final void a(int p0, IOException p1, byte[] p2, Map p3) {
        d3.m(this.o0.q.p0);
        c6 var1 = new c6(this, p0, p1, p2, p3);
        this.o0.q.p0.r(var1);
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
                        ByteArrayOutputStream var10 = new ByteArrayOutputStream();
                        GZIPOutputStream var11 = new GZIPOutputStream(var10);
                        var11.write(this.X);
                        var11.close();
                        var10.close();
                        byte[] var12 = var10.toByteArray();
                        d3.m(this.o0.q.o0);
                        Integer var13 = Integer.valueOf(var12.length);
                        this.o0.q.o0.w0.b(var13, "Uploading data. size");
                        var1.setDoOutput(true);
                        var1.addRequestProperty("Content-Encoding", "gzip");
                        var1.setFixedLengthStreamingMode(var12.length);
                        var1.connect();
                        OutputStream var14 = var1.getOutputStream();
                        var14.write(var12);
                        var14.close();
                        d3.m(this.o0.q.o0);
                        this.o0.q.o0.o0.b(var17, "Failed to gzip post request content");
                        throw var17;
                    }
                    int var18 = var1.getResponseCode();
                    Map var19 = var1.getHeaderFields();
                    ByteArrayOutputStream var20 = new ByteArrayOutputStream();
                    InputStream var21 = var1.getInputStream();
                    int var22 = var21.read(new byte[1024]);
                    if (var22 > 0) {
                        var20.write(new byte[1024], 0, var22);
                        continue;
                    } else {
                        byte[] var24 = var20.toByteArray();
                        var21.close();
                        var1.disconnect();
                        this.a(var18, null, var24, var19);
                        return;
                    }
                    if (var21 != null) {
                        var21.close();
                    }
                    throw var23;
                    continue;
                }
            }
            continue;
        } else {
            IOException var32 = new IOException("Failed to obtain HTTP connection");
            throw var32;
            if (0 != 0) {
                0.close();
                d3.m(this.o0.q.o0);
                v1 var34 = w1.m(this.Z);
                this.o0.q.o0.o0.c("Error closing HTTP compressed POST connection output stream. appId", var34, var33);
            }
            if (0 != 0) {
                0.disconnect();
            }
            this.a(0, null, null, null);
            throw var30;
        }
        if (0 != 0) {
            0.close();
            d3.m(this.o0.q.o0);
            v1 var36 = w1.m(this.Z);
            this.o0.q.o0.o0.c("Error closing HTTP compressed POST connection output stream. appId", var36, var35);
        }
        if (0 != 0) {
            0.disconnect();
        }
        this.a(0, var31, null, null);
        return;
    }
}
