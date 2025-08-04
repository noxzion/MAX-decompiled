package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class uk2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        uk2 uk2Var = (uk2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        uk2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        uk2 uk2Var = new uk2(continuation, this.Y);
        uk2Var.X = obj;
        return uk2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        wia wiaVar = (wia) this.X;
        hp2 hp2Var = (hp2) wiaVar.a;
        yrc yrcVar = (yrc) wiaVar.b;
        k77[] k77VarArr = ChatScreen.n1;
        ChatScreen chatScreen = this.Y;
        if (hhd.f(chatScreen.J0().getRightActions(), yda.a)) {
            chatScreen.J0().setRightActions(hp2Var.g);
        }
        chatScreen.J0().setTitle(hp2Var.b);
        ChatScreen.u0(chatScreen, chatScreen.J0(), hp2Var.d);
        nea neaVarJ0 = chatScreen.J0();
        mge mgeVar = hp2Var.c;
        neaVarJ0.setSubtitle(mgeVar != null ? mgeVar.a(chatScreen.getContext()) : null);
        chatScreen.J0().setAvatar(new eea(hp2Var.a, hp2Var.f, hp2Var.e));
        boolean z = yrcVar instanceof vrc;
        paa paaVar = paa.o;
        paa paaVar2 = paa.c;
        if (z) {
            if (chatScreen.G0().getState() == paaVar2 || chatScreen.G0().getState() == paaVar) {
                chatScreen.G0().b();
            }
        } else if (yrcVar instanceof wrc) {
            if (chatScreen.G0().getState() != paaVar2 && chatScreen.G0().getState() != paaVar) {
                chatScreen.J0().f(false);
                raa raaVarG0 = chatScreen.G0();
                raaVarG0.setExpandWithAnimation(((wrc) yrcVar).a);
                raaVarG0.c(true);
            }
        } else if (!(yrcVar instanceof urc)) {
            throw new NoWhenBranchMatchedException();
        }
        return jue.a;
    }
}
