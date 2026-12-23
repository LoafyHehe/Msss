// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.an.a$n$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.an;

public enum a$n$d implements a$n$c {

    public static a$n$d A0;
    public static a$n$d B0;
    public static a$n$d C0;
    public static a$n$d D0;
    public static a$n$d E0;
    public static a$n$d F0;
    public static a$n$d G0;
    public static a$n$d H0;
    public static a$n$d I0;
    public static a$n$d J0;
    public static a$n$d K0;
    public static a$n$d L0;
    public static a$n$d M0;
    public static a$n$d N0;
    public static a$n$d O0;
    public static a$n$d P0;
    public static a$n$d Q0;
    private static final a$n$d[] R0;
    public static a$n$d Y;
    public static a$n$d Z;
    public static a$n$d n0;
    public static a$n$d o0;
    public static a$n$d p0;
    public static a$n$d q0;
    public static a$n$d r0;
    public static a$n$d s0;
    @Deprecated
    public static a$n$d t0;
    public static a$n$d u0;
    public static a$n$d v0;
    public static a$n$d w0;
    public static a$n$d x0;
    public static a$n$d y0;
    public static a$n$d z0;
    private final String X;
    private final int q;

    static {
        a$n$d var1 = new a$n$d("SWITCH_PROTOCOL", 0, 101, "Switching Protocols");
        a$n$d.Y = var1;
        a$n$d var3 = new a$n$d("OK", 1, 200, "OK");
        a$n$d.Z = var3;
        a$n$d var5 = new a$n$d("CREATED", 2, 201, "Created");
        a$n$d.n0 = var5;
        a$n$d var7 = new a$n$d("ACCEPTED", 3, 202, "Accepted");
        a$n$d.o0 = var7;
        a$n$d var9 = new a$n$d("NO_CONTENT", 4, 204, "No Content");
        a$n$d.p0 = var9;
        a$n$d var11 = new a$n$d("PARTIAL_CONTENT", 5, 206, "Partial Content");
        a$n$d.q0 = var11;
        a$n$d var13 = new a$n$d("MULTI_STATUS", 6, 207, "Multi-Status");
        a$n$d.r0 = var13;
        a$n$d var15 = new a$n$d("REDIRECT", 7, 301, "Moved Permanently");
        a$n$d.s0 = var15;
        a$n$d var17 = new a$n$d("FOUND", 8, 302, "Found");
        a$n$d.t0 = var17;
        a$n$d var19 = new a$n$d("REDIRECT_SEE_OTHER", 9, 303, "See Other");
        a$n$d.u0 = var19;
        a$n$d var21 = new a$n$d("NOT_MODIFIED", 10, 304, "Not Modified");
        a$n$d.v0 = var21;
        a$n$d var23 = new a$n$d("TEMPORARY_REDIRECT", 11, 307, "Temporary Redirect");
        a$n$d.w0 = var23;
        a$n$d var25 = new a$n$d("BAD_REQUEST", 12, 400, "Bad Request");
        a$n$d.x0 = var25;
        a$n$d var27 = new a$n$d("UNAUTHORIZED", 13, 401, "Unauthorized");
        a$n$d.y0 = var27;
        a$n$d var29 = new a$n$d("FORBIDDEN", 14, 403, "Forbidden");
        a$n$d.z0 = var29;
        a$n$d var31 = new a$n$d("NOT_FOUND", 15, 404, "Not Found");
        a$n$d.A0 = var31;
        a$n$d var33 = new a$n$d("METHOD_NOT_ALLOWED", 16, 405, "Method Not Allowed");
        a$n$d.B0 = var33;
        a$n$d var35 = new a$n$d("NOT_ACCEPTABLE", 17, 406, "Not Acceptable");
        a$n$d.C0 = var35;
        a$n$d var37 = new a$n$d("REQUEST_TIMEOUT", 18, 408, "Request Timeout");
        a$n$d.D0 = var37;
        a$n$d var39 = new a$n$d("CONFLICT", 19, 409, "Conflict");
        a$n$d.E0 = var39;
        a$n$d var41 = new a$n$d("GONE", 20, 410, "Gone");
        a$n$d.F0 = var41;
        a$n$d var43 = new a$n$d("LENGTH_REQUIRED", 21, 411, "Length Required");
        a$n$d.G0 = var43;
        a$n$d var45 = new a$n$d("PRECONDITION_FAILED", 22, 412, "Precondition Failed");
        a$n$d.H0 = var45;
        a$n$d var47 = new a$n$d("PAYLOAD_TOO_LARGE", 23, 413, "Payload Too Large");
        a$n$d.I0 = var47;
        a$n$d var49 = new a$n$d("UNSUPPORTED_MEDIA_TYPE", 24, 415, "Unsupported Media Type");
        a$n$d.J0 = var49;
        a$n$d var51 = new a$n$d("RANGE_NOT_SATISFIABLE", 25, 416, "Requested Range Not Satisfiable");
        a$n$d.K0 = var51;
        a$n$d var53 = new a$n$d("EXPECTATION_FAILED", 26, 417, "Expectation Failed");
        a$n$d.L0 = var53;
        a$n$d var55 = new a$n$d("TOO_MANY_REQUESTS", 27, 429, "Too Many Requests");
        a$n$d.M0 = var55;
        a$n$d var57 = new a$n$d("INTERNAL_ERROR", 28, 500, "Internal Server Error");
        a$n$d.N0 = var57;
        a$n$d var59 = new a$n$d("NOT_IMPLEMENTED", 29, 501, "Not Implemented");
        a$n$d.O0 = var59;
        a$n$d var61 = new a$n$d("SERVICE_UNAVAILABLE", 30, 503, "Service Unavailable");
        a$n$d.P0 = var61;
        a$n$d var63 = new a$n$d("UNSUPPORTED_HTTP_VERSION", 31, 505, "HTTP Version Not Supported");
        a$n$d.Q0 = var63;
        a$n$d[] var65 = a$n$d.f();
        a$n$d.R0 = var65;
        return;
    }

