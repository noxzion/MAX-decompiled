package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class fk8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ pk8 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk8(pk8 pk8Var, Continuation continuation) {
        super(2, continuation);
        this.Y = pk8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        fk8 fk8Var = (fk8) n((wh8) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        fk8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fk8 fk8Var = new fk8(this.Y, continuation);
        fk8Var.X = obj;
        return fk8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (!hhd.f((wh8) this.X, wh8.a)) {
            throw new NoWhenBranchMatchedException();
        }
        pk8 pk8Var = this.Y;
        if (pk8Var.g.compareAndSet(false, true)) {
            xs7.E(pk8Var.f, null, null, new ok8(pk8Var, null), 3);
        }
        return jue.a;
    }
}
