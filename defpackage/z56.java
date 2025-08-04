package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z56 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ m66 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z56(m66 m66Var, Continuation continuation) {
        super(2, continuation);
        this.Y = m66Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        z56 z56Var = (z56) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        z56Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        z56 z56Var = new z56(this.Y, continuation);
        z56Var.X = obj;
        return z56Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.y0.setValue((List) this.X);
        return jue.a;
    }
}
