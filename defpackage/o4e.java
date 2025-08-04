package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class o4e {
    public final int a;
    public final Matrix b;
    public final boolean c;
    public final Rect d;
    public final boolean e;
    public final int f;
    public final va0 g;
    public int h;
    public int i;
    public y4e k;
    public n4e l;
    public boolean j = false;
    public final HashSet m = new HashSet();
    public boolean n = false;
    public final ArrayList o = new ArrayList();

    public o4e(int i, int i2, va0 va0Var, Matrix matrix, boolean z, Rect rect, int i3, int i4, boolean z2) {
        this.f = i;
        this.a = i2;
        this.g = va0Var;
        this.b = matrix;
        this.c = z;
        this.d = rect;
        this.i = i3;
        this.h = i4;
        this.e = z2;
        this.l = new n4e(va0Var.a, i2);
    }

    public final void a(Runnable runnable) {
        gt0.i();
        b();
        this.m.add(runnable);
    }

    public final void b() {
        e07.p("Edge is already closed.", !this.n);
    }

    public final void c() {
        gt0.i();
        this.l.a();
        this.n = true;
    }

    public final y4e d(hu1 hu1Var, boolean z) {
        gt0.i();
        b();
        va0 va0Var = this.g;
        y4e y4eVar = new y4e(va0Var.a, hu1Var, z, va0Var.b, va0Var.c, new k4e(this, 0));
        try {
            cs6 cs6Var = y4eVar.l;
            n4e n4eVar = this.l;
            Objects.requireNonNull(n4eVar);
            if (n4eVar.f(cs6Var, new l4e(n4eVar, 0))) {
                ct0.A(n4eVar.e).c(new wc4(cs6Var, 1), pa2.j());
            }
            this.k = y4eVar;
            f();
            return y4eVar;
        } catch (DeferrableSurface$SurfaceClosedException e) {
            throw new AssertionError("Surface is somehow already closed", e);
        } catch (RuntimeException e2) {
            y4eVar.d();
            throw e2;
        }
    }

    public final void e() {
        boolean z;
        gt0.i();
        b();
        n4e n4eVar = this.l;
        n4eVar.getClass();
        gt0.i();
        if (n4eVar.p == null) {
            synchronized (n4eVar.a) {
                z = n4eVar.c;
            }
            if (!z) {
                return;
            }
        }
        this.j = false;
        this.l.a();
        this.l = new n4e(this.g.a, this.a);
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void f() {
        x4e x4eVar;
        Executor executor;
        gt0.i();
        cb0 cb0Var = new cb0(this.d, this.i, this.h, this.c, this.b, this.e);
        y4e y4eVar = this.k;
        if (y4eVar != null) {
            synchronized (y4eVar.a) {
                y4eVar.m = cb0Var;
                x4eVar = y4eVar.n;
                executor = y4eVar.o;
            }
            if (x4eVar != null && executor != null) {
                executor.execute(new t4e(x4eVar, cb0Var, 0));
            }
        }
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((rf3) it.next()).accept(cb0Var);
        }
    }
}
