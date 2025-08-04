package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l66 extends l5e implements i26 {
    public final /* synthetic */ m66 X;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l66(m66 m66Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.X = m66Var;
        this.Y = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        l66 l66Var = (l66) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        l66Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new l66(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        udd.q("m66", "updateUiItemsBySelections()");
        m66 m66Var = this.X;
        Iterable<h56> iterable = (Iterable) m66Var.A0.getValue();
        ArrayList arrayList = new ArrayList(q23.H(iterable, 10));
        for (h56 h56Var : iterable) {
            int iT = this.Y ? 0 : m66Var.t(h56Var.c);
            arrayList.add(h56.b(h56Var, null, null, null, iT, !((Boolean) m66Var.z0.getValue()).booleanValue() || iT > 0, 0, null, 1855));
        }
        m66Var.A0.m(null, arrayList);
        return jue.a;
    }
}
