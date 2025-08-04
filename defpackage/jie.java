package defpackage;

import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jie extends l5e implements i26 {
    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        jie jieVar = (jie) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        jieVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jie(2, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        d4b d4bVarA = gp0.A();
        udd.o("ThreadsDeveloperTools", "Threads count: " + ((Map) d4bVarA.b), (Throwable) d4bVarA.c);
        return jue.a;
    }
}
