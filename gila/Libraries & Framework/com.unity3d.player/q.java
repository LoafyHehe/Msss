// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Range;
import android.view.Surface;
import com.unity3d.player.a.q;
import java.util.concurrent.Semaphore;

public class q {

    public static CameraManager B;
    public static String[] C;
    public static final Semaphore D;
    public int A;
    public final q a;
    public CameraDevice b;
    public HandlerThread c;
    public Handler d;
    public Rect e;
    public Rect f;
    public int g;
    public int h;
    public float i;
    public float j;
    public int k;
    public int l;
    public boolean m;
    public Range n;
    public ImageReader o;
    public Image p;
    public CaptureRequest$Builder q;
    public CameraCaptureSession r;
    public p s;
    public final Object t;
    public int u;
    public SurfaceTexture v;
    public Surface w;
    public final m x;
    public final n y;
    public final o z;

    static {
        Semaphore var1 = new Semaphore(1);
        q.D = var1;
        return;
    }

    public q(q p0) {
        super();
        this.a = null;
        this.i = -1082130432;
        this.j = -1082130432;
        this.m = false;
        this.o = null;
        this.r = null;
        this.s = null;
        Object var1 = new Object();
        this.t = var1;
        this.w = null;
        this.A = 3;
        m var2 = new m(this);
        this.x = var2;
        n var3 = new n(this);
        this.y = var3;
        o var4 = new o(this);
        this.z = var4;
        this.a = p0;
        HandlerThread var5 = new HandlerThread("CameraBackground");
        this.c = var5;
        var5.start();
        Looper var6 = this.c.getLooper();
        Handler var7 = new Handler(var6);
        this.d = var7;
        return;
    }

    public static int a(Context p0, int p1) {
        CameraManager var1 = q.getCameraManager(p0);
        String[] var2 = q.getCameraIds(p0);
        CameraCharacteristics var3 = var1.getCameraCharacteristics(var2[p1]);
        Object var4 = var3.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
        if (var4 == null) {
            return 0;
        }
        Object var5 = var3.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
        if (var4.length > 0) {
            float var6 = var5.getWidth();
            return ((int) ((var4[0] * 1108344832) / var6));
            StringBuilder var8 = new StringBuilder("Camera2: CameraAccessException ");
            var8.append(var7);
            String var9 = var8.toString();
            t.Log(6, var9);
        }
        return 0;
    }

    public static int[] b(Context p0, int p1) {
        CameraManager var1 = q.getCameraManager(p0);
        String[] var2 = q.getCameraIds(p0);
        CameraCharacteristics var3 = var1.getCameraCharacteristics(var2[p1]);
        Object var4 = var3.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (var4 == null) {
            t.Log(6, "Camera2: configuration map is not available.");
        } else {
            Size[] var5 = var4.getOutputSizes(35);
            if (var5 == null) { continue; }
            if (var5.length == 0) {
                continue;
            }
        }
        if (false) {
            if (0 < 0.length) {
                int var6 = 0[0].getWidth();
                new int[(0.length * 2)][(0 * 2)] = var6;
                int var7 = 0[0].getHeight();
                new int[(0.length * 2)][((0 * 2) + 1)] = var7;
                continue;
            }
            return new int[(0.length * 2)];
        }
        return null;
        StringBuilder var9 = new StringBuilder("Camera2: CameraAccessException ");
        var9.append(var8);
        String var10 = var9.toString();
        t.Log(6, var10);
        return null;
    }

    public static int c(Context p0, int p1) {
        CameraManager var1 = q.getCameraManager(p0);
        String[] var2 = q.getCameraIds(p0);
        CameraCharacteristics var3 = var1.getCameraCharacteristics(var2[p1]);
        Object var4 = var3.get(CameraCharacteristics.SENSOR_ORIENTATION);
        int var5 = var4.intValue();
        return var5;
        StringBuilder var7 = new StringBuilder("Camera2: CameraAccessException ");
        var7.append(var6);
        String var8 = var7.toString();
        t.Log(6, var8);
        return 0;
    }

