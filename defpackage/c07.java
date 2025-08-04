package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c07 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ s16 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c07(s16 s16Var, Continuation continuation) {
        super(2, continuation);
        this.Y = s16Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((c07) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        c07 c07Var = new c07(this.Y, continuation);
        c07Var.X = obj;
        return c07Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        return r3.invoke();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        r0.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        throw r3;
     */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r4) throws java.lang.Throwable {
        /*
            r3 = this;
            defpackage.wx3.H(r4)
            java.lang.Object r4 = r3.X
            ou3 r4 = (defpackage.ou3) r4
            hu3 r4 = r4.getCoroutineContext()
            s16 r3 = r3.Y
            fie r0 = new fie     // Catch: java.lang.InterruptedException -> L40
            r0.<init>()     // Catch: java.lang.InterruptedException -> L40
            g37 r4 = defpackage.lp.q(r4)     // Catch: java.lang.InterruptedException -> L40
            r1 = 1
            aj4 r4 = defpackage.lp.t(r4, r1, r0)     // Catch: java.lang.InterruptedException -> L40
            r0.c = r4     // Catch: java.lang.InterruptedException -> L40
        L1d:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = defpackage.fie.o     // Catch: java.lang.InterruptedException -> L40
            int r1 = r4.get(r0)     // Catch: java.lang.InterruptedException -> L40
            if (r1 == 0) goto L31
            r4 = 2
            if (r1 == r4) goto L38
            r4 = 3
            if (r1 != r4) goto L2c
            goto L38
        L2c:
            defpackage.fie.f(r1)     // Catch: java.lang.InterruptedException -> L40
            r3 = 0
            throw r3     // Catch: java.lang.InterruptedException -> L40
        L31:
            r2 = 0
            boolean r4 = r4.compareAndSet(r0, r1, r2)     // Catch: java.lang.InterruptedException -> L40
            if (r4 == 0) goto L1d
        L38:
            java.lang.Object r3 = r3.invoke()     // Catch: java.lang.Throwable -> L42
            r0.e()     // Catch: java.lang.InterruptedException -> L40
            return r3
        L40:
            r3 = move-exception
            goto L47
        L42:
            r3 = move-exception
            r0.e()     // Catch: java.lang.InterruptedException -> L40
            throw r3     // Catch: java.lang.InterruptedException -> L40
        L47:
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Blocking call was interrupted due to parent cancellation"
            r4.<init>(r0)
            java.lang.Throwable r3 = r4.initCause(r3)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c07.o(java.lang.Object):java.lang.Object");
    }
}
