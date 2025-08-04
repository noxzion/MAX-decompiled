package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes2.dex */
public final class h4c extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ RecordControlsWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4c(Continuation continuation, RecordControlsWidget recordControlsWidget) {
        super(2, continuation);
        this.Y = recordControlsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        h4c h4cVar = (h4c) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        h4cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        h4c h4cVar = new h4c(continuation, this.Y);
        h4cVar.X = obj;
        return h4cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        long jLongValue = ((Number) this.X).longValue();
        k77[] k77VarArr = RecordControlsWidget.m1;
        RecordControlsWidget recordControlsWidget = this.Y;
        recordControlsWidget.A0().setText(d8.b(jLongValue));
        recordControlsWidget.x0().setText(d8.b(jLongValue));
        return jue.a;
    }
}
