package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class y72 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ t97 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y72(t97 t97Var, Continuation continuation) {
        super(2, continuation);
        this.Y = t97Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        y72 y72Var = (y72) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        y72Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        y72 y72Var = new y72(this.Y, continuation);
        y72Var.X = obj;
        return y72Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ((y1a) ((t72) this.Y.getValue())).b.g((List) this.X);
        return jue.a;
    }
}
