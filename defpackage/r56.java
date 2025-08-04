package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r56 extends l5e implements i26 {
    public final /* synthetic */ m66 X;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r56(m66 m66Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.X = m66Var;
        this.Y = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        r56 r56Var = (r56) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        r56Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new r56(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        m66 m66Var = this.X;
        Iterable<h56> iterable = (Iterable) m66Var.A0.getValue();
        ArrayList arrayList = new ArrayList(q23.H(iterable, 10));
        for (h56 h56VarB : iterable) {
            if (h56VarB.h != 0) {
                h56VarB = h56.b(h56VarB, null, null, null, 0, false, 0, null, 1983);
            }
            h56 h56VarB2 = h56VarB;
            if (this.Y) {
                h56VarB2 = h56.b(h56VarB2, null, null, null, 0, false, 0, h56VarB2.c.z0, 991);
            }
            arrayList.add(h56VarB2);
        }
        m66Var.A0.m(null, arrayList);
        return jue.a;
    }
}
