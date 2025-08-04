package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class pk3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ wk3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk3(wk3 wk3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = wk3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pk3 pk3Var = (pk3) n((lj3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pk3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pk3 pk3Var = new pk3(this.Y, continuation);
        pk3Var.X = obj;
        return pk3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        lj3 lj3Var = (lj3) this.X;
        boolean zF = hhd.f(lj3Var, jj3.a);
        wk3 wk3Var = this.Y;
        if (!zF && !(lj3Var instanceof kj3)) {
            throw new NoWhenBranchMatchedException();
        }
        wk3Var.b();
        return jue.a;
    }
}
