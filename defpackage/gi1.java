package defpackage;

import java.util.Collection;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class gi1 extends l5e implements i26 {
    public /* synthetic */ Object X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gi1 gi1Var = (gi1) n((Collection) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gi1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gi1 gi1Var = new gi1(2, continuation);
        gi1Var.X = obj;
        return gi1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ((lc9) ((wi4) z11.a.getAccessor().c(wi4.class)).c.getValue()).g((Collection) this.X);
        return jue.a;
    }
}