    private a$n$d(String p0, int p1, int p2, String p3) {
        super(p0, p1);
        this.q = p2;
        this.X = p3;
        return;
    }

    private static a$n$d[] f() {
        new a$n$d[32][0] = a$n$d.Y;
        new a$n$d[32][1] = a$n$d.Z;
        new a$n$d[32][2] = a$n$d.n0;
        new a$n$d[32][3] = a$n$d.o0;
        new a$n$d[32][4] = a$n$d.p0;
        new a$n$d[32][5] = a$n$d.q0;
        new a$n$d[32][6] = a$n$d.r0;
        new a$n$d[32][7] = a$n$d.s0;
        new a$n$d[32][8] = a$n$d.t0;
        new a$n$d[32][9] = a$n$d.u0;
        new a$n$d[32][10] = a$n$d.v0;
        new a$n$d[32][11] = a$n$d.w0;
        new a$n$d[32][12] = a$n$d.x0;
        new a$n$d[32][13] = a$n$d.y0;
        new a$n$d[32][14] = a$n$d.z0;
        new a$n$d[32][15] = a$n$d.A0;
        new a$n$d[32][16] = a$n$d.B0;
        new a$n$d[32][17] = a$n$d.C0;
        new a$n$d[32][18] = a$n$d.D0;
        new a$n$d[32][19] = a$n$d.E0;
        new a$n$d[32][20] = a$n$d.F0;
        new a$n$d[32][21] = a$n$d.G0;
        new a$n$d[32][22] = a$n$d.H0;
        new a$n$d[32][23] = a$n$d.I0;
        new a$n$d[32][24] = a$n$d.J0;
        new a$n$d[32][25] = a$n$d.K0;
        new a$n$d[32][26] = a$n$d.L0;
        new a$n$d[32][27] = a$n$d.M0;
        new a$n$d[32][28] = a$n$d.N0;
        new a$n$d[32][29] = a$n$d.O0;
        new a$n$d[32][30] = a$n$d.P0;
        new a$n$d[32][31] = a$n$d.Q0;
        return new a$n$d[32];
    }

    public static a$n$d valueOf(String p0) {
        Enum var1 = Enum.valueOf(a$n$d.class, p0);
        return var1;
    }

    public static a$n$d[] values() {
        Object var1 = a$n$d.R0.clone();
        return var1;
    }

    public String c() {
        StringBuilder var1 = new StringBuilder("");
        StringBuilder var2 = var1.append(this.q);
        StringBuilder var3 = var1.append(" ");
        StringBuilder var4 = var1.append(this.X);
        String var5 = var1.toString();
        return var5;
    }
}
