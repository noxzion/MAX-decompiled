package defpackage;

import kotlin.coroutines.Continuation;
import one.me.startconversation.StartConversationScreen;

/* loaded from: classes2.dex */
public final class vpd extends l5e implements i26 {
    public int X;
    public final /* synthetic */ StartConversationScreen Y;
    public final /* synthetic */ z96 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vpd(StartConversationScreen startConversationScreen, z96 z96Var, Continuation continuation) {
        super(2, continuation);
        this.Y = startConversationScreen;
        this.Z = z96Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vpd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vpd(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        z96 z96Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = StartConversationScreen.L0;
            dqd dqdVarM0 = this.Y.m0();
            uj3 uj3Var = z96Var.Y;
            this.X = 1;
            Object objU = xs7.U(((n3a) ((pae) dqdVarM0.o.getValue())).b(), new bqd(dqdVarM0, uj3Var, null), this);
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        mpd mpdVar = mpd.c;
        long j = z96Var.a;
        mpdVar.getClass();
        mpdVar.P1().b(":profile?id=" + j + "&type=contact", null);
        return jueVar;
    }
}
