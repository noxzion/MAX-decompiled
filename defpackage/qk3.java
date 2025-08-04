package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qk3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ wk3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk3(wk3 wk3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = wk3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        qk3 qk3Var = (qk3) n((ana) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        qk3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qk3 qk3Var = new qk3(this.Y, continuation);
        qk3Var.X = obj;
        return qk3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (!(((ana) this.X) instanceof ana)) {
            throw new NoWhenBranchMatchedException();
        }
        this.Y.b();
        return jue.a;
    }
}
