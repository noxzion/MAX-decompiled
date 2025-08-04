package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class y56 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ m66 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y56(m66 m66Var, Continuation continuation) {
        super(2, continuation);
        this.Y = m66Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        y56 y56Var = (y56) n((wia) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        y56Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        y56 y56Var = new y56(this.Y, continuation);
        y56Var.X = obj;
        return y56Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        wia wiaVar = (wia) this.X;
        o46 o46Var = (o46) wiaVar.a;
        List list = (List) wiaVar.b;
        udd.q("m66", "got album and items, items size = " + list.size());
        m66 m66Var = this.Y;
        m66Var.D0.m(null, Boolean.FALSE);
        m66Var.F0.setValue(o46Var);
        m66Var.A0.m(null, list);
        return jue.a;
    }
}
