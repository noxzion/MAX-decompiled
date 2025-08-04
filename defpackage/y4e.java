package defpackage;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface$SurfaceUnavailableException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class y4e {
    public static final Range p = va0.f;
    public final Object a = new Object();
    public final Size b;
    public final zq4 c;
    public final Range d;
    public final hu1 e;
    public final boolean f;
    public final vn1 g;
    public final sn1 h;
    public final vn1 i;
    public final sn1 j;
    public final sn1 k;
    public final cs6 l;
    public cb0 m;
    public x4e n;
    public Executor o;

    public y4e(Size size, hu1 hu1Var, boolean z, zq4 zq4Var, Range range, k4e k4eVar) {
        this.b = size;
        this.e = hu1Var;
        this.f = z;
        this.c = zq4Var;
        this.d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        final int i = 0;
        vn1 vn1VarF = hwf.f(new tn1() { // from class: u4e
            @Override // defpackage.tn1
            public final String z(sn1 sn1Var) {
                switch (i) {
                    case 0:
                        atomicReference.set(sn1Var);
                        return wn6.l(new StringBuilder(), str, "-cancellation");
                    case 1:
                        atomicReference.set(sn1Var);
                        return wn6.l(new StringBuilder(), str, "-status");
                    default:
                        atomicReference.set(sn1Var);
                        return wn6.l(new StringBuilder(), str, "-Surface");
                }
            }
        });
        sn1 sn1Var = (sn1) atomicReference.get();
        sn1Var.getClass();
        this.k = sn1Var;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        final int i2 = 1;
        vn1 vn1VarF2 = hwf.f(new tn1() { // from class: u4e
            @Override // defpackage.tn1
            public final String z(sn1 sn1Var2) {
                switch (i2) {
                    case 0:
                        atomicReference2.set(sn1Var2);
                        return wn6.l(new StringBuilder(), str, "-cancellation");
                    case 1:
                        atomicReference2.set(sn1Var2);
                        return wn6.l(new StringBuilder(), str, "-status");
                    default:
                        atomicReference2.set(sn1Var2);
                        return wn6.l(new StringBuilder(), str, "-Surface");
                }
            }
        });
        this.i = vn1VarF2;
        ct0.a(vn1VarF2, new j1c(sn1Var, 7, vn1VarF), pa2.j());
        sn1 sn1Var2 = (sn1) atomicReference2.get();
        sn1Var2.getClass();
        final AtomicReference atomicReference3 = new AtomicReference(null);
        final int i3 = 2;
        vn1 vn1VarF3 = hwf.f(new tn1() { // from class: u4e
            @Override // defpackage.tn1
            public final String z(sn1 sn1Var22) {
                switch (i3) {
                    case 0:
                        atomicReference3.set(sn1Var22);
                        return wn6.l(new StringBuilder(), str, "-cancellation");
                    case 1:
                        atomicReference3.set(sn1Var22);
                        return wn6.l(new StringBuilder(), str, "-status");
                    default:
                        atomicReference3.set(sn1Var22);
                        return wn6.l(new StringBuilder(), str, "-Surface");
                }
            }
        });
        this.g = vn1VarF3;
        sn1 sn1Var3 = (sn1) atomicReference3.get();
        sn1Var3.getClass();
        this.h = sn1Var3;
        cs6 cs6Var = new cs6(this, size);
        this.l = cs6Var;
        ch7 ch7VarA = ct0.A(cs6Var.e);
        ct0.a(vn1VarF3, new duf(ch7VarA, sn1Var2, str), pa2.j());
        ch7VarA.c(new za4(this, 1), pa2.j());
        mh4 mh4VarJ = pa2.j();
        AtomicReference atomicReference4 = new AtomicReference(null);
        ct0.a(hwf.f(new joc(this, 4, atomicReference4)), new mod(28, k4eVar), mh4VarJ);
        sn1 sn1Var4 = (sn1) atomicReference4.get();
        sn1Var4.getClass();
        this.j = sn1Var4;
    }

    public final boolean a() {
        return this.g.b.isDone();
    }

    public final void b(final Surface surface, Executor executor, final rf3 rf3Var) {
        if (!this.h.b(surface)) {
            vn1 vn1Var = this.g;
            if (!vn1Var.isCancelled()) {
                e07.p(null, vn1Var.b.isDone());
                try {
                    vn1Var.get();
                    final int i = 0;
                    executor.execute(new Runnable() { // from class: v4e
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i) {
                                case 0:
                                    rf3Var.accept(new bb0(3, surface));
                                    break;
                                default:
                                    rf3Var.accept(new bb0(4, surface));
                                    break;
                            }
                        }
                    });
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    final int i2 = 1;
                    executor.execute(new Runnable() { // from class: v4e
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i2) {
                                case 0:
                                    rf3Var.accept(new bb0(3, surface));
                                    break;
                                default:
                                    rf3Var.accept(new bb0(4, surface));
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        ct0.a(this.i, new d4b(rf3Var, 9, surface), executor);
    }

    public final void c(Executor executor, x4e x4eVar) {
        cb0 cb0Var;
        synchronized (this.a) {
            this.n = x4eVar;
            this.o = executor;
            cb0Var = this.m;
        }
        if (cb0Var != null) {
            executor.execute(new t4e(x4eVar, cb0Var, 1));
        }
    }

    public final void d() {
        this.h.d(new DeferrableSurface$SurfaceUnavailableException("Surface request will not complete."));
    }
}
