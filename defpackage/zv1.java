package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public class zv1 extends mi4 implements yv1, qu3, fef {
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final Continuation a;
    public final hu3 b;
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(zv1.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater o = AtomicReferenceFieldUpdater.newUpdater(zv1.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater X = AtomicReferenceFieldUpdater.newUpdater(zv1.class, Object.class, "_parentHandle$volatile");

    public zv1(int i, Continuation continuation) {
        super(i);
        this.a = continuation;
        this.b = continuation.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = s7.a;
    }

    public static void s(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public static Object w(dl9 dl9Var, Object obj, int i, k26 k26Var) {
        if ((obj instanceof r73) || !ete.I(i)) {
            return obj;
        }
        if (k26Var != null || (dl9Var instanceof pv1)) {
            return new p73(obj, dl9Var instanceof pv1 ? (pv1) dl9Var : null, k26Var, (CancellationException) null, 16);
        }
        return obj;
    }

    @Override // defpackage.fef
    public final void a(Segment segment, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = c;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        p(segment);
    }

    public final void b(pv1 pv1Var, Throwable th) {
        try {
            pv1Var.b(th);
        } catch (Throwable th2) {
            gwf.x(this.b, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.yv1
    public final void c(ju3 ju3Var) {
        jue jueVar = jue.a;
        Continuation continuation = this.a;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        v(jueVar, (dispatchedContinuation != null ? dispatchedContinuation.dispatcher : null) == ju3Var ? 4 : this.resumeMode, null);
    }

    @Override // defpackage.yv1
    public final boolean cancel(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof dl9)) {
                return false;
            }
            hw1 hw1Var = new hw1(this, th, (obj instanceof pv1) || (obj instanceof Segment));
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, hw1Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            dl9 dl9Var = (dl9) obj;
            if (dl9Var instanceof pv1) {
                b((pv1) obj, th);
            } else if (dl9Var instanceof Segment) {
                g((Segment) obj, th);
            }
            if (!r()) {
                h();
            }
            i(this.resumeMode);
            return true;
        }
    }

    @Override // defpackage.mi4
    public final void cancelCompletedResult$kotlinx_coroutines_core(Object obj, Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof dl9) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof r73) {
                return;
            }
            if (!(obj2 instanceof p73)) {
                p73 p73Var = new p73(obj2, (pv1) null, (k26) null, (CancellationException) th, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, p73Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            p73 p73Var2 = (p73) obj2;
            if (!(!(p73Var2.e != null))) {
                throw new IllegalStateException("Must be called at most once".toString());
            }
            p73 p73VarA = p73.a(p73Var2, null, (CancellationException) th, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, p73VarA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            pv1 pv1Var = p73Var2.b;
            if (pv1Var != null) {
                b(pv1Var, th);
            }
            k26 k26Var = p73Var2.c;
            if (k26Var != null) {
                f(k26Var, th, p73Var2.a);
                return;
            }
            return;
        }
    }

    @Override // defpackage.yv1
    public final void d(u16 u16Var) {
        bm3.s(this, new ov1(1, u16Var));
    }

    @Override // defpackage.yv1
    public final void e(Object obj, k26 k26Var) {
        v(obj, this.resumeMode, k26Var);
    }

    public final void f(k26 k26Var, Throwable th, Object obj) {
        hu3 hu3Var = this.b;
        try {
            k26Var.invoke(th, obj, hu3Var);
        } catch (Throwable th2) {
            gwf.x(hu3Var, new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void g(Segment segment, Throwable th) {
        hu3 hu3Var = this.b;
        int i = c.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
        try {
            segment.onCancellation(i, th, hu3Var);
        } catch (Throwable th2) {
            gwf.x(hu3Var, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.qu3
    public final qu3 getCallerFrame() {
        Continuation continuation = this.a;
        if (continuation instanceof qu3) {
            return (qu3) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final hu3 getContext() {
        return this.b;
    }

    @Override // defpackage.mi4
    public final Continuation getDelegate$kotlinx_coroutines_core() {
        return this.a;
    }

    @Override // defpackage.mi4
    public final Throwable getExceptionalResult$kotlinx_coroutines_core(Object obj) {
        Throwable exceptionalResult$kotlinx_coroutines_core = super.getExceptionalResult$kotlinx_coroutines_core(obj);
        if (exceptionalResult$kotlinx_coroutines_core != null) {
            return exceptionalResult$kotlinx_coroutines_core;
        }
        return null;
    }

    @Override // defpackage.qu3
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.mi4
    public final Object getSuccessfulResult$kotlinx_coroutines_core(Object obj) {
        return obj instanceof p73 ? ((p73) obj).a : obj;
    }

    public final void h() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
        aj4 aj4Var = (aj4) atomicReferenceFieldUpdater.get(this);
        if (aj4Var == null) {
            return;
        }
        aj4Var.dispose();
        atomicReferenceFieldUpdater.set(this, zk9.a);
    }

    public final void i(int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = c;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                boolean z = i == 4;
                Continuation continuation = this.a;
                if (z || !(continuation instanceof DispatchedContinuation) || ete.I(i) != ete.I(this.resumeMode)) {
                    ete.V(this, continuation, z);
                    return;
                }
                DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
                ju3 ju3Var = dispatchedContinuation.dispatcher;
                hu3 context = dispatchedContinuation.getContext();
                if (ju3Var.isDispatchNeeded(context)) {
                    ju3Var.mo16dispatch(context, this);
                    return;
                }
                t05 t05VarA = die.a();
                if (t05VarA.U()) {
                    t05VarA.n(this);
                    return;
                }
                t05VarA.S(true);
                try {
                    ete.V(this, continuation, true);
                    do {
                    } while (t05VarA.m0());
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    @Override // defpackage.yv1
    public final boolean isActive() {
        return o.get(this) instanceof dl9;
    }

    @Override // defpackage.yv1
    public final boolean isCancelled() {
        return o.get(this) instanceof hw1;
    }

    @Override // defpackage.yv1
    public final Symbol j(Throwable th) {
        return x(new r73(th, false), null);
    }

    public Throwable k(i47 i47Var) {
        return i47Var.getCancellationException();
    }

    @Override // defpackage.yv1
    public final Symbol l(Object obj, k26 k26Var) {
        return x(obj, k26Var);
    }

    public final Object m() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        boolean zR = r();
        do {
            atomicIntegerFieldUpdater = c;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                if (zR) {
                    u();
                }
                Object obj = o.get(this);
                if (obj instanceof r73) {
                    throw ((r73) obj).a;
                }
                if (ete.I(this.resumeMode)) {
                    g37 g37Var = (g37) this.b.get(xhd.c);
                    if (g37Var != null && !g37Var.isActive()) {
                        CancellationException cancellationException = g37Var.getCancellationException();
                        cancelCompletedResult$kotlinx_coroutines_core(obj, cancellationException);
                        throw cancellationException;
                    }
                }
                return getSuccessfulResult$kotlinx_coroutines_core(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (((aj4) X.get(this)) == null) {
            o();
        }
        if (zR) {
            u();
        }
        return pu3.a;
    }

    public final void n() {
        aj4 aj4VarO = o();
        if (aj4VarO != null && (!(o.get(this) instanceof dl9))) {
            aj4VarO.dispose();
            X.set(this, zk9.a);
        }
    }

    public final aj4 o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        g37 g37Var = (g37) this.b.get(xhd.c);
        if (g37Var == null) {
            return null;
        }
        aj4 aj4VarT = lp.t(g37Var, true, new uw2(this, 0));
        do {
            atomicReferenceFieldUpdater = X;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, aj4VarT)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return aj4VarT;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ad, code lost:
    
        s(r10, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b0, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(java.lang.Object r10) {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.zv1.o
            java.lang.Object r7 = r0.get(r9)
            boolean r1 = r7 instanceof defpackage.s7
            if (r1 == 0) goto L18
        La:
            boolean r1 = r0.compareAndSet(r9, r7, r10)
            if (r1 == 0) goto L11
            return
        L11:
            java.lang.Object r1 = r0.get(r9)
            if (r1 == r7) goto La
            goto L0
        L18:
            boolean r1 = r7 instanceof defpackage.pv1
            r2 = 0
            if (r1 != 0) goto Lad
            boolean r1 = r7 instanceof kotlinx.coroutines.internal.Segment
            if (r1 != 0) goto Lad
            boolean r1 = r7 instanceof defpackage.r73
            if (r1 == 0) goto L57
            r0 = r7
            r73 r0 = (defpackage.r73) r0
            r0.getClass()
            r1 = 1
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = defpackage.r73.b
            r4 = 0
            boolean r1 = r3.compareAndSet(r0, r4, r1)
            if (r1 == 0) goto L53
            boolean r1 = r7 instanceof defpackage.hw1
            if (r1 == 0) goto L52
            boolean r1 = r7 instanceof defpackage.r73
            if (r1 == 0) goto L3e
            goto L3f
        L3e:
            r0 = r2
        L3f:
            if (r0 == 0) goto L43
            java.lang.Throwable r2 = r0.a
        L43:
            boolean r0 = r10 instanceof defpackage.pv1
            if (r0 == 0) goto L4d
            pv1 r10 = (defpackage.pv1) r10
            r9.b(r10, r2)
            goto L52
        L4d:
            kotlinx.coroutines.internal.Segment r10 = (kotlinx.coroutines.internal.Segment) r10
            r9.g(r10, r2)
        L52:
            return
        L53:
            s(r10, r7)
            throw r2
        L57:
            boolean r1 = r7 instanceof defpackage.p73
            if (r1 == 0) goto L8b
            r1 = r7
            p73 r1 = (defpackage.p73) r1
            pv1 r3 = r1.b
            if (r3 != 0) goto L87
            boolean r3 = r10 instanceof kotlinx.coroutines.internal.Segment
            if (r3 == 0) goto L67
            return
        L67:
            r3 = r10
            pv1 r3 = (defpackage.pv1) r3
            java.lang.Throwable r4 = r1.e
            if (r4 == 0) goto L72
            r9.b(r3, r4)
            return
        L72:
            r4 = 29
            p73 r1 = defpackage.p73.a(r1, r3, r2, r4)
        L78:
            boolean r2 = r0.compareAndSet(r9, r7, r1)
            if (r2 == 0) goto L7f
            return
        L7f:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r7) goto L78
            goto L0
        L87:
            s(r10, r7)
            throw r2
        L8b:
            boolean r1 = r10 instanceof kotlinx.coroutines.internal.Segment
            if (r1 == 0) goto L90
            return
        L90:
            r3 = r10
            pv1 r3 = (defpackage.pv1) r3
            p73 r8 = new p73
            r4 = 0
            r5 = 0
            r6 = 28
            r1 = r8
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)
        L9e:
            boolean r1 = r0.compareAndSet(r9, r7, r8)
            if (r1 == 0) goto La5
            return
        La5:
            java.lang.Object r1 = r0.get(r9)
            if (r1 == r7) goto L9e
            goto L0
        Lad:
            s(r10, r7)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.p(java.lang.Object):void");
    }

    @Override // defpackage.yv1
    public final void q(Object obj) {
        i(this.resumeMode);
    }

    public final boolean r() {
        return this.resumeMode == 2 && ((DispatchedContinuation) this.a).isReusable$kotlinx_coroutines_core();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thA = mcc.a(obj);
        if (thA != null) {
            obj = new r73(thA, false);
        }
        v(obj, this.resumeMode, null);
    }

    public String t() {
        return "CancellableContinuation";
    }

    @Override // defpackage.mi4
    public final Object takeState$kotlinx_coroutines_core() {
        return o.get(this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(t());
        sb.append('(');
        sb.append(a24.f0(this.a));
        sb.append("){");
        Object obj = o.get(this);
        sb.append(obj instanceof dl9 ? "Active" : obj instanceof hw1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(a24.F(this));
        return sb.toString();
    }

    public final void u() {
        Throwable thTryReleaseClaimedContinuation$kotlinx_coroutines_core;
        Continuation continuation = this.a;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        if (dispatchedContinuation == null || (thTryReleaseClaimedContinuation$kotlinx_coroutines_core = dispatchedContinuation.tryReleaseClaimedContinuation$kotlinx_coroutines_core(this)) == null) {
            return;
        }
        h();
        cancel(thTryReleaseClaimedContinuation$kotlinx_coroutines_core);
    }

    public final void v(Object obj, int i, k26 k26Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof dl9) {
                Object objW = w((dl9) obj2, obj, i, k26Var);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objW)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!r()) {
                    h();
                }
                i(i);
                return;
            }
            if (obj2 instanceof hw1) {
                hw1 hw1Var = (hw1) obj2;
                hw1Var.getClass();
                if (hw1.c.compareAndSet(hw1Var, 0, 1)) {
                    if (k26Var != null) {
                        f(k26Var, hw1Var.a, obj);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    public final Symbol x(Object obj, k26 k26Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof dl9)) {
                boolean z = obj2 instanceof p73;
                return null;
            }
            Object objW = w((dl9) obj2, obj, this.resumeMode, k26Var);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objW)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (!r()) {
                h();
            }
            return aw1.a;
        }
    }
}
