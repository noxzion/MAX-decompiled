package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.GlRectDrawer;
import org.webrtc.RendererCommon;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;
import org.webrtc.VideoFrameDrawer;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;
import ru.ok.android.webrtc.opengl.CallOpenGLContext$CallOpenGLContextNotInitialized;

/* loaded from: classes2.dex */
public final class tc1 {
    public final xwb a;
    public final EglBase.Context b;
    public final re c;
    public final String d;
    public final rc1 e;
    public final Matrix f;
    public final VideoFrameDrawer g;
    public final GlRectDrawer h;
    public final ArrayList i;

    public tc1(xwb xwbVar, EglBase.Context context, int[] iArr, String str) {
        this.a = xwbVar;
        this.b = context;
        this.d = rf0.h("CallOpenGL_renderer_", str);
        rc1 rc1Var = new rc1(xwbVar, ((EglBase14.Context) context).getRawContext(), iArr, new h87(1, this, tc1.class, "onReleaseContext", "onReleaseContext(Lru/ok/android/webrtc/opengl/CallOpenGLContext;)V", 0, 25), str);
        this.e = rc1Var;
        this.f = new Matrix();
        this.g = new VideoFrameDrawer();
        this.h = new GlRectDrawer();
        this.i = new ArrayList();
        re reVar = new re(7, this);
        try {
            rc1Var.k.postDelayed(reVar, MultiFileUploader.UPLOAD_NEXT_INTERVAL);
        } catch (IllegalStateException e) {
            rc1Var.a.reportException(rc1Var.j, "OpenGL tread died, is it fine?", e);
        }
        this.c = reVar;
    }

    public final void a() {
        rc1 rc1Var = this.e;
        rc1Var.a.log(rc1Var.j, "Release requested");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (rc1Var.h) {
            if (rc1Var.i) {
                rc1Var.i = false;
                rc1Var.k.postAtFrontOfQueue(new c(rc1Var, 15, countDownLatch));
                rc1Var.a.log(rc1Var.j, "Release action submitted");
            } else {
                rc1Var.a.log(rc1Var.j, "Already released, ignore");
                countDownLatch.countDown();
            }
        }
        ThreadUtils.awaitUninterruptibly(countDownLatch);
    }

    public final void b(rc1 rc1Var, um1 um1Var, VideoFrame videoFrame, xf1 xf1Var) {
        EGLSurface eGLSurface = um1Var.a;
        if (eGLSurface == null || eGLSurface.equals(EGL14.EGL_NO_SURFACE)) {
            return;
        }
        long jNanoTime = System.nanoTime();
        rc1Var.b(eGLSurface);
        rc1.a("makeCurrent()");
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        Matrix matrix = this.f;
        matrix.reset();
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preScale(xf1Var.c ? -1.0f : 1.0f, 1.0f);
        matrix.preScale(xf1Var.a, xf1Var.b);
        matrix.preTranslate(-0.5f, -0.5f);
        RendererCommon.GlDrawer glDrawer = um1Var.k;
        if (glDrawer == null) {
            glDrawer = this.h;
        }
        RendererCommon.GlDrawer glDrawer2 = glDrawer;
        EGLDisplay eGLDisplay = rc1Var.e;
        if (eGLDisplay == null) {
            throw new CallOpenGLContext$CallOpenGLContextNotInitialized();
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(eGLDisplay, eGLSurface, 12375, iArr, 0);
        int i = iArr[0];
        EGLDisplay eGLDisplay2 = rc1Var.e;
        if (eGLDisplay2 == null) {
            throw new CallOpenGLContext$CallOpenGLContextNotInitialized();
        }
        int[] iArr2 = new int[1];
        EGL14.eglQuerySurface(eGLDisplay2, eGLSurface, 12374, iArr2, 0);
        this.g.drawFrame(videoFrame, glDrawer2, matrix, 0, 0, i, iArr2[0]);
        rc1.a("drawFrame()");
        long jNanoTime2 = System.nanoTime();
        EGLDisplay eGLDisplay3 = rc1Var.e;
        if (eGLDisplay3 == null) {
            throw new CallOpenGLContext$CallOpenGLContextNotInitialized();
        }
        EGL14.eglSwapBuffers(eGLDisplay3, eGLSurface);
        rc1.a("swapBuffers()");
        long jNanoTime3 = System.nanoTime();
        vm1 vm1Var = um1Var.l;
        vm1Var.h += jNanoTime3 - jNanoTime;
        vm1Var.i += jNanoTime3 - jNanoTime2;
        rc1.a("swapBuffers()");
    }
}
