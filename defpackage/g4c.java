package defpackage;

import android.view.View;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes2.dex */
public final class g4c extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ RecordControlsWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4c(Continuation continuation, RecordControlsWidget recordControlsWidget) {
        super(2, continuation);
        this.Y = recordControlsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws IOException {
        g4c g4cVar = (g4c) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        g4cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        g4c g4cVar = new g4c(continuation, this.Y);
        g4cVar.X = obj;
        return g4cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws IOException {
        wx3.H(obj);
        p3c p3cVar = (p3c) this.X;
        k77[] k77VarArr = RecordControlsWidget.m1;
        RecordControlsWidget recordControlsWidget = this.Y;
        View viewI0 = recordControlsWidget.I0();
        na1 na1Var = new na1(p3cVar, 4, recordControlsWidget);
        if (viewI0.isLaidOut()) {
            na1Var.invoke();
        } else if (!viewI0.isLaidOut() || viewI0.isLayoutRequested()) {
            viewI0.addOnLayoutChangeListener(new mp0(12, na1Var));
        } else {
            na1Var.invoke();
        }
        return jue.a;
    }
}
