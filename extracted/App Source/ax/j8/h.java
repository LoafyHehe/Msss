// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j8.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j8;

import ax.f8.g;
import ax.i8.a;
import ax.q8.g;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

public class h implements b {

    static final h$b p0;
    private final int X;
    private final h$b Y;
    private HttpURLConnection Z;
    private InputStream n0;
    private boolean o0;
    private final g q;

    static {
        new h$a();
        h.p0 = new h$a();
        return;
    }

    public h(g p0, int p1) {
        new h(p0, p1, h.p0);
        return;
    }

    public h(g p0, int p1, h$b p2) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        return;
    }

    private InputStream c(HttpURLConnection p0) {
        String var1 = p0.getContentEncoding();
        boolean var2 = TextUtils.isEmpty(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 18]
        }
        int var6 = p0.getContentLength();
        InputStream var7 = p0.getInputStream();
        InputStream var8 = b.b(var7, var6, r1);
        this.n0 = var8;
        return var8;
        boolean var11 = Log.isLoggable("HttpUrlFetcher", 3);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 23]
        }
        new StringBuilder("Got non empty content encoding: ");
        String var16 = var8.getContentEncoding();
        StringBuilder var17 = new StringBuilder("Got non empty content encoding: ").append(var16);
        String var18 = new StringBuilder("Got non empty content encoding: ").toString();
        int var19 = Log.d("HttpUrlFetcher", var18);
        InputStream var20 = var8.getInputStream();
        this.n0 = var20;
        return var20;
    }

    private InputStream f(URL p0, int p1, URL p2, Map p3) {
        if (p1 >= 5) {
            // jump to target [offset 190]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 25]
        }
        URI var7 = p0.toURI();
        URI var8 = p2.toURI();
        boolean var9 = var7.equals(var8);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        new e("In re-direct loop");
        throw new e("In re-direct loop");
        HttpURLConnection var15 = this.Y.a(p0);
        this.Z = var15;
        Set var17 = p3.entrySet();
        Iterator var18 = var17.iterator();
        boolean var19 = var18.hasNext();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 26]
        }
        Object var23 = var18.next();
        Object var24 = var23.getKey();
        Object var25 = var23.getValue();
        this.Z.addRequestProperty(var24, var25);
        this.Z.setConnectTimeout(this.X);
        this.Z.setReadTimeout(this.X);
        this.Z.setUseCaches(0);
        this.Z.setDoInput(1);
        this.Z.setInstanceFollowRedirects(0);
        this.Z.connect();
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        int var37 = this.Z.getResponseCode();
        if (0 != 2) {
            // jump to target [offset 9]
        }
        InputStream var41 = this.c(this.Z);
        return var41;
        if (0 != 3) {
            // jump to target [offset 35]
        }
        String var46 = this.Z.getHeaderField("Location");
        boolean var47 = TextUtils.isEmpty(var46);
        if (var47 != null && var47 != 0) {
            // jump to target [offset 13]
        }
        new URL(var41, var46);
        InputStream var52 = this.f(new URL(var41, var46), p1, var41, p3);
        return var52;
        new e("Received empty or null redirect url");
        throw new e("Received empty or null redirect url");
        if (var46 != -1) {
            // jump to target [offset 8]
        }
        new e(var46);
        throw new e(var46);
        String var61 = this.Z.getResponseMessage();
        new e(var61, var46);
        throw new e(var61, var46);
        new e("Too many (> 5) redirects!");
        throw new e("Too many (> 5) redirects!");
    }

    public Class a() {
        return InputStream.class;
    }

    public void b() {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 7]
        }
        this.n0.close();
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 5]
        }
        this.Z.disconnect();
        return;
    }

    public void cancel() {
        this.o0 = 1;
        return;
    }

    public a d() {
        return a.X;
    }

    public void e(g p0, b$a p1) {
        long var1 = d.b();
        URL var2 = this.q.h();
        Map var3 = this.q.e();
        InputStream var4 = this.f(var2, 0, 0, var3);
        boolean var5 = Log.isLoggable("HttpUrlFetcher", 2);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 31]
        }
        new StringBuilder("Finished http url fetcher fetch in ");
        double var10 = d.a(var1, r1);
        StringBuilder var11 = new StringBuilder("Finished http url fetcher fetch in ").append(var10, r1);
        StringBuilder var12 = new StringBuilder("Finished http url fetcher fetch in ").append(" ms and loaded ");
        StringBuilder var13 = new StringBuilder("Finished http url fetcher fetch in ").append(var4);
        String var14 = new StringBuilder("Finished http url fetcher fetch in ").toString();
        int var15 = Log.v("HttpUrlFetcher", var14);
        p1.i(var4);
        return;
        boolean var18 = Log.isLoggable("HttpUrlFetcher", 3);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 7]
        }
        int var22 = Log.d("HttpUrlFetcher", "Failed to load data for url", var14);
        p1.c(var14);
        return;
    }
}
