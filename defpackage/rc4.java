package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.util.SparseArray;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class rc4 implements m4f {
    public static final /* synthetic */ int s = 0;
    public final Context a;
    public final h96 b;
    public final EGLDisplay c;
    public final ny6 d;
    public final ew0 e;
    public final l4f f;
    public final Executor g;
    public final boolean h;
    public final tg5 i;
    public final ga3 k;
    public jn l;
    public boolean m;
    public final z23 p;
    public volatile bz5 q;
    public volatile boolean r;
    public final ArrayList n = new ArrayList();
    public final Object o = new Object();
    public final ArrayList j = new ArrayList();

    static {
        g78.a("media3.effect");
    }

    public rc4(Context context, h96 h96Var, EGLDisplay eGLDisplay, ny6 ny6Var, ew0 ew0Var, l4f l4fVar, Executor executor, tg5 tg5Var, boolean z, z23 z23Var) {
        this.a = context;
        this.b = h96Var;
        this.c = eGLDisplay;
        this.d = ny6Var;
        this.e = ew0Var;
        this.f = l4fVar;
        this.g = executor;
        this.h = z;
        this.p = z23Var;
        this.i = tg5Var;
        ga3 ga3Var = new ga3(false, 1);
        this.k = ga3Var;
        ga3Var.g();
        tg5Var.A = new nc4(this, executor, l4fVar, ew0Var);
    }

    public final void a(jn jnVar, boolean z) throws VideoFrameProcessingException {
        z23 z23Var;
        char c;
        SparseArray sparseArray;
        Executor executor;
        int i;
        String strGlGetString;
        na4 na4VarK;
        boolean z2;
        jn jnVar2 = jnVar;
        z23 z23Var2 = ((bz5) jnVar2.o).a;
        if (z23.g(z23Var2)) {
            oyb.d(z23Var2.a == 6);
        }
        boolean zG = z23.g(z23Var2);
        z23 z23Var3 = this.p;
        if (zG || z23.g(z23Var3)) {
            try {
                EGL14.eglQueryContext(EGL14.eglGetDisplay(0), EGL14.eglGetCurrentContext(), 12440, new int[1], 0);
                gt0.g();
                if (r5[0] != 3) {
                    throw new VideoFrameProcessingException("OpenGL ES 3.0 context support is required for HDR input or output.");
                }
            } catch (GlUtil$GlException e) {
                throw VideoFrameProcessingException.a(e);
            }
        }
        oyb.d(z23Var2.e());
        oyb.d(z23Var2.c != 1);
        oyb.d(z23Var3.e());
        int i2 = z23Var3.c;
        oyb.d(i2 != 1);
        if (z23.g(z23Var2) != z23.g(z23Var3)) {
            int i3 = z23Var2.a;
            int i4 = z23Var3.a;
            oyb.d((i3 == 6 && i4 != 6 && z23.g(z23Var2) && (i2 == 10 || i2 == 3)) || (z23Var2.equals(z23.i) && i4 == 6 && z23.g(z23Var3)));
        }
        ArrayList arrayList = this.n;
        Executor executor2 = this.g;
        ny6 ny6Var = this.d;
        List list = (List) jnVar2.c;
        if (z || !arrayList.equals(list)) {
            ArrayList arrayList2 = this.j;
            if (!arrayList2.isEmpty()) {
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    ((o96) arrayList2.get(i5)).release();
                }
                arrayList2.clear();
            }
            char c2 = 4;
            ts6 ts6Var = new ts6(4);
            ts6 ts6Var2 = new ts6(4);
            ts6 ts6Var3 = new ts6(4);
            int i6 = 0;
            while (i6 < list.size()) {
                uw7 uw7Var = (uw7) list.get(i6);
                oyb.c("DefaultVideoFrameProcessor only supports GlEffects", uw7Var instanceof uw7);
                if (uw7Var instanceof uw7) {
                    ts6Var2.a(uw7Var);
                    z23Var = z23Var3;
                    c = c2;
                } else {
                    e8c e8cVarJ = ts6Var2.j();
                    e8c e8cVarJ2 = ts6Var3.j();
                    boolean zG2 = z23.g(z23Var3);
                    boolean zIsEmpty = e8cVarJ.isEmpty();
                    z23Var = z23Var3;
                    Context context = this.a;
                    if (zIsEmpty && e8cVarJ2.isEmpty()) {
                        c = 4;
                    } else {
                        ts6Var.a(na4.h(context, e8cVarJ, e8cVarJ2, zG2));
                        c = 4;
                        ts6Var2 = new ts6(4);
                        ts6Var3 = new ts6(4);
                    }
                    uw7 uw7Var2 = uw7Var;
                    uw7Var2.getClass();
                    ts6Var.a(na4.h(context, ws6.n(uw7Var2), e8c.X, zG2));
                }
                i6++;
                c2 = c;
                z23Var3 = z23Var;
            }
            e8c e8cVarJ3 = ts6Var2.j();
            e8c e8cVarJ4 = ts6Var3.j();
            tg5 tg5Var = this.i;
            ArrayList arrayList3 = tg5Var.b;
            arrayList3.clear();
            arrayList3.addAll(e8cVarJ3);
            ArrayList arrayList4 = tg5Var.c;
            arrayList4.clear();
            arrayList4.addAll(e8cVarJ4);
            tg5Var.B = true;
            arrayList2.addAll(ts6Var.j());
            ny6Var.j = (o96) gwf.s(arrayList2, tg5Var);
            ArrayList arrayList5 = new ArrayList(arrayList2);
            arrayList5.add(tg5Var);
            int i7 = 0;
            while (i7 < arrayList5.size() - 1) {
                o96 o96Var = (o96) arrayList5.get(i7);
                i7++;
                o96 o96Var2 = (o96) arrayList5.get(i7);
                w4g w4gVar = new w4g(this.b, o96Var, o96Var2, this.e);
                o96Var.f(w4gVar);
                l4f l4fVar = this.f;
                Objects.requireNonNull(l4fVar);
                o96Var.e(executor2, new kc4(l4fVar, 0));
                o96Var2.g(w4gVar);
            }
            arrayList.clear();
            arrayList.addAll(list);
        }
        oyb.l(ny6Var.j);
        SparseArray sparseArray2 = ny6Var.g;
        int i8 = jnVar2.b;
        oyb.j("Input type not registered: " + i8, oze.l(sparseArray2, i8));
        int i9 = 0;
        while (true) {
            int size = sparseArray2.size();
            bz5 bz5Var = (bz5) jnVar2.o;
            if (i9 >= size) {
                v2 v2Var = ny6Var.k;
                v2Var.getClass();
                v2Var.w(bz5Var);
                this.k.g();
                executor2.execute(new dr1(this, 26, jnVar));
                return;
            }
            int iKeyAt = sparseArray2.keyAt(i9);
            my6 my6Var = (my6) sparseArray2.get(iKeyAt);
            if (iKeyAt == i8) {
                z23 z23Var4 = my6Var.c;
                v2 v2Var2 = my6Var.a;
                if (z23Var4 == null || !bz5Var.a.equals(z23Var4)) {
                    z23 z23Var5 = bz5Var.a;
                    int i10 = ny6Var.h;
                    sparseArray = sparseArray2;
                    z23 z23Var6 = ny6Var.b;
                    Context context2 = ny6Var.a;
                    executor = executor2;
                    if (i8 == 1) {
                        e8c e8cVar = na4.v;
                        boolean zG3 = z23.g(z23Var5);
                        k96 k96VarJ = na4.j(context2, zG3 ? "shaders/vertex_shader_transformation_es3.glsl" : "shaders/vertex_shader_transformation_es2.glsl", zG3 ? "shaders/fragment_shader_transformation_external_yuv_es3.glsl" : "shaders/fragment_shader_transformation_sdr_external_es2.glsl");
                        if (zG3) {
                            if (oze.a(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
                                try {
                                    EGLDisplay eGLDisplayX = gt0.x();
                                    EGLContext eGLContextL = gt0.l(EGL14.EGL_NO_CONTEXT, eGLDisplayX, 2, gt0.b);
                                    gt0.m(eGLContextL, eGLDisplayX);
                                    strGlGetString = GLES20.glGetString(7939);
                                    gt0.r(eGLContextL, eGLDisplayX);
                                } catch (GlUtil$GlException unused) {
                                }
                            } else {
                                strGlGetString = GLES20.glGetString(7939);
                            }
                            if (strGlGetString == null || !strGlGetString.contains("GL_EXT_YUV_target")) {
                                break;
                            }
                            k96VarJ.p("uYuvToRgbColorTransform", z23Var5.b == 1 ? na4.w : na4.x);
                            k96VarJ.t(z23Var5.c, "uInputColorTransfer");
                            k96VarJ.t(z23Var6.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
                        }
                        k96VarJ.b = ny6Var.i;
                        na4VarK = na4.k(k96VarJ, z23Var5, z23Var6, i10, e8c.X);
                    } else {
                        if (i8 != 2 && i8 != 3) {
                            throw new VideoFrameProcessingException(wn6.h(i8, "Unsupported input type "));
                        }
                        e8c e8cVar2 = na4.v;
                        oyb.k(z23Var5.c != 2 || i8 == 2);
                        boolean zG4 = z23.g(z23Var5);
                        boolean z3 = i8 == 2 && z23Var6.a == 6;
                        k96 k96VarJ2 = na4.j(context2, (zG4 || z3) ? "shaders/vertex_shader_transformation_es3.glsl" : "shaders/vertex_shader_transformation_es2.glsl", z3 ? "shaders/fragment_shader_transformation_ultra_hdr_es3.glsl" : zG4 ? "shaders/fragment_shader_transformation_hdr_internal_es3.glsl" : "shaders/fragment_shader_transformation_sdr_internal_es2.glsl");
                        if (!z3) {
                            int i11 = z23Var5.c;
                            if (!zG4 && i11 != 2) {
                                if (i11 != 3) {
                                    z2 = false;
                                }
                                oyb.d(z2);
                                k96VarJ2.t(i11, "uInputColorTransfer");
                            }
                            z2 = true;
                            oyb.d(z2);
                            k96VarJ2.t(i11, "uInputColorTransfer");
                        }
                        if (zG4) {
                            k96VarJ2.t(z23Var6.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
                        }
                        e8c e8cVarN = e8c.X;
                        if (i8 == 2) {
                            e8cVarN = ws6.n(new ma4());
                        }
                        na4VarK = na4.k(k96VarJ2, z23Var5, z23Var6, i10, e8cVarN);
                    }
                    na4VarK.e = ny6Var.f;
                    na4VarK.d = ny6Var.e;
                    u65 u65Var = my6Var.b;
                    if (u65Var != null) {
                        ((na4) u65Var).release();
                    }
                    my6Var.b = na4VarK;
                    v2Var2.y(na4VarK);
                    na4VarK.g(v2Var2);
                    my6Var.c = bz5Var.a;
                } else {
                    sparseArray = sparseArray2;
                    executor = executor2;
                }
                u65 u65Var2 = my6Var.b;
                u65Var2.getClass();
                o96 o96Var3 = ny6Var.j;
                ew0 ew0Var = ny6Var.d;
                xp0 xp0Var = new xp0();
                xp0Var.b = new w4g(ny6Var.c, (na4) u65Var2, o96Var3, ew0Var);
                my6Var.d = xp0Var;
                Object obj = my6Var.b;
                obj.getClass();
                ((lh0) obj).c = xp0Var;
                xp0 xp0Var2 = my6Var.d;
                if (xp0Var2 != null) {
                    xp0Var2.a = true;
                }
                o96 o96Var4 = ny6Var.j;
                xp0Var2.getClass();
                o96Var4.g(xp0Var2);
                ny6Var.k = v2Var2;
                i = 1;
            } else {
                sparseArray = sparseArray2;
                executor = executor2;
                xp0 xp0Var3 = my6Var.d;
                if (xp0Var3 != null) {
                    xp0Var3.a = false;
                }
                i = 1;
            }
            i9 += i;
            jnVar2 = jnVar;
            sparseArray2 = sparseArray;
            executor2 = executor;
        }
        throw new VideoFrameProcessingException("The EXT_YUV_target extension is required for HDR editing input.");
    }

    public final boolean b() {
        oyb.k(!this.r);
        oyb.m(this.q, "registerInputStream must be called before registering input frames");
        if (!this.k.e()) {
            return false;
        }
        v2 v2Var = this.d.k;
        oyb.l(v2Var);
        v2Var.s(this.q);
        return true;
    }

    public final void c(int i, List list, bz5 bz5Var) {
        bz5 bz5Var2;
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalArgumentException(String.valueOf(i));
        }
        LinkedHashMap linkedHashMap = b24.a;
        synchronized (b24.class) {
        }
        float f = bz5Var.d;
        if (f > 1.0f) {
            bz5Var2 = new bz5(bz5Var.a, (int) (bz5Var.b * f), bz5Var.c, 1.0f, bz5Var.e);
        } else if (f < 1.0f) {
            bz5Var2 = new bz5(bz5Var.a, bz5Var.b, (int) (bz5Var.c / f), 1.0f, bz5Var.e);
        } else {
            bz5Var2 = bz5Var;
        }
        this.q = bz5Var2;
        try {
            this.k.a();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.g.execute(new dr1(this, 27, e));
        }
        synchronized (this.o) {
            try {
                jn jnVar = new jn(i, list, bz5Var);
                if (this.m) {
                    this.l = jnVar;
                    this.k.c();
                    v2 v2Var = this.d.k;
                    oyb.l(v2Var);
                    v2Var.z();
                } else {
                    this.m = true;
                    this.k.c();
                    this.e.v(new lc4(this, jnVar, 0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        try {
            this.e.t(new mc4(2, this));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    public final void e(p4e p4eVar) {
        tg5 tg5Var = this.i;
        tg5Var.getClass();
        try {
            tg5Var.i.o(new my1(tg5Var, 2, p4eVar));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            tg5Var.j.execute(new ii4(tg5Var, 25, e));
        }
    }

    public final void f() {
        b24.a();
        oyb.k(!this.r);
        this.r = true;
        v2 v2Var = this.d.k;
        v2Var.getClass();
        v2Var.z();
    }
}
