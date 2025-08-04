package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k42 extends l5e implements i26 {
    public final /* synthetic */ o42 X;
    public final /* synthetic */ sz1 Y;
    public final /* synthetic */ i22 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k42(o42 o42Var, sz1 sz1Var, i22 i22Var, Continuation continuation) {
        super(2, continuation);
        this.X = o42Var;
        this.Y = sz1Var;
        this.Z = i22Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        k42 k42Var = (k42) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        k42Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new k42(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        long jL;
        wx3.H(obj);
        o42 o42Var = this.X;
        AtomicLong atomicLong = o42Var.t;
        sz1 sz1Var = this.Y;
        int iOrdinal = sz1Var.b.ordinal();
        t97 t97Var = o42Var.o;
        i22 i22Var = this.Z;
        if (iOrdinal == 0) {
            jL = ((gy9) ((pk) t97Var.getValue())).l(i22Var.a, i22Var.b.a, 1, sz1Var.c, false, null);
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            jL = ((gy9) ((pk) t97Var.getValue())).l(i22Var.a, i22Var.b.a, 2, null, false, null);
        }
        atomicLong.set(jL);
        o42Var.w.set(true);
        return jue.a;
    }
}