    public static boolean d(Context p0, int p1) {
        CameraManager var1 = q.getCameraManager(p0);
        String[] var2 = q.getCameraIds(p0);
        CameraCharacteristics var3 = var1.getCameraCharacteristics(var2[p1]);
        Object var4 = var3.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        int var5 = var4.intValue();
        if (var5 > 0) {
            return true;
        }
        return false;
        StringBuilder var7 = new StringBuilder("Camera2: CameraAccessException ");
        var7.append(var6);
        String var8 = var7.toString();
        t.Log(6, var8);
        return false;
    }

    public static boolean e(Context p0, int p1) {
        CameraManager var1 = q.getCameraManager(p0);
        String[] var2 = q.getCameraIds(p0);
        CameraCharacteristics var3 = var1.getCameraCharacteristics(var2[p1]);
        Object var4 = var3.get(CameraCharacteristics.LENS_FACING);
        int var5 = var4.intValue();
        if (var5 == 0) {
            return true;
        }
        return false;
        StringBuilder var7 = new StringBuilder("Camera2: CameraAccessException ");
        var7.append(var6);
        String var8 = var7.toString();
        t.Log(6, var8);
        return false;
    }

    public static String[] getCameraIds(Context p0) {
        if (q.C == null) {
            if (PlatformSupport.QUINCE_TART_SUPPORT) {
                String[] var1 = n.a(p0);
                q.C = var1;
            } else {
                CameraManager var2 = q.getCameraManager(p0);
                String[] var3 = var2.getCameraIdList();
                q.C = var3;
                StringBuilder var5 = new StringBuilder("Camera2: CameraAccessException ");
                var5.append(var4);
                String var6 = var5.toString();
                t.Log(6, var6);
                q.C = new String[0];
            }
        }
        return q.C;
    }

    public static CameraManager getCameraManager(Context p0) {
        if (q.B == null) {
            Object var1 = p0.getSystemService("camera");
            q.B = var1;
        }
        return q.B;
    }

    public final void a() {
        if (this.b != null) {
            this.g();
            this.b();
            this.s = null;
            this.w = null;
            this.v = null;
            if (this.p != null) {
                this.p.close();
                this.p = null;
            }
            if (this.o != null) {
                this.o.close();
                this.o = null;
            }
        }
        boolean var1 = this.c.quit();
        this.c.join(4000L);
        this.c = null;
        this.d = null;
        return;
        this.c.interrupt();
        StringBuilder var3 = new StringBuilder("Camera2: Interrupted while waiting for the background thread to finish ");
        var3.append(var2);
        String var4 = var3.toString();
        t.Log(6, var4);
        return;
    }

    public final void a(CameraDevice p0) {
        this.r = null;
        p0.close();
        this.b = null;
        return;
        throw var1;
    }

    public final void a(Object p0) {
        if (p0 == "Focus") {
            this.m = false;
            if (this.r != null) {
                Integer var1 = Integer.valueOf(0);
                this.q.set(CaptureRequest.CONTROL_AF_TRIGGER, var1);
                this.q.setTag("Regular");
                CaptureRequest var2 = this.q.build();
                CameraCaptureSession$CaptureCallback var3 = this.getCaptureCallback();
                int var4 = this.r.setRepeatingRequest(var2, var3, this.d);
                StringBuilder var6 = new StringBuilder("Camera2: CameraAccessException ");
                var6.append(var5);
                String var7 = var6.toString();
                t.Log(6, var7);
            }
            throw var8;
        }
        if (p0 == "Cancel focus") {
            if (this.r != null) {
                this.e();
            }
            return;
            throw var9;
        }
        return;
    }

