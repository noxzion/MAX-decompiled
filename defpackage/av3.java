package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.CancellationSignal;
import android.view.Surface;
import java.util.List;
import ru.ok.android.webrtc.opengl.CallOpenGLContext$CallOpenGLContextGLException;

/* loaded from: classes.dex */
public final class av3 extends b97 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ av3(Object obj, int i, Object obj2) {
        super(1);
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        EGLDisplay eGLDisplay;
        EGLConfig eGLConfig;
        switch (this.a) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) this.b;
                if (cancellationSignal != null) {
                    cancellationSignal.cancel();
                }
                ((g37) this.c).cancel(null);
                return jue.a;
            case 1:
                agd agdVar = (agd) obj;
                oj1 oj1Var = (oj1) this.b;
                boolean zA = oj1Var.b.a.a();
                w2d w2dVar = (w2d) this.c;
                pe1 pe1Var = oj1Var.b;
                if (zA || hhd.f(pe1Var.k, w2dVar)) {
                    nu7 nu7Var = agdVar.a;
                    pe1Var.g(w2dVar, (List) nu7Var.a);
                    for (ie1 ie1Var : (List) nu7Var.b) {
                        oj1Var.e.n.onStateChanged(ie1Var.b, ie1Var);
                    }
                }
                return jue.a;
            case 2:
                ((pe0) this.b).d.b((xwb) this.c, "P2PNetworkStatusReporter", (String) obj);
                return jue.a;
            default:
                rc1 rc1Var = (rc1) obj;
                sc1 sc1Var = (sc1) this.b;
                rc1Var.e(sc1Var.a);
                Surface surface = (Surface) this.c;
                EGLSurface eGLSurfaceEglCreateWindowSurface = null;
                if (surface.isValid() && (eGLDisplay = rc1Var.e) != null && (eGLConfig = rc1Var.f) != null) {
                    eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, new int[]{12344}, 0);
                    if (eGLSurfaceEglCreateWindowSurface == EGL14.EGL_NO_SURFACE) {
                        throw new CallOpenGLContext$CallOpenGLContextGLException(EGL14.eglGetError(), "createSurface()");
                    }
                    rc1Var.b(eGLSurfaceEglCreateWindowSurface);
                    GLES20.glPixelStorei(3317, 1);
                    rc1Var.a.log(rc1Var.j, wn6.h(rc1.l.incrementAndGet(), "Surface created, total count is "));
                }
                sc1Var.a = eGLSurfaceEglCreateWindowSurface;
                return jue.a;
        }
    }
}
