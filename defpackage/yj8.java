package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yj8 extends l5e implements i26 {
    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        yj8 yj8Var = (yj8) n((Set) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        yj8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yj8(2, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return jue.a;
    }
}
