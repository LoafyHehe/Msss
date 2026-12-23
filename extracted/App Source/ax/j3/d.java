// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j3.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.view.Display;

final class d implements SensorEventListener {

    private final float[] a;
    private final float[] b;
    private final float[] c;
    private final float[] d;
    private final Display e;
    private final d$a[] f;
    private boolean g;

    public d(Display p0, d$a[] p1) {
        new Object();
        new Object().a = new float[16];
        new Object().b = new float[16];
        new Object().c = new float[16];
        new Object().d = new float[3];
        new Object().e = p0;
        new Object().f = p1;
        return;
    }

    private float a(float[] p0) {
        boolean var1 = SensorManager.remapCoordinateSystem(p0, 1, 131, this.b);
        float[] var2 = SensorManager.getOrientation(this.b, this.d);
        return this.d[idx];
    }

    private void b(float[] p0, float p1) {
        if (0 >= r1) {
            // jump to target [offset 10]
        }
        this.f[idx].a(p0, p1);
        return;
    }

    private void c(float[] p0) {
        if (this.g != null && this.g != 0) {
            // jump to target [offset 10]
        }
        c.a(this.c, p0);
        this.g = 1;
        System.arraycopy(p0, 0, this.b, 0, r1);
        Matrix.multiplyMM(p0, 0, this.b, 0, this.c, 0);
        return;
    }

    private void d(float[] p0, int p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 40]
        }
        if (p1 == 1) {
            // jump to target [offset 19]
        }
        if (p1 == 2) {
            // jump to target [offset 12]
        }
        if (p1 != 3) {
            // jump to target [offset 5]
        }
        u.k();
        return;
        System.arraycopy(p0, 0, this.b, 0, 2);
        boolean var16 = SensorManager.remapCoordinateSystem(this.b, 2, 129, p0);
        return;
    }

    private static void e(float[] p0) {
        Matrix.rotateM(p0, 0, 1119092736, 1065353216, 0, 0);
        return;
    }

    public void onAccuracyChanged(Sensor p0, int p1) {
        return;
    }

    public void onSensorChanged(SensorEvent p0) {
        SensorManager.getRotationMatrixFromVector(this.a, p0.values);
        int var2 = this.e.getRotation();
        this.d(this.a, var2);
        float var4 = this.a(this.a);
        d.e(this.a);
        this.c(this.a);
        this.b(this.a, var4);
        return;
    }
}
