package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ep2 extends l5e implements i26 {
    public final /* synthetic */ gp2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep2(gp2 gp2Var, Continuation continuation) {
        super(2, continuation);
        this.X = gp2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ep2 ep2Var = (ep2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ep2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ep2(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        gp2 gp2Var = this.X;
        AtomicLong atomicLong = gp2Var.G0;
        pk pkVar = (pk) gp2Var.X.getValue();
        gy9 gy9Var = (gy9) pkVar;
        atomicLong.set(gy9.v(gy9Var, new k02(((j2b) gy9Var.z()).a.n(), gp2Var.K0, gp2Var.L0)));
        return jue.a;
    }
}
