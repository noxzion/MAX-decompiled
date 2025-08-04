package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b18 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ uwc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b18(Continuation continuation, uwc uwcVar) {
        super(2, continuation);
        this.Y = uwcVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        b18 b18Var = (b18) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        b18Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        b18 b18Var = new b18(continuation, this.Y);
        b18Var.X = obj;
        return b18Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.E((List) this.X);
        return jue.a;
    }
}
