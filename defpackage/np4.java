package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class np4 extends vj4 {
    public int o = -1;
    public int p = -1;
    public final q97 q;
    public final q97 r;

    public np4(q97 q97Var, q97 q97Var2) {
        this.q = q97Var;
        this.r = q97Var2;
    }

    @Override // defpackage.vj4
    public final m90 n(zq4 zq4Var, Map map) {
        m90 m90VarN = super.n(zq4Var, map);
        this.o = w36.g();
        this.p = w36.g();
        return m90VarN;
    }

    @Override // defpackage.vj4
    public final void q() {
        super.q();
        this.o = -1;
        this.p = -1;
    }

    public final void w(long j, Surface surface, q4e q4eVar, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        w36.d((AtomicBoolean) this.c, true);
        w36.c((Thread) this.e);
        da0 da0VarL = l(surface);
        if (da0VarL == w36.j) {
            da0VarL = h(surface);
            if (da0VarL == null) {
                return;
            } else {
                ((HashMap) this.d).put(surface, da0VarL);
            }
        }
        Surface surface2 = (Surface) this.k;
        EGLSurface eGLSurface = da0VarL.a;
        if (surface != surface2) {
            o(eGLSurface);
            this.k = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        da0 da0Var = da0VarL;
        x(da0Var, q4eVar, surfaceTexture, this.q, this.o);
        x(da0Var, q4eVar, surfaceTexture2, this.r, this.p);
        EGLExt.eglPresentationTimeANDROID((EGLDisplay) this.f, eGLSurface, j);
        if (EGL14.eglSwapBuffers((EGLDisplay) this.f, eGLSurface)) {
            return;
        }
        Integer.toHexString(EGL14.eglGetError());
        s(surface, false);
    }

    public final void x(da0 da0Var, q4e q4eVar, SurfaceTexture surfaceTexture, q97 q97Var, int i) {
        v(i);
        int i2 = da0Var.b;
        int i3 = da0Var.c;
        GLES20.glViewport(0, 0, i2, i3);
        GLES20.glScissor(0, 0, i2, i3);
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        q4eVar.n(fArr2, fArr);
        u36 u36Var = (u36) this.m;
        u36Var.getClass();
        if (u36Var instanceof v36) {
            GLES20.glUniformMatrix4fv(((v36) u36Var).f, 1, false, fArr2, 0);
            w36.b("glUniformMatrix4fv");
        }
        int i4 = (int) (i2 * q97Var.d);
        float f = q97Var.e;
        Size size = new Size(i4, (int) (i3 * f));
        Size size2 = new Size(i2, i3);
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        float[] fArr4 = new float[16];
        Matrix.setIdentityM(fArr4, 0);
        float[] fArr5 = new float[16];
        Matrix.setIdentityM(fArr5, 0);
        Matrix.scaleM(fArr3, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        Matrix.translateM(fArr4, 0, q97Var.b / q97Var.d, q97Var.c / f, 0.0f);
        Matrix.multiplyMM(fArr5, 0, fArr3, 0, fArr4, 0);
        GLES20.glUniformMatrix4fv(u36Var.b, 1, false, fArr5, 0);
        w36.b("glUniformMatrix4fv");
        GLES20.glUniform1f(u36Var.c, q97Var.a);
        w36.b("glUniform1f");
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        w36.b("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
