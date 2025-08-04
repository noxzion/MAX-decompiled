package defpackage;

import android.opengl.GLES20;

/* loaded from: classes2.dex */
public final class hk0 extends z36 {
    public float i;
    public int j;
    public int k;
    public int l;

    @Override // defpackage.z36
    public final void a() {
        super.a();
        this.j = GLES20.glGetUniformLocation(this.d, "params");
        this.k = GLES20.glGetUniformLocation(this.d, "brightness");
        this.l = GLES20.glGetUniformLocation(this.d, "singleStepOffset");
        this.i = 0.34f;
        c(new y36(this, this.j, new float[]{0.748f, 0.874f, 0.241f, 0.241f}, 1));
        float f = this.i;
        this.i = f;
        c(new x36(this, this.k, (f - 0.5f) * 0.6f));
    }

    @Override // defpackage.z36
    public final void b(int i, int i2) {
        c(new y36(this, this.l, new float[]{2.0f / i, 2.0f / i2}, 0));
    }
}
