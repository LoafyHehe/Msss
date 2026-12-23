// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j3.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j3;

import ax.m2.m;

final class g {

    private static final float[] j;
    private static final float[] k;
    private static final float[] l;
    private static final float[] m;
    private static final float[] n;
    private int a;
    private g$a b;
    private g$a c;
    private m d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    static {
        g.j = new float[9];
        g.k = new float[9];
        g.l = new float[9];
        g.m = new float[9];
        g.n = new float[9];
        return;
    }

    public g() {
        new Object();
        return;
    }

    public static boolean c(e p0) {
        int var1 = p0.a.b();
        if (var1 != 1) {
            // jump to target [offset 25]
        }
        e$b var5 = p0.a.a(0);
        if (var5.a != null && var5.a != 0) {
            // jump to target [offset 17]
        }
        int var9 = p0.b.b();
        if (var9 != 1) {
            // jump to target [offset 11]
        }
        e$b var13 = p0.b.a(0);
        if (var13.a != null && var13.a != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public void a(int p0, float[] p1, boolean p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 6]
        }
        if (this.c != null && this.c != 0) {
            // jump to target [offset 4]
        }
        if (this.a != 1) {
            // jump to target [offset 10]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        if (this.a != 2) {
            // jump to target [offset 10]
        }
        if (g.k == null || g.k == 0) {
            // jump to target [offset 5]
        }
        GLES20.glUniformMatrix3fv(this.f, 1, 0, g.j, 0);
        GLES20.glUniformMatrix4fv(this.e, 1, 0, p1, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, p0);
        GLES20.glUniform1i(this.i, 0);
        n.b();
        int var25 = Log.e("ProjectionRenderer", "Failed to bind uniforms", this.f);
        FloatBuffer var26 = g$a.a(this.c);
        GLES20.glVertexAttribPointer(this.g, 3, 5126, 0, 12, var26);
        n.b();
        int var29 = Log.e("ProjectionRenderer", "Failed to load position data", this.f);
        FloatBuffer var30 = g$a.b(this.c);
        GLES20.glVertexAttribPointer(this.h, 2, 5126, 0, 8, var30);
        n.b();
        int var33 = Log.e("ProjectionRenderer", "Failed to load texture data", this.f);
        int var34 = g$a.c(this.c);
        int var35 = g$a.d(this.c);
        GLES20.glDrawArrays(var34, 0, var35);
        n.b();
        int var38 = Log.e("ProjectionRenderer", "Failed to render", this.f);
        return;
    }

    public void b() {
        new m("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  g", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shad");
        this.d = new m("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  g", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shad");
        int var3 = new m("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  g", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shad").j("uMvpMatrix");
        this.e = var3;
        int var5 = this.d.j("uTexMatrix");
        this.f = var5;
        int var7 = this.d.e("aPosition");
        this.g = var7;
        int var9 = this.d.e("aTexCoords");
        this.h = var9;
        int var11 = this.d.j("uTexture");
        this.i = var11;
        return;
        int var14 = Log.e("ProjectionRenderer", "Failed to initialize the program", var11);
        return;
    }

    public void d(e p0) {
        boolean var1 = g.c(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.a = p0.c;
        e$b var7 = p0.a.a(0);
        new g$a(var7);
        this.b = new g$a(var7);
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 3]
        }
        e$b var13 = p0.b.a(0);
        new g$a(var13);
        this.c = new g$a(var13);
        return;
    }
}
