package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.util.Pair;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class tg5 implements o96, r96 {
    public nc4 A;
    public boolean B;
    public boolean C;
    public p4e D;
    public EGLSurface E;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final pv0 g;
    public final z23 h;
    public final ew0 i;
    public final Executor j;
    public final l4f k;
    public final bq0 m;
    public final xx n;
    public final xx o;
    public final q96 p;
    public final int q;
    public final boolean r;
    public int s;
    public int t;
    public int u;
    public int v;
    public na4 w;
    public boolean x;
    public gjd z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public m96 y = new bqc();
    public final ConcurrentLinkedQueue l = new ConcurrentLinkedQueue();

    public tg5(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, pv0 pv0Var, z23 z23Var, ew0 ew0Var, Executor executor, l4f l4fVar, q96 q96Var, int i, int i2, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = pv0Var;
        this.h = z23Var;
        this.i = ew0Var;
        this.j = executor;
        this.k = l4fVar;
        this.p = q96Var;
        this.q = i2;
        this.r = z;
        this.m = new bq0(z23.g(z23Var), i);
        this.n = new xx(i);
        this.o = new xx(i);
    }

    @Override // defpackage.o96
    public final void a(h96 h96Var, p96 p96Var, long j) {
        this.j.execute(new q50(this, j, 5));
        if (this.p != null) {
            oyb.k(this.m.f() > 0);
            k(h96Var, p96Var, j, j * 1000);
        } else {
            if (this.r) {
                k(h96Var, p96Var, j, j * 1000);
            } else {
                this.l.add(Pair.create(p96Var, Long.valueOf(j)));
            }
            this.y.i();
        }
    }

    @Override // defpackage.o96
    public final void b(p96 p96Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.o96
    public final void c() {
        if (!this.l.isEmpty()) {
            oyb.k(!this.r);
            this.x = true;
        } else {
            nc4 nc4Var = this.A;
            nc4Var.getClass();
            nc4Var.a();
            this.x = false;
        }
    }

    @Override // defpackage.r96
    public final void d(long j) {
        this.i.v(new fc4(this, j, 2));
    }

    @Override // defpackage.o96
    public final void e(Executor executor, kc4 kc4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.o96
    public final void f(w4g w4gVar) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.o96
    public final void flush() {
        bq0 bq0Var = this.m;
        int i = 0;
        q96 q96Var = this.p;
        if (q96Var != null) {
            ArrayDeque arrayDeque = (ArrayDeque) bq0Var.d;
            ArrayDeque arrayDeque2 = (ArrayDeque) bq0Var.e;
            arrayDeque.addAll(arrayDeque2);
            arrayDeque2.clear();
            xx xxVar = this.n;
            xxVar.b = 0;
            xxVar.c = -1;
            xxVar.o = 0;
            xx xxVar2 = this.o;
            xxVar2.b = 0;
            xxVar2.c = -1;
            xxVar2.o = 0;
        }
        this.l.clear();
        this.x = false;
        na4 na4Var = this.w;
        if (na4Var != null) {
            na4Var.flush();
        }
        this.y.p();
        while (true) {
            if (i >= (q96Var == null ? 1 : bq0Var.f())) {
                return;
            }
            this.y.i();
            i++;
        }
    }

    @Override // defpackage.o96
    public final void g(m96 m96Var) {
        this.y = m96Var;
        int i = 0;
        while (true) {
            if (i >= (this.p == null ? 1 : this.m.f())) {
                return;
            }
            m96Var.i();
            i++;
        }
    }

    public final synchronized na4 h(int i, int i2, int i3) {
        na4 na4VarI;
        try {
            ts6 ts6Var = new ts6(4);
            ts6Var.e(this.b);
            if (i != 0) {
                elc elcVar = new elc();
                float f = i % 360.0f;
                elcVar.a = f;
                if (f < 0.0f) {
                    elcVar.a = f + 360.0f;
                }
                ts6Var.a(new flc(elcVar.a));
            }
            ts6Var.a(u2b.e(i2, i3));
            na4VarI = na4.i(this.a, ts6Var.j(), this.c, this.h, this.q);
            gjd gjdVarH = x87.h(na4VarI.i, this.s, this.t);
            p4e p4eVar = this.D;
            if (p4eVar != null) {
                oyb.k(gjdVarH.a == p4eVar.b);
                oyb.k(gjdVarH.b == p4eVar.c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return na4VarI;
    }

    public final synchronized void i() {
        if (this.E == null) {
            return;
        }
        try {
            try {
                EGLDisplay eGLDisplay = this.d;
                EGLContext eGLContext = this.e;
                EGLSurface eGLSurface = this.f;
                EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
                gt0.f("Error making context current");
                gt0.t(0, 1, 1);
                EGLDisplay eGLDisplay2 = this.d;
                EGLSurface eGLSurface2 = this.E;
                if (eGLDisplay2 != null && eGLSurface2 != null) {
                    EGL14.eglDestroySurface(eGLDisplay2, eGLSurface2);
                    gt0.f("Error destroying surface");
                }
            } catch (GlUtil$GlException e) {
                this.j.execute(new ii4(this, 27, e));
            }
        } finally {
            this.E = null;
        }
    }

    public final synchronized boolean j(h96 h96Var, int i, int i2) {
        try {
            boolean z = true;
            boolean z2 = (this.s == i && this.t == i2 && this.z != null) ? false : true;
            if (z2) {
                this.s = i;
                this.t = i2;
                gjd gjdVarH = x87.h(this.b, i, i2);
                if (!oze.a(this.z, gjdVarH)) {
                    this.z = gjdVarH;
                    this.j.execute(new ii4(this, 28, gjdVarH));
                }
            }
            this.z.getClass();
            p4e p4eVar = this.D;
            if (p4eVar == null && this.p == null) {
                if (this.E != null) {
                    z = false;
                }
                oyb.k(z);
                na4 na4Var = this.w;
                if (na4Var != null) {
                    na4Var.release();
                    this.w = null;
                }
                ez3.j0("Output surface and size not set, dropping frame.");
                return false;
            }
            this.u = p4eVar == null ? this.z.a : p4eVar.b;
            this.v = p4eVar == null ? this.z.b : p4eVar.c;
            if (p4eVar != null && this.E == null) {
                this.E = h96Var.l(this.d, p4eVar.a, this.h.c, this.r);
            }
            if (this.p != null) {
                this.m.e(h96Var, this.u, this.v);
            }
            this.g.getClass();
            na4 na4Var2 = this.w;
            if (na4Var2 != null && (this.C || z2 || this.B)) {
                na4Var2.release();
                this.w = null;
                this.C = false;
                this.B = false;
            }
            if (this.w == null) {
                p4e p4eVar2 = this.D;
                this.w = h(p4eVar2 == null ? 0 : p4eVar2.d, this.u, this.v);
                this.C = false;
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void k(h96 h96Var, p96 p96Var, long j, long j2) {
        try {
            if (j2 != -2) {
                try {
                } catch (VideoFrameProcessingException | GlUtil$GlException e) {
                    this.j.execute(new ii4(this, e, j));
                }
                if (j(h96Var, p96Var.c, p96Var.d)) {
                    if (this.D != null) {
                        l(p96Var, j, j2);
                    } else if (this.p != null) {
                        m(p96Var, j);
                    }
                    this.y.k(p96Var);
                    return;
                }
            }
            this.y.k(p96Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void l(p96 p96Var, long j, long j2) {
        try {
            EGLSurface eGLSurface = this.E;
            eGLSurface.getClass();
            p4e p4eVar = this.D;
            p4eVar.getClass();
            na4 na4Var = this.w;
            na4Var.getClass();
            EGLDisplay eGLDisplay = this.d;
            EGLContext eGLContext = this.e;
            int i = p4eVar.b;
            int i2 = p4eVar.c;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
            gt0.f("Error making context current");
            gt0.t(0, i, i2);
            gt0.j();
            na4Var.d(p96Var.a, j);
            EGLDisplay eGLDisplay2 = this.d;
            if (j2 == -1) {
                j2 = System.nanoTime();
            }
            EGLExt.eglPresentationTimeANDROID(eGLDisplay2, eGLSurface, j2);
            EGL14.eglSwapBuffers(this.d, eGLSurface);
            b24.a();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void m(p96 p96Var, long j) throws VideoFrameProcessingException, GlUtil$GlException {
        p96 p96VarH = this.m.h();
        this.n.e(j);
        gt0.t(p96VarH.b, p96VarH.c, p96VarH.d);
        gt0.j();
        na4 na4Var = this.w;
        na4Var.getClass();
        na4Var.d(p96Var.a, j);
        this.o.e(gt0.n());
        q96 q96Var = this.p;
        q96Var.getClass();
        q96Var.a(this, p96VarH, j);
    }

    @Override // defpackage.o96
    public final synchronized void release() {
        na4 na4Var = this.w;
        if (na4Var != null) {
            na4Var.release();
        }
        try {
            this.m.d();
            EGLDisplay eGLDisplay = this.d;
            EGLSurface eGLSurface = this.E;
            if (eGLDisplay != null && eGLSurface != null) {
                EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
                gt0.f("Error destroying surface");
            }
            gt0.g();
        } catch (GlUtil$GlException e) {
            throw new VideoFrameProcessingException(e);
        }
    }
}
