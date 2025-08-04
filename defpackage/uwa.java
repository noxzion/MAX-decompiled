package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.pip.PipScreen;

/* loaded from: classes.dex */
public final class uwa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PipScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uwa(PipScreen pipScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = pipScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        uwa uwaVar = (uwa) n((bga) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        uwaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        uwa uwaVar = new uwa(this.Y, continuation);
        uwaVar.X = obj;
        return uwaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        bga bgaVar = (bga) this.X;
        k77[] k77VarArr = PipScreen.o;
        cf1 cf1Var = ((nwa) this.Y.b.getValue()).c;
        if (cf1Var != null) {
            cf1Var.d(bgaVar);
        }
        return jue.a;
    }
}
