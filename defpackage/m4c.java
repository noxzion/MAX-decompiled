package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes2.dex */
public final class m4c extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ RecordControlsWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4c(Continuation continuation, RecordControlsWidget recordControlsWidget) {
        super(2, continuation);
        this.Y = recordControlsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        m4c m4cVar = (m4c) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        m4cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        m4c m4cVar = new m4c(continuation, this.Y);
        m4cVar.X = obj;
        return m4cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (!hhd.f((a3c) this.X, a3c.a)) {
            throw new NoWhenBranchMatchedException();
        }
        k77[] k77VarArr = RecordControlsWidget.m1;
        y3c y3cVarL0 = this.Y.L0();
        if (y3cVarL0.A0.getValue() instanceof n3c) {
            y3cVarL0.x();
        }
        taf.o(y3cVarL0.G0, k3c.a);
        return jue.a;
    }
}
