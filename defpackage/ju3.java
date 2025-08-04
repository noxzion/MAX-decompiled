package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.LimitedDispatcher;
import kotlinx.coroutines.internal.LimitedDispatcherKt;

/* loaded from: classes.dex */
public abstract class ju3 extends e0 implements fr3 {
    public static final iu3 Key = new iu3(cqc.c, new t13(11));

    public ju3() {
        super(cqc.c);
    }

    public static /* synthetic */ ju3 limitedParallelism$default(ju3 ju3Var, int i, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return ju3Var.limitedParallelism(i, str);
    }

    /* renamed from: dispatch */
    public abstract void mo16dispatch(hu3 hu3Var, Runnable runnable);

    public void dispatchYield(hu3 hu3Var, Runnable runnable) {
        mo16dispatch(hu3Var, runnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // defpackage.e0, defpackage.hu3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <E extends defpackage.fu3> E get(defpackage.gu3 r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof defpackage.iu3
            r1 = 0
            if (r0 == 0) goto L27
            iu3 r4 = (defpackage.iu3) r4
            gu3 r0 = r3.getKey()
            if (r0 == r4) goto L14
            gu3 r2 = r4.b
            if (r2 != r0) goto L12
            goto L17
        L12:
            r0 = 0
            goto L18
        L14:
            r4.getClass()
        L17:
            r0 = 1
        L18:
            if (r0 == 0) goto L2e
            u16 r4 = r4.a
            java.lang.Object r3 = r4.invoke(r3)
            fu3 r3 = (defpackage.fu3) r3
            boolean r4 = r3 instanceof defpackage.fu3
            if (r4 == 0) goto L2e
            goto L2d
        L27:
            cqc r0 = defpackage.cqc.c
            if (r0 != r4) goto L2c
            goto L2d
        L2c:
            r3 = r1
        L2d:
            r1 = r3
        L2e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ju3.get(gu3):fu3");
    }

    @Override // defpackage.fr3
    public final <T> Continuation<T> interceptContinuation(Continuation<? super T> continuation) {
        return new DispatchedContinuation(this, continuation);
    }

    public boolean isDispatchNeeded(hu3 hu3Var) {
        return true;
    }

    public ju3 limitedParallelism(int i, String str) {
        LimitedDispatcherKt.checkParallelism(i);
        return new LimitedDispatcher(this, i, str);
    }

    @Override // defpackage.e0, defpackage.hu3
    public hu3 minusKey(gu3 gu3Var) {
        boolean z;
        boolean z2 = gu3Var instanceof iu3;
        bw4 bw4Var = bw4.a;
        if (z2) {
            iu3 iu3Var = (iu3) gu3Var;
            gu3 key = getKey();
            if (key != iu3Var) {
                if (iu3Var.b != key) {
                    z = false;
                }
                if (z || ((fu3) iu3Var.a.invoke(this)) == null) {
                }
            } else {
                iu3Var.getClass();
            }
            z = true;
            return z ? this : this;
        }
        if (cqc.c != gu3Var) {
            return this;
        }
        return bw4Var;
    }

    public final ju3 plus(ju3 ju3Var) {
        return ju3Var;
    }

    @Override // defpackage.fr3
    public final void releaseInterceptedContinuation(Continuation<?> continuation) {
        ((DispatchedContinuation) continuation).release$kotlinx_coroutines_core();
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + a24.F(this);
    }

    public /* synthetic */ ju3 limitedParallelism(int i) {
        return limitedParallelism(i, null);
    }
}
