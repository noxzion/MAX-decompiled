package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public final class sc9 implements yv1, fef {
    public final zv1 a;
    public final Object b = null;
    public final /* synthetic */ tc9 c;

    public sc9(tc9 tc9Var, zv1 zv1Var) {
        this.c = tc9Var;
        this.a = zv1Var;
    }

    @Override // defpackage.fef
    public final void a(Segment segment, int i) {
        this.a.a(segment, i);
    }

    @Override // defpackage.yv1
    public final void c(ju3 ju3Var) {
        this.a.c(ju3Var);
    }

    @Override // defpackage.yv1
    public final boolean cancel(Throwable th) {
        return this.a.cancel(th);
    }

    @Override // defpackage.yv1
    public final void d(u16 u16Var) {
        this.a.d(u16Var);
    }

    @Override // defpackage.yv1
    public final void e(Object obj, k26 k26Var) {
        jue jueVar = jue.a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = tc9.h;
        Object obj2 = this.b;
        tc9 tc9Var = this.c;
        atomicReferenceFieldUpdater.set(tc9Var, obj2);
        ka kaVar = new ka(tc9Var, 22, this);
        zv1 zv1Var = this.a;
        zv1Var.v(jueVar, zv1Var.resumeMode, new rp0(2, kaVar));
    }

    @Override // kotlin.coroutines.Continuation
    public final hu3 getContext() {
        return this.a.b;
    }

    @Override // defpackage.yv1
    public final boolean isActive() {
        return this.a.isActive();
    }

    @Override // defpackage.yv1
    public final boolean isCancelled() {
        return this.a.isCancelled();
    }

    @Override // defpackage.yv1
    public final Symbol j(Throwable th) {
        return this.a.j(th);
    }

    @Override // defpackage.yv1
    public final Symbol l(Object obj, k26 k26Var) {
        tc9 tc9Var = this.c;
        ms0 ms0Var = new ms0(tc9Var, 1, this);
        Symbol symbolX = this.a.x((jue) obj, ms0Var);
        if (symbolX != null) {
            tc9.h.set(tc9Var, this.b);
        }
        return symbolX;
    }

    @Override // defpackage.yv1
    public final void q(Object obj) {
        this.a.q(obj);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
