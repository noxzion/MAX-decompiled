package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;

/* loaded from: classes.dex */
public final class pf2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMediaViewerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf2(Continuation continuation, ChatMediaViewerScreen chatMediaViewerScreen) {
        super(2, continuation);
        this.Y = chatMediaViewerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pf2 pf2Var = (pf2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pf2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pf2 pf2Var = new pf2(continuation, this.Y);
        pf2Var.X = obj;
        return pf2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        js3 js3Var = (js3) this.X;
        k77[] k77VarArr = ChatMediaViewerScreen.O0;
        ChatMediaViewerScreen chatMediaViewerScreen = this.Y;
        chatMediaViewerScreen.getClass();
        if (hhd.f(js3Var, fs3.a)) {
            if (chatMediaViewerScreen.K0 >= 0.0f) {
                chatMediaViewerScreen.z0().g(chatMediaViewerScreen.K0);
                chatMediaViewerScreen.K0 = -1.0f;
                chatMediaViewerScreen.y0().b(false);
            } else {
                chatMediaViewerScreen.K0 = chatMediaViewerScreen.z0().e();
                chatMediaViewerScreen.z0().g(0.0f);
                chatMediaViewerScreen.y0().b(true);
            }
        } else if (hhd.f(js3Var, hs3.a)) {
            chatMediaViewerScreen.L0 = true;
        } else if (js3Var instanceof is3) {
            chatMediaViewerScreen.L0 = false;
            chatMediaViewerScreen.z0().I0(((is3) js3Var).a);
        } else if (js3Var instanceof gs3) {
            ah2 ah2VarB0 = chatMediaViewerScreen.B0();
            ah2VarB0.g1.o1(ah2VarB0, ah2.h1[3], xs7.D(ah2VarB0.a, ((n3a) ah2VarB0.x0).b(), ru3.b, new hg2(ah2VarB0, ((gs3) js3Var).a, null)));
        } else {
            if (!hhd.f(js3Var, es3.a)) {
                throw new NoWhenBranchMatchedException();
            }
            chatMediaViewerScreen.B0().E(a2a.c);
        }
        return jue.a;
    }
}
