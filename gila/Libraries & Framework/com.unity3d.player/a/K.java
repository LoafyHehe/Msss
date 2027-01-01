// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.K (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;

public final class K extends View {

    public final int a;
    public final int b;
    public final int c;
    public Bitmap d;
    public Bitmap e;

    public K(Context p0, int p1) {
        super(p0);
        this.c = -16777216;
        this.a = p1;
        Resources var1 = this.getResources();
        Context var2 = this.getContext();
        String var3 = var2.getPackageName();
        int var4 = var1.getIdentifier("unity_static_splash", "drawable", var3);
        this.b = var4;
        if (var4 != 0) {
            this.forceLayout();
        }
        Resources var5 = this.getResources();
        Context var6 = this.getContext();
        String var7 = var6.getPackageName();
        int var8 = var5.getIdentifier("staticSplashScreenBackgroundColor", "color", var7);
        if (var8 != 0) {
            Resources var9 = this.getResources();
            Context var10 = this.getContext();
            Resources$Theme var11 = var10.getTheme();
            int var12 = var9.getColor(var8, var11);
            this.c = var12;
        }
        this.setBackgroundColor(this.c);
        return;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d != null) {
            this.d.recycle();
            this.d = null;
        }
        if (this.e != null) {
            this.e.recycle();
            this.e = null;
        }
        return;
    }

    public final void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        if (this.b != 0) {
            if (this.d == null) {
                BitmapFactory$Options var1 = new BitmapFactory$Options();
                var1.inScaled = false;
                Resources var2 = this.getResources();
                Bitmap var3 = BitmapFactory.decodeResource(var2, this.b, var1);
                this.d = var3;
            }
            int var4 = this.d.getWidth();
            int var5 = this.d.getHeight();
            int var6 = this.getWidth();
            int var7 = this.getHeight();
            if (var6 != 0) {
                if (var7 != 0) {
                    if (Float.compare((((float) var6) / ((float) var7)), (((float) var4) / ((float) var5))) > 0) {
                    }
                    int var8 = k.a(this.a);
                    if (var8 != 0) {
                        if (var8 != 1) {
                            if (var8 == 2) {
                                if (this.a != 3) { break; }
                                if ((0 ^ 0) == 0) { break; }
                                if (var6 >= var4) { break; }
                                if (var7 >= ((int) (((float) var6) / (((float) var4) / ((float) var5))))) { break; }
                            }
                        }
                    }
                    if (this.e != null) {
                        int var9 = this.e.getWidth();
                        if (var9 == ((int) (((float) var7) * (((float) var4) / ((float) var5))))) {
                            int var10 = this.e.getHeight();
                            if (var10 != var7) {
                                if (this.e == this.d) { break; }
                                this.e.recycle();
                                this.e = null;
                                Bitmap var11 = Bitmap.createScaledBitmap(this.d, ((int) (((float) var7) * (((float) var4) / ((float) var5)))), var7, true);
                                this.e = var11;
                                Resources var12 = this.getResources();
                                DisplayMetrics var13 = var12.getDisplayMetrics();
                                var11.setDensity(var13.densityDpi);
                                ColorDrawable var14 = new ColorDrawable(this.c);
                                Resources var15 = this.getResources();
                                BitmapDrawable var16 = new BitmapDrawable(var15, this.e);
                                var16.setGravity(17);
                                new Drawable[2][0] = var14;
                                new Drawable[2][1] = var16;
                                LayerDrawable var17 = new LayerDrawable(new Drawable[2]);
                                this.setBackground(var17);
                            }
                        }
                    }
                }
            }
        }
        return;
    }
}
