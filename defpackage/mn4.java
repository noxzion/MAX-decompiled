package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class mn4 implements hdf {
    public final kn4 Y;
    public ln4 o;
    public boolean a = false;
    public boolean b = false;
    public boolean c = true;
    public gn4 X = null;

    public mn4(y66 y66Var) {
        this.Y = kn4.c ? new kn4() : kn4.b;
        if (y66Var != null) {
            j(y66Var);
        }
    }

    @Override // defpackage.hdf
    public final void a(boolean z) {
        if (this.c == z) {
            return;
        }
        this.Y.a(z ? jn4.F0 : jn4.G0);
        this.c = z;
        c();
    }

    public final void b() {
        if (this.a) {
            return;
        }
        jn4 jn4Var = jn4.Z;
        this.Y.a(jn4Var);
        this.a = true;
        gn4 gn4Var = this.X;
        if (gn4Var != null) {
            k0 k0Var = (k0) gn4Var;
            if (k0Var.h != null) {
                n06.s();
                if (m75.a.i(2)) {
                    m75.f(k0.x, "controller %x %s: onAttach: %s", Integer.valueOf(System.identityHashCode(k0Var)), k0Var.j, k0Var.m ? "request already submitted" : "request needs submit");
                }
                k0Var.a.a(jn4Var);
                k0Var.h.getClass();
                k0Var.b.b(k0Var);
                k0Var.l = true;
                if (!k0Var.m) {
                    k0Var.r();
                }
                n06.s();
            }
        }
    }

    public final void c() {
        if (this.b && this.c) {
            b();
        } else {
            d();
        }
    }

    public final void d() {
        if (this.a) {
            kn4 kn4Var = this.Y;
            jn4 jn4Var = jn4.w0;
            kn4Var.a(jn4Var);
            this.a = false;
            if (f()) {
                k0 k0Var = (k0) this.X;
                k0Var.getClass();
                n06.s();
                if (m75.a.i(2)) {
                    m75.e(k0.x, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(k0Var)), k0Var.j);
                }
                k0Var.a.a(jn4Var);
                k0Var.l = false;
                bd4 bd4Var = k0Var.b;
                bd4Var.getClass();
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    synchronized (bd4Var.b) {
                        try {
                            if (!((ArrayList) bd4Var.o).contains(k0Var)) {
                                ((ArrayList) bd4Var.o).add(k0Var);
                                boolean z = ((ArrayList) bd4Var.o).size() == 1;
                                if (z) {
                                    ((Handler) bd4Var.c).post((re) bd4Var.Y);
                                }
                            }
                        } finally {
                        }
                    }
                } else {
                    k0Var.n();
                }
                n06.s();
            }
        }
    }

    public final lfc e() {
        ln4 ln4Var = this.o;
        if (ln4Var == null) {
            return null;
        }
        return ((y66) ln4Var).d;
    }

    public final boolean f() {
        gn4 gn4Var = this.X;
        return gn4Var != null && ((k0) gn4Var).h == this.o;
    }

    public final void g() {
        this.Y.a(jn4.D0);
        this.b = true;
        c();
    }

    public final void h() {
        this.Y.a(jn4.E0);
        this.b = false;
        c();
    }

    public final void i(gn4 gn4Var) {
        boolean z = this.a;
        if (z) {
            d();
        }
        boolean zF = f();
        kn4 kn4Var = this.Y;
        if (zF) {
            kn4Var.a(jn4.o);
            ((xwa) this.X).w(null);
        }
        this.X = gn4Var;
        if (gn4Var != null) {
            kn4Var.a(jn4.c);
            ((xwa) this.X).w(this.o);
        } else {
            kn4Var.a(jn4.X);
        }
        if (z) {
            b();
        }
    }

    public final void j(ln4 ln4Var) {
        this.Y.a(jn4.a);
        boolean zF = f();
        lfc lfcVarE = e();
        if (lfcVarE instanceof gdf) {
            lfcVarE.Y = null;
        }
        ln4Var.getClass();
        this.o = ln4Var;
        lfc lfcVar = ((y66) ln4Var).d;
        a(lfcVar == null || lfcVar.isVisible());
        lfc lfcVarE2 = e();
        if (lfcVarE2 instanceof gdf) {
            lfcVarE2.Y = this;
        }
        if (zF) {
            ((xwa) this.X).w(ln4Var);
        }
    }

    @Override // defpackage.hdf
    public final void onDraw() {
        if (this.a) {
            return;
        }
        m75.j(kn4.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.X)), toString());
        this.b = true;
        this.c = true;
        c();
    }

    public final String toString() {
        jg8 jg8VarX = at7.X(this);
        jg8VarX.g("controllerAttached", this.a);
        jg8VarX.g("holderAttached", this.b);
        jg8VarX.g("drawableVisible", this.c);
        jg8VarX.h(this.Y.a.toString(), "events");
        return jg8VarX.toString();
    }
}
