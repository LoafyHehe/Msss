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
        new Object();
        Object var2 = Objects.requireNonNull(p0);
        new Object().o0 = p0;
        k.d(p1);
        k.g(p2);
        new Object().q = p2;
        new Object().X = p3;
        new Object().Y = p5;
        new Object().Z = p1;
        new Object().n0 = p4;
        return;
    }

    public final void run() {
        d3.m(this.o0.q.p0);
        this.o0.q.p0.m();
        URLConnection var3 = this.q.openConnection();
        if ((var3 instanceof HttpURLConnection) == null || (var3 instanceof HttpURLConnection) == 0) {
            // jump to target [offset 272]
        }
        var3.setDefaultUseCaches(0);
        var3.setConnectTimeout(60000);
        var3.setReadTimeout(61000);
        var3.setInstanceFollowRedirects(0);
        var3.setDoInput(1);
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 48]
        }
        Set var15 = this.n0.entrySet();
        Iterator var16 = var15.iterator();
        boolean var17 = var16.hasNext();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 34]
        }
        Object var21 = var16.next();
        Object var22 = var21.getKey();
        Object var23 = var21.getValue();
        var3.addRequestProperty(var22, var23);
        if (this.X == null || this.X == 0) {
            // jump to target [offset 56]
        }
        b9.T(this.o0.X.p0);
        byte[] var29 = this.o0.X.p0.P(this.X);
        d3.m(this.o0.q.o0);
        Integer var31 = Integer.valueOf(var22);
        this.o0.q.o0.w0.b(var31, "Uploading data. size");
        var3.setDoOutput(this.Z);
        var3.addRequestProperty("Content-Encoding", "gzip");
        var3.setFixedLengthStreamingMode(var22);
        var3.connect();
        OutputStream var37 = var3.getOutputStream();
        var37.write(var29);
        var37.close();
        int var40 = var29.getResponseCode();
        Map var41 = var29.getHeaderFields();
        new ByteArrayOutputStream();
        InputStream var43 = var29.getInputStream();
        int var44 = var43.read(new byte[1024]);
        if (var44 <= 0) {
            // jump to target [offset 8]
        }
        new ByteArrayOutputStream().write(new byte[1024], var29, var44);
        byte[] var49 = new ByteArrayOutputStream().toByteArray();
        var43.close();
        var29.disconnect();
        d3.m(this.o0.q.p0);
        new z1(this.Z, this.Y, var40, 0, var49, var41);
        this.o0.q.p0.r(new z1(this.Z, this.Y, var40, 0, var49, var41));
        return;
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 5]
        }
        this.Z.close();
        throw new z1(this.Z, this.Y, var40, 0, var49, var41);
        new IOException("Failed to obtain HTTP connection");
        throw new IOException("Failed to obtain HTTP connection");
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 21]
        }
        this.Z.close();
        d3.m(var49.o0);
        v1 var68 = w1.m(0);
        var49.o0.o0.c(this.Z, var68, new IOException("Failed to obtain HTTP connection"));
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 5]
        }
        this.Z.disconnect();
        d3.m(var49.p0);
        new z1(this.Z, this.Y, "Failed to obtain HTTP connection", 0, 0, this.Z);
        var49.p0.r(new z1(this.Z, this.Y, "Failed to obtain HTTP connection", 0, 0, this.Z));
        throw new IOException("Failed to obtain HTTP connection");
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 21]
        }
        this.Z.close();
        d3.m(0.o0);
        v1 var83 = w1.m(var49.p0);
        0.o0.o0.c(this.Z, var83, new z1(this.Z, this.Y, "Failed to obtain HTTP connection", 0, 0, this.Z));
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 5]
        }
        this.Z.disconnect();
        d3.m(0.p0);
        new z1(this.Z, this.Y, "Failed to obtain HTTP connection", new z1(this.Z, this.Y, "Failed to obtain HTTP connection", 0, 0, this.Z), 0, this.Z);
    }
}
