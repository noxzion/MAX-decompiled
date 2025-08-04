package defpackage;

import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class l1b extends rd4 {
    public final c5b c;
    public final z4b d;
    public final k1b e;
    public boolean f;
    public e13 g;
    public int h;
    public boolean i;
    public boolean j;
    public final /* synthetic */ rh9 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1b(rh9 rh9Var, ah0 ah0Var, c5b c5bVar, k1b k1bVar, z4b z4bVar) {
        super(ah0Var);
        this.k = rh9Var;
        this.g = null;
        this.h = 0;
        this.i = false;
        this.j = false;
        this.c = c5bVar;
        this.e = k1bVar;
        this.d = z4bVar;
        ((ji0) z4bVar).a(new uh4(1, this));
    }

    public static void m(l1b l1bVar, e13 e13Var, int i) throws Throwable {
        t54 t54VarP;
        k1b k1bVar = l1bVar.e;
        if (!e13.n0(e13Var)) {
            throw new IllegalArgumentException();
        }
        if (!(((b13) e13Var.e0()) instanceof CloseableStaticBitmap)) {
            l1bVar.o(i, e13Var);
            return;
        }
        c5b c5bVar = l1bVar.c;
        z4b z4bVar = l1bVar.d;
        c5bVar.j(z4bVar, "PostprocessorProducer");
        t54 t54Var = null;
        Map mapA = null;
        try {
            try {
                t54VarP = l1bVar.p((b13) e13Var.e0());
            } catch (Exception e) {
                c5bVar.d(z4bVar, "PostprocessorProducer", e, !c5bVar.i(z4bVar, "PostprocessorProducer") ? null : at6.a("Postprocessor", k1bVar.getName()));
                if (l1bVar.n()) {
                    l1bVar.b.e(e);
                    return;
                }
                return;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (c5bVar.i(z4bVar, "PostprocessorProducer")) {
                mapA = at6.a("Postprocessor", k1bVar.getName());
            }
            c5bVar.a(z4bVar, "PostprocessorProducer", mapA);
            l1bVar.o(i, t54VarP);
            e13.S(t54VarP);
        } catch (Throwable th2) {
            th = th2;
            t54Var = t54VarP;
            e13.S(t54Var);
            throw th;
        }
    }

    @Override // defpackage.rd4, defpackage.ah0
    public final void d() {
        if (n()) {
            this.b.c();
        }
    }

    @Override // defpackage.rd4, defpackage.ah0
    public final void f(Throwable th) {
        if (n()) {
            this.b.e(th);
        }
    }

    @Override // defpackage.ah0
    public final void h(int i, Object obj) {
        e13 e13Var = (e13) obj;
        if (!e13.n0(e13Var)) {
            if (ah0.a(i)) {
                o(i, null);
                return;
            }
            return;
        }
        synchronized (this) {
            try {
                if (!this.f) {
                    e13 e13Var2 = this.g;
                    this.g = e13.o(e13Var);
                    this.h = i;
                    this.i = true;
                    boolean zQ = q();
                    e13.S(e13Var2);
                    if (zQ) {
                        ((Executor) this.k.d).execute(new vp6(21, this));
                    }
                }
            } finally {
            }
        }
    }

    public final boolean n() {
        synchronized (this) {
            try {
                if (this.f) {
                    return false;
                }
                e13 e13Var = this.g;
                this.g = null;
                this.f = true;
                e13.S(e13Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r3, defpackage.e13 r4) {
        /*
            r2 = this;
            boolean r0 = defpackage.ah0.a(r3)
            if (r0 != 0) goto L10
            monitor-enter(r2)
            boolean r1 = r2.f     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r2)
            if (r1 == 0) goto L18
            goto L10
        Ld:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld
            throw r3
        L10:
            if (r0 == 0) goto L1d
            boolean r0 = r2.n()
            if (r0 == 0) goto L1d
        L18:
            ah0 r2 = r2.b
            r2.g(r3, r4)
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l1b.o(int, e13):void");
    }

    public final t54 p(b13 b13Var) {
        CloseableStaticBitmap closeableStaticBitmap = (CloseableStaticBitmap) b13Var;
        e13 e13VarA = this.e.a(closeableStaticBitmap.getUnderlyingBitmap(), (mxa) this.k.c);
        try {
            CloseableStaticBitmap closeableStaticBitmapOf = CloseableStaticBitmap.of(e13VarA, b13Var.getQualityInfo(), closeableStaticBitmap.getRotationAngle(), closeableStaticBitmap.getExifOrientation());
            closeableStaticBitmapOf.putExtras(closeableStaticBitmap.getExtras());
            return e13.o0(closeableStaticBitmapOf);
        } finally {
            e13.S(e13VarA);
        }
    }

    public final synchronized boolean q() {
        if (this.f || !this.i || this.j || !e13.n0(this.g)) {
            return false;
        }
        this.j = true;
        return true;
    }
}