    public final boolean a(Context p0, int p1, int p2, int p3, int p4, int p5, Surface p6) {
        String[] var1 = q.getCameraIds(p0);
        CameraCharacteristics var2 = q.B.getCameraCharacteristics(var1[p1]);
        Object var3 = var2.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        int var4 = var3.intValue();
        if (var4 == 2) {
            t.Log(5, "Camera2: only LEGACY hardware level is supported.");
        }
        Object var5 = var2.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (var5 == null) {
            t.Log(6, "Camera2: configuration map is not available.");
        } else {
            Size[] var6 = var5.getOutputSizes(35);
            if (var6 != null) {
                if (var6.length != 0) {
                }
            }
        }
        if (var6 != null) {
            if (var6.length != 0) {
                if (0 < var6.length) {
                    int var7 = var6[0].getWidth();
                    int var8 = var6[0].getHeight();
                    double var9 = Math.log((((double) p2) / ((double) var7)));
                    double var10 = Math.abs(var9);
                    double var11 = Math.log((((double) p3) / ((double) var8)));
                    double var12 = Math.abs(var11);
                    if (Double.compare((var12 + var10), 9218868437227405311L) < 0) {
                    }
                    continue;
                }
                Rect var13 = new Rect(0, 0, 0, 0);
                this.e = var13;
                Object var14 = var2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                if (var14 != null) {
                    if (var14.length != 0) {
                        if (0 < var14.length) {
                            Comparable var15 = var14[0].getLower();
                            int var16 = var15.intValue();
                            Comparable var17 = var14[0].getUpper();
                            int var18 = var17.intValue();
                            if (Float.compare((((float) p4) + 1036831949), ((float) var16)) > 0) {
                                if (Float.compare((((float) p4) - 1036831949), ((float) var18)) >= 0) { break; }
                            } else {
                                int var19 = Math.abs((p4 - var16));
                                int var20 = Math.abs((p4 - var18));
                                int var21 = Math.min(var19, var20);
                                if (Double.compare(((double) ((float) var21)), 9218868437227405311L) >= 0) { break; }
                                continue;
                                Comparable var22 = var14[-1].getUpper();
                                int var23 = var22.intValue();
                                if (p4 <= var23) { break; }
                                Comparable var24 = var14[-1].getUpper();
                                Comparable var25 = var14[-1].getLower();
                                int var26 = var25.intValue();
                            }
                        }
                        Integer var27 = Integer.valueOf(var26);
                        Integer var28 = Integer.valueOf(var26);
                        Range var29 = new Range(var27, var28);
                        this.n = var29;
                        boolean var30 = q.D.tryAcquire(4L, TimeUnit.SECONDS);
                        if (!var30) {
                            t.Log(5, "Camera2: Timeout waiting to lock camera for opening.");
                            return false;
                        }
                        String var31 = this.getCameraIdToOpen(p0, p1);
                        q.B.openCamera(var31, this.x, this.d);
                        boolean var32 = q.D.tryAcquire(4L, TimeUnit.SECONDS);
                        if (!var32) {
                            t.Log(5, "Camera2: Timeout waiting to open camera.");
                            return false;
                        }
                        q.D.release();
                        StringBuilder var34 = new StringBuilder("Camera2: Interrupted while waiting to open camera ");
                        var34.append(var33);
                        String var35 = var34.toString();
                        t.Log(6, var35);
                        this.u = p5;
                        this.w = p6;
                        Object var36 = var2.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
                        int var37 = var36.intValue();
                        this.h = var37;
                        if (var37 > 0) {
                            Object var38 = var2.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
                            this.f = var38;
                            int var39 = var38.width();
                            int var40 = this.f.height();
                            int var41 = this.e.width();
                            int var42 = this.e.height();
                            if (Float.compare((((float) var41) / ((float) var42)), (((float) var39) / ((float) var40))) > 0) {
                                this.k = 0;
                                int var43 = this.f.height();
                                int var44 = this.f.width();
                                this.l = ((int) ((((float) var43) - (((float) var44) / (((float) var41) / ((float) var42)))) / 1073741824));
                            } else {
                                this.l = 0;
                                int var45 = this.f.width();
                                int var46 = this.f.height();
                                this.k = ((int) ((((float) var45) - (((float) var46) * (((float) var41) / ((float) var42)))) / 1073741824));
                            }
                            int var47 = this.f.width();
                            int var48 = this.f.height();
                            int var49 = Math.min(var47, var48);
                            this.g = (var49 / 20);
                        }
                        if (this.b == null) {
                        }
                        return false;
                        StringBuilder var51 = new StringBuilder("Camera2: IllegalArgumentException ");
                        var51.append(var50);
                        String var52 = var51.toString();
                        t.Log(6, var52);
                        q.D.release();
                        return false;
                        StringBuilder var54 = new StringBuilder("Camera2: SecurityException ");
                        var54.append(var53);
                        String var55 = var54.toString();
                        t.Log(6, var55);
                        q.D.release();
                        return false;
                        StringBuilder var57 = new StringBuilder(var54);
                        var57.append(var56);
                        String var58 = var57.toString();
                        t.Log(6, var58);
                        q.D.release();
                        return false;
                        StringBuilder var60 = new StringBuilder("Camera2: Interrupted while trying to lock camera for opening ");
                        var60.append(var59);
                        String var61 = var60.toString();
                        t.Log(6, var61);
                        return false;
                    }
                }
                t.Log(6, "Camera2: target FPS ranges are not avialable.");
                return false;
            }
        }
        return false;
        StringBuilder var63 = new StringBuilder("Camera2: CameraAccessException ");
        var63.append(var62);
        String var64 = var63.toString();
        t.Log(6, var64);
        return false;
    }

