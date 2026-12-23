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
        new Object();
        Object var2 = Objects.requireNonNull(p0);
        new Object().o0 = p0;
        k.d(p1);
        new Object().q = p2;
        new Object().X = p3;
        new Object().Y = p5;
        new Object().Z = p1;
        new Object().n0 = p4;
        return;
    }

    public final void a(int p0, IOException p1, byte[] p2, Map p3) {
        d3.m(this.o0.q.p0);
        new c6(this, p0, p1, p2, p3);
        this.o0.q.p0.r(new c6(this, p0, p1, p2, p3));
        return;
    }

    public final void run() {
        d3.m(this.o0.q.p0);
        this.o0.q.p0.m();
        URLConnection var3 = this.q.openConnection();
        if ((var3 instanceof HttpURLConnection) == null || (var3 instanceof HttpURLConnection) == 0) {
            // jump to target [offset 260]
        }
        var3.setDefaultUseCaches(0);
        var3.setConnectTimeout(60000);
        var3.setReadTimeout(61000);
        var3.setInstanceFollowRedirects(0);
        var3.setDoInput(1);
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 44]
        }
        Set var15 = this.n0.entrySet();
        Iterator var16 = var15.iterator();
        boolean var17 = var16.hasNext();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 30]
        }
        Object var21 = var16.next();
        Object var22 = var21.getKey();
        Object var23 = var21.getValue();
        var3.addRequestProperty(var22, var23);
        if (this.X == null || this.X == 0) {
            // jump to target [offset 93]
        }
        new ByteArrayOutputStream();
        new GZIPOutputStream(new ByteArrayOutputStream());
        new GZIPOutputStream(new ByteArrayOutputStream()).write(this.X);
        new GZIPOutputStream(new ByteArrayOutputStream()).close();
        new ByteArrayOutputStream().close();
        byte[] var33 = new ByteArrayOutputStream().toByteArray();
        d3.m(this.o0.q.o0);
        Integer var35 = Integer.valueOf(r10);
        this.o0.q.o0.w0.b(var35, "Uploading data. size");
        var3.setDoOutput(1);
        var3.addRequestProperty("Content-Encoding", "gzip");
        var3.setFixedLengthStreamingMode(r10);
        var3.connect();
        OutputStream var41 = var3.getOutputStream();
        var41.write(var33);
        var41.close();
        d3.m(this.o0.q.o0);
        this.o0.q.o0.o0.b(var41, "Failed to gzip post request content");
        throw var41;
        int var47 = var3.getResponseCode();
        Map var48 = var3.getHeaderFields();
        new ByteArrayOutputStream();
        InputStream var50 = var3.getInputStream();
        int var51 = var50.read(new byte[1024]);
        if (var51 <= 0) {
            // jump to target [offset 8]
        }
        new ByteArrayOutputStream().write(new byte[1024], 0, var51);
        byte[] var56 = new ByteArrayOutputStream().toByteArray();
        var50.close();
        var3.disconnect();
        this.a(var47, 0, var56, var48);
        return;
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.close();
        throw var56;
        new IOException("Failed to obtain HTTP connection");
        throw new IOException("Failed to obtain HTTP connection");
        if (0 == null || 0 == 0) {
            // jump to target [offset 21]
        }
        0.close();
        d3.m(this.o0.q.o0);
        v1 var73 = w1.m(this.Z);
        this.o0.q.o0.o0.c("Error closing HTTP compressed POST connection output stream. appId", var73, 0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.disconnect();
        this.a(0, 0, 0, 0);
        throw var3;
        if (0 == null || 0 == 0) {
            // jump to target [offset 21]
        }
        0.close();
        d3.m(this.o0.q.o0.o0.o0);
        v1 var86 = w1.m(var73);
        this.o0.q.o0.o0.o0.o0.c("Error closing HTTP compressed POST connection output stream. appId", var86, 0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.disconnect();
        this.a(0, var3, 0, 0);
        return;
    }
}
