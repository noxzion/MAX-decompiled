package defpackage;

import java.util.Collection;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b5f extends l5e implements i26 {
    public /* synthetic */ Object X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        b5f b5fVar = (b5f) n((Collection) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        b5fVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        b5f b5fVar = new b5f(2, continuation);
        b5fVar.X = obj;
        return b5fVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return jue.a;
    }
}
