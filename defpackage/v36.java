package defpackage;

import android.opengl.GLES20;
import java.nio.Buffer;

/* loaded from: classes.dex */
public final class v36 extends u36 {
    public final int e;
    public final int f;
    public final int g;

    /* JADX WARN: Illegal instructions before constructor call */
    public v36(zq4 zq4Var, r36 r36Var) {
        String str = zq4Var.a() ? w36.d : w36.c;
        try {
            String strA = r36Var.a();
            if (!strA.contains(byf.SHADER_VAR_TEXTURE_COORDINATES) || !strA.contains(byf.FRAGMENT_SHADER_UNI_TEXTURE_SAMPLER)) {
                throw new IllegalArgumentException("Invalid fragment shader");
            }
            super(str, strA);
            this.e = -1;
            this.f = -1;
            this.g = -1;
            a();
            int i = this.a;
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(i, byf.FRAGMENT_SHADER_UNI_TEXTURE_SAMPLER);
            this.e = iGlGetUniformLocation;
            w36.e(iGlGetUniformLocation, byf.FRAGMENT_SHADER_UNI_TEXTURE_SAMPLER);
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(i, byf.VERTEX_SHADER_ATTR_TEXTURE_COORDINATES);
            this.g = iGlGetAttribLocation;
            w36.e(iGlGetAttribLocation, byf.VERTEX_SHADER_ATTR_TEXTURE_COORDINATES);
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(i, "uTexMatrix");
            this.f = iGlGetUniformLocation2;
            w36.e(iGlGetUniformLocation2, "uTexMatrix");
        } catch (Throwable th) {
            if (!(th instanceof IllegalArgumentException)) {
                throw new IllegalArgumentException("Unable retrieve fragment shader source", th);
            }
            throw th;
        }
    }

    @Override // defpackage.u36
    public final void b() {
        super.b();
        GLES20.glUniform1i(this.e, 0);
        GLES20.glEnableVertexAttribArray(this.g);
        w36.b("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.g, 2, 5126, false, 0, (Buffer) w36.i);
        w36.b("glVertexAttribPointer");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v36(zq4 zq4Var, t36 t36Var) {
        r36 r36Var;
        if (zq4Var.a()) {
            e07.j("No default sampler shader available for" + t36Var, t36Var != t36.a);
            if (t36Var == t36.c) {
                r36Var = w36.g;
            } else {
                r36Var = w36.f;
            }
        } else {
            r36Var = w36.e;
        }
        this(zq4Var, r36Var);
    }
}
