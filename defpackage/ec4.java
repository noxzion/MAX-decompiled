package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import androidx.media3.common.util.GlUtil$GlException;

/* loaded from: classes.dex */
public final /* synthetic */ class ec4 implements i4f {
    public final /* synthetic */ int a;
    public final /* synthetic */ jc4 b;

    public /* synthetic */ ec4(jc4 jc4Var, int i) {
        this.a = i;
        this.b = jc4Var;
    }

    @Override // defpackage.i4f
    public final void run() throws GlUtil$GlException {
        switch (this.a) {
            case 0:
                jc4 jc4Var = this.b;
                jc4Var.getClass();
                EGLDisplay eGLDisplayX = gt0.x();
                jc4Var.m = eGLDisplayX;
                int[] iArr = gt0.b;
                h96 h96Var = jc4Var.c;
                jc4Var.n = h96Var.p(h96Var.j(eGLDisplayX, 2, iArr), jc4Var.m);
                return;
            case 1:
                jc4 jc4Var2 = this.b;
                h96 h96Var2 = jc4Var2.c;
                try {
                    try {
                        try {
                            w4g w4gVar = jc4Var2.e;
                            w4gVar.getClass();
                            try {
                                k96 k96Var = (k96) w4gVar.o;
                                if (k96Var != null) {
                                    GLES20.glDeleteProgram(k96Var.a);
                                    gt0.g();
                                }
                            } catch (GlUtil$GlException e) {
                                ez3.B("Error releasing GL Program", e);
                            }
                            jc4Var2.i.d();
                            EGLDisplay eGLDisplay = jc4Var2.m;
                            EGLSurface eGLSurface = jc4Var2.n;
                            if (eGLDisplay != null && eGLSurface != null) {
                                EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
                                gt0.f("Error destroying surface");
                            }
                            EGLDisplay eGLDisplay2 = jc4Var2.m;
                            eGLDisplay2.getClass();
                            h96Var2.v(eGLDisplay2);
                            return;
                        } catch (Throwable th) {
                            try {
                                EGLDisplay eGLDisplay3 = jc4Var2.m;
                                eGLDisplay3.getClass();
                                h96Var2.v(eGLDisplay3);
                            } catch (GlUtil$GlException e2) {
                                ez3.B("Error releasing GL objects", e2);
                            }
                            throw th;
                        }
                    } catch (GlUtil$GlException e3) {
                        ez3.B("Error releasing GL resources", e3);
                        EGLDisplay eGLDisplay4 = jc4Var2.m;
                        eGLDisplay4.getClass();
                        h96Var2.v(eGLDisplay4);
                        return;
                    }
                } catch (GlUtil$GlException e4) {
                    ez3.B("Error releasing GL objects", e4);
                    return;
                }
            default:
                this.b.b();
                return;
        }
    }
}
