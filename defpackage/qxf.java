package defpackage;

import android.opengl.GLES20;

/* loaded from: classes.dex */
public final class qxf implements yxf {
    public static final float[] b = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public static final float[] c = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
    public final yxf a;

    public qxf(int i, int i2) {
        float[] fArr = b;
        float[] fArr2 = c;
        String strGlGetString = GLES20.glGetString(7938);
        this.a = (strGlGetString == null || !strGlGetString.contains("3.")) ? new lod(i, i2, fArr, fArr2) : new e1c(i, i2, fArr, fArr2);
    }

    @Override // defpackage.yxf
    public final void a() {
        this.a.a();
    }

    @Override // defpackage.yxf
    public final void b() {
        this.a.b();
    }
}
