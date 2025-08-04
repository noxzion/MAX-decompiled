package defpackage;

import java.util.Collection;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class kwa extends l5e implements i26 {
    public /* synthetic */ Object X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kwa kwaVar = (kwa) n((Collection) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kwaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kwa kwaVar = new kwa(2, continuation);
        kwaVar.X = obj;
        return kwaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ((lc9) ((wi4) z11.a.getAccessor().c(wi4.class)).c.getValue()).g((Collection) this.X);
        return jue.a;
    }
}
