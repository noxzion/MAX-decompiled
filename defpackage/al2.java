package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;
import one.me.chatscreen.videomsg.VideoMessageWidget;

/* loaded from: classes.dex */
public final class al2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        al2 al2Var = (al2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        al2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        al2 al2Var = new al2(continuation, this.Y);
        al2Var.X = obj;
        return al2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean zBooleanValue = ((Boolean) this.X).booleanValue();
        k77[] k77VarArr = ChatScreen.n1;
        ChatScreen chatScreen = this.Y;
        chatScreen.K0().setVisibility(zBooleanValue ? 0 : 8);
        n0c n0cVar = chatScreen.a1;
        if (zBooleanValue) {
            ax2 ax2Var = (ax2) n0cVar.T0(chatScreen, ChatScreen.n1[16]);
            if (!hhd.f(ax2Var.b(), "video_msg_controller")) {
                vgc vgcVar = new vgc(new VideoMessageWidget(), null, null, null, false, -1);
                vgcVar.d("video_msg_controller");
                ax2Var.a.R(vgcVar);
            }
        } else {
            ((ax2) n0cVar.T0(chatScreen, ChatScreen.n1[16])).a.P(hw4.a, null);
        }
        return jue.a;
    }
}
