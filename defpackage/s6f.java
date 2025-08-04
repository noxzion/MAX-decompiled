package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Size;
import android.view.Surface;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.sdk.gl.effects.VideoMessageStencilHolder;
import one.me.sdk.gl.effects.objects.FrameBuffer;
import one.me.sdk.gl.effects.objects.OesToImage2dRenderer;
import one.me.sdk.gl.effects.objects.TrivialFragmentShader;

/* loaded from: classes2.dex */
public final class s6f extends vj4 {
    public final Size o;
    public final String p;
    public msd q;
    public OesToImage2dRenderer r;
    public TrivialFragmentShader s;
    public final float[] t;
    public long u;
    public int v;

    public s6f(Size size, zq4 zq4Var) {
        this.o = size;
        String name = s6f.class.getName();
        this.p = name;
        this.t = new float[16];
        this.v = -1;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "init, previewSize=" + size + ", dynamicRange=" + zq4Var, null);
        }
        n(zq4Var, Collections.emptyMap());
    }

    @Override // defpackage.vj4
    public final void q() {
        udd.T(this.p, "release", new Object[0]);
        TrivialFragmentShader trivialFragmentShader = this.s;
        if (trivialFragmentShader != null) {
            trivialFragmentShader.release();
        }
        this.s = null;
        OesToImage2dRenderer oesToImage2dRenderer = this.r;
        if (oesToImage2dRenderer != null) {
            oesToImage2dRenderer.release();
        }
        this.r = null;
        msd msdVar = this.q;
        if (msdVar != null) {
            udd.T(msdVar.d, "release", new Object[0]);
            msdVar.e.release();
            msdVar.f.release();
        }
        this.q = null;
        super.q();
    }

    public final void w(SurfaceTexture surfaceTexture, Surface surface, float[] fArr, boolean z) {
        FrameBuffer frameBuffer;
        TrivialFragmentShader trivialFragmentShader;
        da0 da0VarL = l(surface);
        if (da0VarL.equals(w36.j)) {
            da0VarL = h(surface);
            if (da0VarL == null) {
                return;
            } else {
                ((HashMap) this.d).put(surface, da0VarL);
            }
        }
        da0 da0Var = da0VarL;
        w36.d((AtomicBoolean) this.c, true);
        w36.c((Thread) this.e);
        int i = this.b;
        long timestamp = surfaceTexture.getTimestamp();
        msd msdVar = this.q;
        if (msdVar == null) {
            msdVar = new msd(this.o);
            this.q = msdVar;
        }
        msd msdVar2 = msdVar;
        OesToImage2dRenderer oesToImage2dRenderer = this.r;
        if (oesToImage2dRenderer == null) {
            oesToImage2dRenderer = new OesToImage2dRenderer();
            this.r = oesToImage2dRenderer;
        }
        TrivialFragmentShader trivialFragmentShader2 = this.s;
        if (trivialFragmentShader2 == null) {
            trivialFragmentShader2 = new TrivialFragmentShader(0, false);
            this.s = trivialFragmentShader2;
        }
        TrivialFragmentShader trivialFragmentShader3 = trivialFragmentShader2;
        long j = this.u;
        FrameBuffer frameBuffer2 = msdVar2.f;
        float[] fArr2 = this.t;
        if (timestamp == j && i == this.v && Arrays.equals(fArr, fArr2)) {
            frameBuffer = frameBuffer2;
            trivialFragmentShader = trivialFragmentShader3;
        } else {
            frameBuffer2.bind();
            GLES20.glViewport(0, 0, msdVar2.b, msdVar2.c);
            frameBuffer = frameBuffer2;
            trivialFragmentShader = trivialFragmentShader3;
            OesToImage2dRenderer.render$default(oesToImage2dRenderer, i, fArr, null, 4, null);
            frameBuffer.unbind();
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            this.u = timestamp;
            this.v = i;
        }
        int textureId = frameBuffer.getTextureId();
        Size size = msdVar2.a;
        int width = size.getWidth();
        int height = size.getHeight();
        VideoMessageStencilHolder videoMessageStencilHolder = msdVar2.e;
        int i2 = da0Var.b;
        int i3 = da0Var.c;
        videoMessageStencilHolder.render(textureId, width, height, i2, i3, !z, false);
        boolean zF = hhd.f((Surface) this.k, surface);
        EGLSurface eGLSurface = da0Var.a;
        if (!zF) {
            o(eGLSurface);
            this.k = surface;
        }
        GLES20.glViewport(0, 0, i2, i3);
        TrivialFragmentShader trivialFragmentShader4 = trivialFragmentShader;
        trivialFragmentShader4.setTextureId(frameBuffer.getTextureId());
        trivialFragmentShader4.render();
        EGLExt.eglPresentationTimeANDROID((EGLDisplay) this.f, eGLSurface, timestamp);
        if (EGL14.eglSwapBuffers((EGLDisplay) this.f, eGLSurface)) {
            return;
        }
        int iEglGetError = EGL14.eglGetError();
        iu7.f(16);
        udd.s(this.p, rf0.h("failed to swap buffers, error=0x", d8.F(16, iEglGetError & 4294967295L)), null);
        s(surface, false);
    }
}