    public final void b() {
        boolean var1 = q.D.tryAcquire(4L, TimeUnit.SECONDS);
        if (!var1) {
            t.Log(5, "Camera2: Timeout waiting to lock camera for closing.");
            return;
        }
        this.b.close();
        boolean var2 = q.D.tryAcquire(4L, TimeUnit.SECONDS);
        if (!var2) {
            t.Log(5, "Camera2: Timeout waiting to close camera.");
            StringBuilder var4 = new StringBuilder("Camera2: Interrupted while waiting to close camera ");
            var4.append(var3);
            String var5 = var4.toString();
            t.Log(6, var5);
        }
        this.b = null;
        q.D.release();
        return;
        StringBuilder var7 = new StringBuilder("Camera2: Interrupted while trying to lock camera for closing ");
        var7.append(var6);
        String var8 = var7.toString();
        t.Log(0, var8);
        return;
    }

    public final void c() {
        if (this.r != null) {
            this.r.stopRepeating();
            this.A = 2;
            StringBuilder var2 = new StringBuilder("Camera2: CameraAccessException ");
            var2.append(var1);
            String var3 = var2.toString();
            t.Log(6, var3);
        }
        return;
        throw var4;
    }

    public void createCaptureSession(CameraCaptureSession$StateCallback p0) {
        new Surface[1][0] = this.w;
        List var1 = Arrays.asList(new Surface[1]);
        this.b.createCaptureSession(var1, p0, this.d);
        return;
    }

    public final void d() {
        if (this.r != null) {
            this.r.stopRepeating();
            Integer var1 = Integer.valueOf(2);
            this.q.set(CaptureRequest.CONTROL_AF_TRIGGER, var1);
            Integer var2 = Integer.valueOf(0);
            this.q.set(CaptureRequest.CONTROL_AF_MODE, var2);
            this.q.setTag("Cancel focus");
            CaptureRequest var3 = this.q.build();
            CameraCaptureSession$CaptureCallback var4 = this.getCaptureCallback();
            int var5 = this.r.capture(var3, var4, this.d);
        }
        return;
        StringBuilder var7 = new StringBuilder("Camera2: CameraAccessException ");
        var7.append(var6);
        String var8 = var7.toString();
        t.Log(6, var8);
        return;
    }

