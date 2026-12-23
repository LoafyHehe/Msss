// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c4.e$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c4;

import android.util.Pair;
import ax.j2.k;
import ax.k3.m0;
import ax.k3.n0;
import ax.k3.p;
import ax.m2.a0;
import java.util.List;

public final class e$c {

    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public byte[] P;
    public int Q;
    public int R;
    public int S;
    public long T;
    public long U;
    public n0 V;
    public boolean W;
    public boolean X;
    private String Y;
    public m0 Z;
    public boolean a;
    public int a0;
    public String b;
    public String c;
    public int d;
    public int e;
    public int f;
    public int g;
    private int h;
    public boolean i;
    public byte[] j;
    public m0$a k;
    public byte[] l;
    public k m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public float u;
    public float v;
    public float w;
    public byte[] x;
    public int y;
    public boolean z;

    public e$c() {
        super();
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = -1;
        this.s = 0;
        this.t = -1;
        this.u = 0;
        this.v = 0;
        this.w = 0;
        this.x = null;
        this.y = -1;
        this.z = false;
        this.A = -1;
        this.B = -1;
        this.C = -1;
        this.D = 1000;
        this.E = 200;
        this.F = -1082130432;
        this.G = -1082130432;
        this.H = -1082130432;
        this.I = -1082130432;
        this.J = -1082130432;
        this.K = -1082130432;
        this.L = -1082130432;
        this.M = -1082130432;
        this.N = -1082130432;
        this.O = -1082130432;
        this.Q = 1;
        this.R = -1;
        this.S = 8000;
        this.T = 0L;
        this.U = 0L;
        this.X = true;
        this.Y = "eng";
        return;
    }

    public static void a(e$c p0) {
        p0.f();
        return;
    }

    public static int b(e$c p0) {
        return p0.h;
    }

    public static int c(e$c p0, int p1) {
        p0.h = p1;
        return p1;
    }

    public static String d(e$c p0, String p1) {
        p0.Y = p1;
        return p1;
    }

    public static boolean e(e$c p0, boolean p1) {
        boolean var1 = p0.o(p1);
        return var1;
    }

    private void f() {
        Object var1 = a.e(this.Z);
        return;
    }

    private byte[] g(String p0) {
        if (this.l != null) {
            return this.l;
        }
        StringBuilder var1 = new StringBuilder("Missing CodecPrivate for codec ");
        var1.append(p0);
        String var2 = var1.toString();
        a0 var3 = a0.a(var2, null);
        throw var3;
    }

