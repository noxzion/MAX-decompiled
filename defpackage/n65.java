package defpackage;

import kotlin.coroutines.Continuation;
import one.me.android.externalcallback.ExternalCallbackWidget;

/* loaded from: classes.dex */
public final class n65 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ExternalCallbackWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n65(Continuation continuation, ExternalCallbackWidget externalCallbackWidget) {
        super(2, continuation);
        this.Y = externalCallbackWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        n65 n65Var = (n65) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        n65Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        n65 n65Var = new n65(continuation, this.Y);
        n65Var.X = obj;
        return n65Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        boolean z = sg9Var instanceof a34;
        ExternalCallbackWidget externalCallbackWidget = this.Y;
        if (z) {
            sr7.c.R1((a34) sg9Var);
        } else if (sg9Var instanceof i65) {
            hba hbaVar = new hba(externalCallbackWidget);
            hbaVar.h(((i65) sg9Var).b);
            hbaVar.j();
        } else {
            boolean z2 = sg9Var instanceof h65;
        }
        externalCallbackWidget.r0(false);
        return jue.a;
    }
}