    public final void e() {
        if (this.h != 0) {
            if (Float.compare(this.i, 0) >= 0) {
                if (Float.compare(this.i, 1065353216) <= 0) {
                    if (Float.compare(this.j, 0) >= 0) {
                        if (Float.compare(this.j, 1065353216) <= 0) {
                            this.m = true;
                            int var1 = this.f.width();
                            int var2 = this.f.height();
                            int var3 = this.f.width();
                            int var4 = Math.min(((int) ((((float) (var1 - (this.k * 2))) * this.i) + ((float) this.k))), ((var3 - this.g) - 1));
                            int var5 = Math.max((this.g + 1), var4);
                            int var6 = this.f.height();
                            int var7 = Math.min(((int) (((4607182418800017408L - ((double) this.j)) * ((double) (var2 - (this.l * 2)))) + ((double) this.l))), ((var6 - this.g) - 1));
                            int var8 = Math.max((this.g + 1), var7);
                            MeteringRectangle var9 = new MeteringRectangle((var5 - this.g), (var8 - this.g), (this.g * 2), (this.g * 2), 999);
                            new MeteringRectangle[1][0] = var9;
                            this.q.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[1]);
                            Integer var10 = Integer.valueOf(1);
                            this.q.set(CaptureRequest.CONTROL_AF_MODE, var10);
                            Integer var11 = Integer.valueOf(1);
                            this.q.set(CaptureRequest.CONTROL_AF_TRIGGER, var11);
                            this.q.setTag("Focus");
                            CaptureRequest var12 = this.q.build();
                            CameraCaptureSession$CaptureCallback var13 = this.getCaptureCallback();
                            int var14 = this.r.capture(var12, var13, this.d);
                            return;
                        }
                    }
                }
            }
        }
        Integer var15 = Integer.valueOf(4);
        this.q.set(CaptureRequest.CONTROL_AF_MODE, var15);
        this.q.setTag("Regular");
        if (this.r != null) {
            CaptureRequest var16 = this.q.build();
            CameraCaptureSession$CaptureCallback var17 = this.getCaptureCallback();
            int var18 = this.r.setRepeatingRequest(var16, var17, this.d);
        }
        return;
        StringBuilder var20 = new StringBuilder("Camera2: CameraAccessException ");
        var20.append(var19);
        String var21 = var20.toString();
        t.Log(6, var21);
        return;
    }

    public final void f() {
        if (this.u != 0) {
            if (this.w != null) { break; }
            SurfaceTexture var1 = new SurfaceTexture(this.u);
            this.v = var1;
            int var2 = this.e.width();
            int var3 = this.e.height();
            var1.setDefaultBufferSize(var2, var3);
            this.v.setOnFrameAvailableListener(this.z, this.d);
            Surface var4 = new Surface(this.v);
            this.w = var4;
        } else {
            if (this.w == null) {
                if (this.o == null) {
                    int var5 = this.e.width();
                    int var6 = this.e.height();
                    ImageReader var7 = ImageReader.newInstance(var5, var6, 35, 2);
                    this.o = var7;
                    var7.setOnImageAvailableListener(this.y, this.d);
                    this.p = null;
                    Surface var8 = this.o.getSurface();
                    this.w = var8;
                }
            }
        }
        if (this.r != null) {
            if (this.A != 2) { break; }
            CaptureRequest var9 = this.q.build();
            CameraCaptureSession$CaptureCallback var10 = this.getCaptureCallback();
            int var11 = this.r.setRepeatingRequest(var9, var10, this.d);
        } else {
            l var12 = new l(this);
            this.createCaptureSession(var12);
        }
        this.A = 1;
        return;
        StringBuilder var14 = new StringBuilder("Camera2: CameraAccessException ");
        var14.append(var13);
        String var15 = var14.toString();
        t.Log(6, var15);
        return;
    }

    public final void g() {
        if (this.r != null) {
            this.r.abortCaptures();
            StringBuilder var2 = new StringBuilder("Camera2: CameraAccessException ");
            var2.append(var1);
            String var3 = var2.toString();
            t.Log(6, var3);
            this.r.close();
            this.r = null;
            this.A = 3;
        }
        return;
        throw var4;
    }

    public String getCameraIdToOpen(Context p0, int p1) {
        String[] var1 = q.getCameraIds(p0);
        return var1[p1];
    }

    public CameraCaptureSession$CaptureCallback getCaptureCallback() {
        if (this.s == null) {
            p var1 = new p(this);
            this.s = var1;
        }
        return this.s;
    }
}