    private byte[] h() {
        if (Float.compare(this.F, -1082130432) != 0) {
            if (Float.compare(this.G, -1082130432) != 0) {
                if (Float.compare(this.H, -1082130432) != 0) {
                    if (Float.compare(this.I, -1082130432) != 0) {
                        if (Float.compare(this.J, -1082130432) != 0) {
                            if (Float.compare(this.K, -1082130432) != 0) {
                                if (Float.compare(this.L, -1082130432) == 0) { break; }
                                if (Float.compare(this.M, -1082130432) == 0) { break; }
                                if (Float.compare(this.N, -1082130432) == 0) { break; }
                                if (Float.compare(this.O, -1082130432) != 0) { break; }
                                ByteBuffer var1 = ByteBuffer.wrap(new byte[25]);
                                ByteBuffer var2 = var1.order(ByteOrder.LITTLE_ENDIAN);
                                ByteBuffer var3 = var2.put(0);
                                ByteBuffer var4 = var2.putShort(((short) ((int) ((this.F * 1195593728) + 1056964608))));
                                ByteBuffer var5 = var2.putShort(((short) ((int) ((this.G * 1195593728) + 1056964608))));
                                ByteBuffer var6 = var2.putShort(((short) ((int) ((this.H * 1195593728) + 1056964608))));
                                ByteBuffer var7 = var2.putShort(((short) ((int) ((this.I * 1195593728) + 1056964608))));
                                ByteBuffer var8 = var2.putShort(((short) ((int) ((this.J * 1195593728) + 1056964608))));
                                ByteBuffer var9 = var2.putShort(((short) ((int) ((this.K * 1195593728) + 1056964608))));
                                ByteBuffer var10 = var2.putShort(((short) ((int) ((this.L * 1195593728) + 1056964608))));
                                ByteBuffer var11 = var2.putShort(((short) ((int) ((this.M * 1195593728) + 1056964608))));
                                ByteBuffer var12 = var2.putShort(((short) ((int) (this.N + 1056964608))));
                                ByteBuffer var13 = var2.putShort(((short) ((int) (this.O + 1056964608))));
                                ByteBuffer var14 = var2.putShort(((short) this.D));
                                ByteBuffer var15 = var2.putShort(((short) this.E));
                                return new byte[25];
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    private static Pair k(a0 p0) {
        p0.c0(16);
        long var1 = p0.C();
        if (Long.compare(var1, 1482049860L) == 0) {
            Pair var2 = new Pair("video/divx", null);
            return var2;
        }
        if (Long.compare(var1, 859189832L) == 0) {
            Pair var3 = new Pair("video/3gpp", null);
            return var3;
        }
        if (Long.compare(var1, 826496599L) == 0) {
            int var4 = p0.g();
            byte[] var5 = p0.f();
            if ((var4 + 20) < (var5.length + -4)) {
                if (var5[(var4 + 20)] == 0) {
                    if (var5[((var4 + 20) + 1)] == 0) {
                        if (var5[((var4 + 20) + 2)] == 1) {
                            if (var5[((var4 + 20) + 3)] == 15) {
                                byte[] var6 = Arrays.copyOfRange(var5, (var4 + 20), var5.length);
                                List var7 = Collections.singletonList(var6);
                                Pair var8 = new Pair("video/wvc1", var7);
                                return var8;
                            }
                        }
                    }
                }
                continue;
            }
            a0 var9 = a0.a("Failed to find FourCC VC1 initialization data", null);
            throw var9;
        }
        s.h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
        Pair var10 = new Pair("video/x-unknown", null);
        return var10;
        a0 var11 = a0.a("Error parsing FourCC private data", null);
        throw var11;
    }

    private static boolean l(a0 p0) {
        int var1 = p0.E();
        if (var1 == 1) {
            return true;
        }
        if (var1 == 65534) {
            p0.b0(24);
            long var2 = p0.F();
            UUID var3 = e.i();
            long var4 = var3.getMostSignificantBits();
            if (Long.compare(var2, var4) == 0) {
                long var5 = p0.F();
                UUID var6 = e.i();
                long var7 = var6.getLeastSignificantBits();
                if (Long.compare(var5, var7) == 0) {
                    return true;
                }
            }
        }
        return false;
        a0 var8 = a0.a("Error parsing MS/ACM codec private", null);
        throw var8;
    }

    private static List m(byte[] p0) {
        if (p0[0] == 2) {
            if ((p0[1] & 255) == 255) {
                continue;
            }
            if ((p0[(1 + 1)] & 255) == 255) {
                continue;
            }
            if (p0[((1 + 1) + 1)] == 1) {
                System.arraycopy(p0, ((1 + 1) + 1), new byte[(0 + (p0[1] & 255))], 0, (0 + (p0[1] & 255)));
                if (p0[(((1 + 1) + 1) + (0 + (p0[1] & 255)))] == 3) {
                    if (p0[((((1 + 1) + 1) + (0 + (p0[1] & 255))) + (0 + (p0[(1 + 1)] & 255)))] == 5) {
                        System.arraycopy(p0, ((((1 + 1) + 1) + (0 + (p0[1] & 255))) + (0 + (p0[(1 + 1)] & 255))), new byte[(p0.length - ((((1 + 1) + 1) + (0 + (p0[1] & 255))) + (0 + (p0[(1 + 1)] & 255))))], 0, (p0.length - ((((1 + 1) + 1) + (0 + (p0[1] & 255))) + (0 + (p0[(1 + 1)] & 255)))));
                        ArrayList var1 = new ArrayList(2);
                        boolean var2 = var1.add(new byte[(0 + (p0[1] & 255))]);
                        boolean var3 = var1.add(new byte[(p0.length - ((((1 + 1) + 1) + (0 + (p0[1] & 255))) + (0 + (p0[(1 + 1)] & 255))))]);
                        return var1;
                    }
                    a0 var4 = a0.a("Error parsing vorbis codec private", null);
                    throw var4;
                }
                a0 var5 = a0.a("Error parsing vorbis codec private", null);
                throw var5;
            }
            a0 var6 = a0.a("Error parsing vorbis codec private", null);
            throw var6;
        }
        a0 var7 = a0.a("Error parsing vorbis codec private", null);
        throw var7;
        a0 var8 = a0.a("Error parsing vorbis codec private", null);
        throw var8;
    }

    private boolean o(boolean p0) {
        boolean var1 = "A_OPUS".equals(this.c);
        if (var1) {
            return p0;
        }
        if (this.g > 0) {
            return true;
        }
        return false;
    }

    public void i(p p0, int p1) {
        Class var1 = this.c.getClass();
        int var2 = this.c.hashCode();
        switch (var2) { /* cases omitted */ }
        boolean var3 = -1.equals("A_OPUS");
        if (!var3) {
            continue;
        }
        boolean var4 = 33.equals("A_FLAC");
        if (!var4) {
            continue;
        }
        boolean var5 = 32.equals("A_EAC3");
        if (!var5) {
            continue;
        }
        boolean var6 = 31.equals("V_MPEG2");
        if (!var6) {
            continue;
        }
        boolean var7 = 30.equals("S_TEXT/UTF8");
        if (!var7) {
            continue;
        }
        boolean var8 = 29.equals("S_TEXT/WEBVTT");
        if (!var8) {
            continue;
        }
        boolean var9 = 28.equals("V_MPEGH/ISO/HEVC");
        if (!var9) {
            continue;
        }
        boolean var10 = 27.equals("S_TEXT/SSA");
        if (!var10) {
            continue;
        }
        boolean var11 = 26.equals("S_TEXT/ASS");
        if (!var11) {
            continue;
        }
        boolean var12 = 25.equals("A_PCM/INT/LIT");
        if (!var12) {
            continue;
        }
        boolean var13 = 24.equals("A_PCM/INT/BIG");
        if (!var13) {
            continue;
        }
        boolean var14 = 23.equals("A_PCM/FLOAT/IEEE");
        if (!var14) {
            continue;
        }
        boolean var15 = 22.equals("A_DTS/EXPRESS");
        if (!var15) {
            continue;
        }
        boolean var16 = 21.equals("V_THEORA");
        if (!var16) {
            continue;
        }
        boolean var17 = 20.equals("S_HDMV/PGS");
        if (!var17) {
            continue;
        }
        boolean var18 = 19.equals("V_VP9");
        if (!var18) {
            continue;
        }
        boolean var19 = 18.equals("V_VP8");
        if (!var19) {
            continue;
        }
        boolean var20 = 17.equals("V_AV1");
        if (!var20) {
            continue;
        }
        boolean var21 = 16.equals("A_DTS");
        if (!var21) {
            continue;
        }
        boolean var22 = 15.equals("A_AC3");
        if (!var22) {
            continue;
        }
        boolean var23 = 14.equals("A_AAC");
        if (!var23) {
            continue;
        }
        boolean var24 = 13.equals("A_DTS/LOSSLESS");
        if (!var24) {
            continue;
        }
        boolean var25 = 12.equals("S_VOBSUB");
        if (!var25) {
            continue;
        }
        boolean var26 = 11.equals("V_MPEG4/ISO/AVC");
        if (!var26) {
            continue;
        }
        boolean var27 = 10.equals("V_MPEG4/ISO/ASP");
        if (!var27) {
            continue;
        }
        boolean var28 = 9.equals("S_DVBSUB");
        if (!var28) {
            continue;
        }
        boolean var29 = 8.equals("V_MS/VFW/FOURCC");
        if (!var29) {
            continue;
        }
        boolean var30 = 7.equals("A_MPEG/L3");
        if (!var30) {
            continue;
        }
        boolean var31 = 6.equals("A_MPEG/L2");
        if (!var31) {
            continue;
        }
        boolean var32 = 5.equals("A_VORBIS");
        if (!var32) {
            continue;
        }
        boolean var33 = 4.equals("A_TRUEHD");
        if (!var33) {
            continue;
        }
        boolean var34 = 3.equals("A_MS/ACM");
        if (!var34) {
            continue;
        }
        boolean var35 = 2.equals("V_MPEG4/ISO/SP");
        if (!var35) {
            continue;
        }
        boolean var36 = 1.equals("V_MPEG4/ISO/AP");
        if (!var36) {
            continue;
        }
        switch (0) { /* cases omitted */ }
        a0 var37 = a0.a("Unrecognized codec identifier.", null);
        throw var37;
        ArrayList var38 = new ArrayList(3);
        byte[] var39 = this.g(this.c);
        boolean var40 = var38.add(var39);
        ByteBuffer var41 = ByteBuffer.allocate(8);
        ByteBuffer var42 = var41.order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer var43 = var42.putLong(this.T);
        byte[] var44 = var43.array();
        boolean var45 = var38.add(var44);
        ByteBuffer var46 = ByteBuffer.allocate(8);
        ByteBuffer var47 = var46.order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer var48 = var47.putLong(this.U);
        byte[] var49 = var48.array();
        boolean var50 = var38.add(var49);
        byte[] var51 = this.g(this.c);
        List var52 = Collections.singletonList(var51);
        continue;
        continue;
        continue;
        continue;
        continue;
        byte[] var53 = this.g(this.c);
        a0 var54 = new a0(var53);
        a0 var55 = a0.a(var54);
        this.a0 = var55.b;
        continue;
        byte[] var56 = e.f();
        byte[] var57 = this.g(this.c);
        x var58 = x.B(var56, var57);
        continue;
        int var59 = l0.j0(this.R);
        if (var59 == 0) {
            StringBuilder var60 = new StringBuilder("Unsupported little endian PCM bit depth: ");
            var60.append(this.R);
            var60.append(". Setting mimeType to audio/x-unknown");
            String var61 = var60.toString();
            s.h(this.U, var61);
            continue;
        }
        if (this.R != var59) {
            if (this.R != -1) {
                if (this.R != 0) {
                    if (this.R != 0) {
                        StringBuilder var62 = new StringBuilder("Unsupported big endian PCM bit depth: ");
                        var62.append(this.R);
                        var62.append(". Setting mimeType to audio/x-unknown");
                        String var63 = var62.toString();
                        s.h(this.U, var63);
                        continue;
                        if (this.R != 0) {
                            StringBuilder var64 = new StringBuilder("Unsupported floating point PCM bit depth: ");
                            var64.append(this.R);
                            var64.append(". Setting mimeType to audio/x-unknown");
                            String var65 = var64.toString();
                            s.h(this.U, var65);
                            continue;
                            continue;
                            continue;
                            if (this.l != null) {
                                x var66 = x.A(this.l);
                            }
                            continue;
                            continue;
                            if (this.l != null) {
                                x var67 = x.A(this.l);
                            }
                            continue;
                            continue;
                            continue;
                            byte[] var68 = this.g(this.c);
                            List var69 = Collections.singletonList(var68);
                            a$b var70 = a.e(this.l);
                        }
                    }
                }
            }
        }
        // ... (366 additional opcodes)
    }

    public void j() {
        if (this.V != null) {
            this.V.a(this.Z, this.k);
        }
        return;
    }

    public void n() {
        if (this.V != null) {
            this.V.b();
        }
        return;
    }
}
