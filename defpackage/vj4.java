package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Property;
import android.util.Size;
import android.view.GestureDetector;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.chatmedia.viewer.video.VideoViewerWidget;
import org.webrtc.EglBase;

/* loaded from: classes.dex */
public class vj4 implements ine {
    public final /* synthetic */ int a;
    public int b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;

    public vj4(final Context context, nva nvaVar, q6e q6eVar, ygd ygdVar) {
        this.a = 0;
        this.c = nvaVar;
        this.d = q6eVar;
        this.e = ygdVar;
        jn jnVar = new jn(context);
        this.f = jnVar;
        jn jnVar2 = new jn(context);
        this.g = jnVar2;
        this.h = new GestureDetector(context, new tz(7, this));
        this.i = new gz3(3, this);
        this.j = new Rect();
        this.b = a24.X(92 * dh4.c().getDisplayMetrics().density);
        final int i = 0;
        this.k = ez3.O(3, new s16(this) { // from class: tj4
            public final /* synthetic */ vj4 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return this.b.f(context, true);
                    default:
                        return this.b.f(context, false);
                }
            }
        });
        final int i2 = 1;
        this.l = ez3.O(3, new s16(this) { // from class: tj4
            public final /* synthetic */ vj4 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return this.b.f(context, true);
                    default:
                        return this.b.f(context, false);
                }
            }
        });
        jnVar2.c = new e3(this);
        jnVar.c = new x3a(11, this);
    }

    public static final void a(vj4 vj4Var, boolean z, int i) {
        TextView textView;
        gz3 gz3Var = (gz3) vj4Var.i;
        tg0 tg0Var = new tg0(3, gz3Var);
        FrameLayout frameLayout = (FrameLayout) vj4Var.c;
        frameLayout.removeCallbacks(tg0Var);
        String string = frameLayout.getContext().getString(b2a.c, Integer.valueOf(i));
        if (z) {
            vj4Var.m = c(vj4Var.k(), (Animator) vj4Var.m);
            ek8.d(frameLayout, vj4Var.k(), -1);
            View childAt = vj4Var.k().getChildAt(0);
            textView = childAt instanceof TextView ? (TextView) childAt : null;
            if (textView != null) {
                textView.setText(string);
            }
            vj4Var.m = b(vj4Var.k(), (Animator) vj4Var.m);
        } else {
            vj4Var.n = c(vj4Var.m(), (Animator) vj4Var.n);
            ek8.d(frameLayout, vj4Var.m(), -1);
            View childAt2 = vj4Var.m().getChildAt(0);
            textView = childAt2 instanceof TextView ? (TextView) childAt2 : null;
            if (textView != null) {
                textView.setText(string);
            }
            vj4Var.n = b(vj4Var.m(), (Animator) vj4Var.n);
        }
        k7f k7fVar = (k7f) ((s16) vj4Var.d).invoke();
        if (k7fVar == null) {
            udd.q(vj4.class.getName(), "Media viewer. Can't seek by double tap because player is null");
            return;
        }
        long jF0 = k7fVar.F0();
        long j = 10000;
        long j2 = z ? jF0 + j : jF0 - j;
        long jG0 = k7fVar.G0();
        if (j2 > jG0) {
            vj4Var.d();
            j2 = jG0;
        }
        if (j2 < 0) {
            vj4Var.d();
            j2 = 0;
        }
        n45 n45Var = k7fVar.o;
        if ((n45Var.getPlaybackState() == 3 && !n45Var.u()) || n45Var.getPlaybackState() == 1) {
            ygd ygdVar = (ygd) vj4Var.e;
            ygdVar.getClass();
            k77[] k77VarArr = VideoViewerWidget.y0;
            i9f i9fVarN0 = ((VideoViewerWidget) ygdVar.a).n0();
            if (i9fVarN0 != null) {
                ChatMediaViewerScreen chatMediaViewerScreen = (ChatMediaViewerScreen) i9fVarN0;
                cw6 cw6VarY0 = chatMediaViewerScreen.y0();
                k7f k7fVarZ0 = chatMediaViewerScreen.z0();
                cw6VarY0.c(j2, k7fVarZ0.Z != null ? k7fVarZ0.o.e0() : 0L, chatMediaViewerScreen.z0().G0());
            }
        }
        k7fVar.I0(j2);
        frameLayout.postDelayed(new tg0(4, gz3Var), 600L);
    }

    public static Animator b(ViewGroup viewGroup, Animator animator) {
        if (viewGroup.getVisibility() == 0 && animator != null && animator.isRunning()) {
            return animator;
        }
        if (animator != null) {
            animator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) View.ALPHA, viewGroup.getAlpha(), 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.addListener(new uj4(viewGroup, 0));
        objectAnimatorOfFloat.start();
        return objectAnimatorOfFloat;
    }

    public static Animator c(ViewGroup viewGroup, Animator animator) {
        if (viewGroup.getVisibility() != 0) {
            return animator;
        }
        if (animator != null && animator.isRunning()) {
            return animator;
        }
        if (animator != null) {
            animator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) View.ALPHA, viewGroup.getAlpha(), 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.addListener(new uj4(viewGroup, 1));
        objectAnimatorOfFloat.start();
        return objectAnimatorOfFloat;
    }

    public void d() {
        if (k().getVisibility() == 0) {
            this.m = c(k(), (Animator) this.m);
        }
        if (m().getVisibility() == 0) {
            this.n = c(m(), (Animator) this.n);
        }
        ((jn) this.f).b = 0;
        ((jn) this.g).b = 0;
    }

    public void e() {
        int iT = hr1.t(this.b);
        if (iT == 0 || iT == 1) {
            u();
            return;
        }
        if (iT == 2 || iT == 3) {
            this.b = 3;
        } else {
            if (iT == 4) {
                return;
            }
            throw new IllegalStateException("State " + sxe.u(this.b) + " is not handled");
        }
    }

    public FrameLayout f(Context context, boolean z) {
        FrameLayout frameLayout = new FrameLayout(context);
        int i = z ? 8388629 : 8388627;
        int i2 = this.b;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2, i);
        if (z) {
            layoutParams.rightMargin = a24.X(24 * dh4.c().getDisplayMetrics().density);
        } else {
            layoutParams.leftMargin = a24.X(24 * dh4.c().getDisplayMetrics().density);
        }
        frameLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        nte.D.b(textView, yq4.b);
        textView.setTextColor(-855638017);
        Drawable drawableB = gq3.b(textView.getContext(), z ? z1a.a : z1a.b);
        js.D(drawableB, -855638017);
        ArrayList arrayList = tge.a;
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, drawableB, (Drawable) null, (Drawable) null);
        frameLayout.addView(textView);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setTint(-1728053248);
        frameLayout.setBackground(shapeDrawable);
        frameLayout.setVisibility(8);
        return frameLayout;
    }

    public void g(zq4 zq4Var, nxc nxcVar) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize((EGLDisplay) this.f, iArr, 0, iArr, 1)) {
            this.f = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        if (nxcVar != null) {
            String str = iArr[0] + "." + iArr[1];
            if (str == null) {
                throw new NullPointerException("Null eglVersion");
            }
            nxcVar.b = str;
        }
        int i = zq4Var.a() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig((EGLDisplay) this.f, new int[]{12324, i, 12323, i, 12322, i, 12321, zq4Var.a() ? 2 : 8, 12325, 0, 12326, 0, 12352, zq4Var.a() ? 64 : 4, EglBase.EGL_RECORDABLE_ANDROID, zq4Var.a() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext((EGLDisplay) this.f, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, zq4Var.a() ? 3 : 2, 12344}, 0);
        w36.a("eglCreateContext");
        this.i = eGLConfig;
        this.g = eGLContextEglCreateContext;
        EGL14.eglQueryContext((EGLDisplay) this.f, eGLContextEglCreateContext, 12440, new int[1], 0);
    }

    public da0 h(Surface surface) {
        try {
            EGLDisplay eGLDisplay = (EGLDisplay) this.f;
            EGLConfig eGLConfig = (EGLConfig) this.i;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceH = w36.h(eGLDisplay, eGLConfig, surface, (int[]) this.h);
            EGLDisplay eGLDisplay2 = (EGLDisplay) this.f;
            int[] iArr = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceH, 12375, iArr, 0);
            int i = iArr[0];
            int[] iArr2 = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceH, 12374, iArr2, 0);
            Size size = new Size(i, iArr2[0]);
            return new da0(eGLSurfaceH, size.getWidth(), size.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e) {
            e.getMessage();
            return null;
        }
    }

    public void i() {
        EGLDisplay eGLDisplay = (EGLDisplay) this.f;
        EGLConfig eGLConfig = (EGLConfig) this.i;
        Objects.requireNonNull(eGLConfig);
        int[] iArr = w36.a;
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        w36.a("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface == null) {
            throw new IllegalStateException("surface was null");
        }
        this.j = eGLSurfaceEglCreatePbufferSurface;
    }

    public yia j(zq4 zq4Var) {
        w36.d((AtomicBoolean) this.c, false);
        try {
            g(zq4Var, null);
            i();
            o((EGLSurface) this.j);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString((EGLDisplay) this.f, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new yia(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e) {
            e.getMessage();
            return new yia("", "");
        } finally {
            r();
        }
    }

    public ViewGroup k() {
        return (ViewGroup) ((t97) this.k).getValue();
    }

    public da0 l(Surface surface) {
        HashMap map = (HashMap) this.d;
        e07.p("The surface is not registered.", map.containsKey(surface));
        da0 da0Var = (da0) map.get(surface);
        Objects.requireNonNull(da0Var);
        return da0Var;
    }

    public ViewGroup m() {
        return (ViewGroup) ((t97) this.l).getValue();
    }

    public m90 n(zq4 zq4Var, Map map) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        w36.d(atomicBoolean, false);
        nxc nxcVar = new nxc();
        nxcVar.a = "0.0";
        nxcVar.b = "0.0";
        nxcVar.c = "";
        nxcVar.o = "";
        try {
            if (zq4Var.a()) {
                yia yiaVarJ = j(zq4Var);
                String str = (String) yiaVarJ.a;
                str.getClass();
                String str2 = (String) yiaVarJ.b;
                str2.getClass();
                if (!str.contains("GL_EXT_YUV_target")) {
                    zq4Var = zq4.d;
                }
                int[] iArr = w36.a;
                if (zq4Var.a == 3 && str2.contains("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                    iArr = w36.b;
                }
                this.h = iArr;
                nxcVar.c = str;
                nxcVar.o = str2;
            }
            g(zq4Var, nxcVar);
            i();
            o((EGLSurface) this.j);
            String strI = w36.i();
            if (strI == null) {
                throw new NullPointerException("Null glVersion");
            }
            nxcVar.a = strI;
            this.l = w36.f(zq4Var, map);
            int iG = w36.g();
            this.b = iG;
            v(iG);
            this.e = Thread.currentThread();
            atomicBoolean.set(true);
            String strG = ((String) nxcVar.a) == null ? " glVersion" : "";
            if (((String) nxcVar.b) == null) {
                strG = strG.concat(" eglVersion");
            }
            if (((String) nxcVar.c) == null) {
                strG = hr1.g(strG, " glExtensions");
            }
            if (((String) nxcVar.o) == null) {
                strG = hr1.g(strG, " eglExtensions");
            }
            if (strG.isEmpty()) {
                return new m90((String) nxcVar.a, (String) nxcVar.b, (String) nxcVar.c, (String) nxcVar.o);
            }
            throw new IllegalStateException("Missing required properties:".concat(strG));
        } catch (IllegalArgumentException | IllegalStateException e) {
            r();
            throw e;
        }
    }

    public void o(EGLSurface eGLSurface) {
        ((EGLDisplay) this.f).getClass();
        ((EGLContext) this.g).getClass();
        if (!EGL14.eglMakeCurrent((EGLDisplay) this.f, eGLSurface, eGLSurface, (EGLContext) this.g)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public void p(Surface surface) {
        w36.d((AtomicBoolean) this.c, true);
        w36.c((Thread) this.e);
        HashMap map = (HashMap) this.d;
        if (map.containsKey(surface)) {
            return;
        }
        map.put(surface, w36.j);
    }

    public void q() {
        if (((AtomicBoolean) this.c).getAndSet(false)) {
            w36.c((Thread) this.e);
            r();
        }
    }

    public void r() {
        Iterator it = ((Map) this.l).values().iterator();
        while (it.hasNext()) {
            GLES20.glDeleteProgram(((u36) it.next()).a);
        }
        this.l = Collections.emptyMap();
        this.m = null;
        if (!Objects.equals((EGLDisplay) this.f, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = (EGLDisplay) this.f;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            HashMap map = (HashMap) this.d;
            for (da0 da0Var : map.values()) {
                if (!Objects.equals(da0Var.a, EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface((EGLDisplay) this.f, da0Var.a)) {
                    try {
                        w36.a("eglDestroySurface");
                    } catch (IllegalStateException e) {
                        e.toString();
                    }
                }
            }
            map.clear();
            if (!Objects.equals((EGLSurface) this.j, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface((EGLDisplay) this.f, (EGLSurface) this.j);
                this.j = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals((EGLContext) this.g, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext((EGLDisplay) this.f, (EGLContext) this.g);
                this.g = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate((EGLDisplay) this.f);
            this.f = EGL14.EGL_NO_DISPLAY;
        }
        this.i = null;
        this.b = -1;
        this.n = t36.a;
        this.k = null;
        this.e = null;
    }

    public void s(Surface surface, boolean z) {
        if (((Surface) this.k) == surface) {
            this.k = null;
            o((EGLSurface) this.j);
        }
        HashMap map = (HashMap) this.d;
        da0 da0Var = z ? (da0) map.remove(surface) : (da0) map.put(surface, w36.j);
        if (da0Var == null || da0Var == w36.j) {
            return;
        }
        try {
            EGL14.eglDestroySurface((EGLDisplay) this.f, da0Var.a);
        } catch (RuntimeException e) {
            e.getMessage();
        }
    }

    public void t(long j, float[] fArr, Surface surface) {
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
            int i = da0VarL.b;
            int i2 = da0VarL.c;
            GLES20.glViewport(0, 0, i, i2);
            GLES20.glScissor(0, 0, i, i2);
        }
        u36 u36Var = (u36) this.m;
        u36Var.getClass();
        if (u36Var instanceof v36) {
            GLES20.glUniformMatrix4fv(((v36) u36Var).f, 1, false, fArr, 0);
            w36.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        w36.b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID((EGLDisplay) this.f, eGLSurface, j);
        if (EGL14.eglSwapBuffers((EGLDisplay) this.f, eGLSurface)) {
            return;
        }
        Integer.toHexString(EGL14.eglGetError());
        s(surface, false);
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "VideoEncoderSession@" + hashCode() + " for " + Objects.toString((y4e) this.h, "SURFACE_REQUEST_NOT_CONFIGURED");
            default:
                return super.toString();
        }
    }

    public void u() {
        int iT = hr1.t(this.b);
        if (iT == 0) {
            this.b = 5;
            return;
        }
        if (iT != 1 && iT != 2 && iT != 3) {
            if (iT == 4) {
                return;
            }
            throw new IllegalStateException("State " + sxe.u(this.b) + " is not handled");
        }
        this.b = 5;
        ((sn1) this.n).b((xx4) this.f);
        this.h = null;
        xx4 xx4Var = (xx4) this.f;
        if (xx4Var == null) {
            ((sn1) this.l).b(null);
            return;
        }
        Objects.toString(xx4Var);
        xx4 xx4Var2 = (xx4) this.f;
        xx4Var2.getClass();
        xx4Var2.h.execute(new lx4(xx4Var2, 4));
        ((xx4) this.f).i.c(new pfe(9, this), (Executor) this.d);
        this.f = null;
    }

    public void v(int i) {
        u36 u36Var = (u36) ((Map) this.l).get((t36) this.n);
        if (u36Var == null) {
            throw new IllegalStateException("Unable to configure program for input format: " + ((t36) this.n));
        }
        if (((u36) this.m) != u36Var) {
            this.m = u36Var;
            u36Var.b();
            Objects.toString((t36) this.n);
            Objects.toString((u36) this.m);
        }
        GLES20.glActiveTexture(33984);
        w36.b("glActiveTexture");
        GLES20.glBindTexture(36197, i);
        w36.b("glBindTexture");
    }

    public vj4() {
        this.a = 1;
        this.c = new AtomicBoolean(false);
        this.d = new HashMap();
        this.f = EGL14.EGL_NO_DISPLAY;
        this.g = EGL14.EGL_NO_CONTEXT;
        this.h = w36.a;
        this.j = EGL14.EGL_NO_SURFACE;
        this.l = Collections.emptyMap();
        this.m = null;
        this.n = t36.a;
        this.b = -1;
    }

    public vj4(hs1 hs1Var, ryc rycVar, Executor executor) {
        this.a = 2;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.b = 1;
        this.k = new as6(1, new IllegalStateException("Cannot close the encoder before configuring."));
        this.l = null;
        this.m = new as6(1, new IllegalStateException("Cannot close the encoder before configuring."));
        this.n = null;
        this.c = executor;
        this.d = rycVar;
        this.e = hs1Var;
    }
}
