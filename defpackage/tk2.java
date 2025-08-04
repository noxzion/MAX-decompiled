package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;
import one.me.sdk.messagewrite.mention.SuggestionsWidget;

/* loaded from: classes.dex */
public final class tk2 extends l5e implements i26 {
    public final /* synthetic */ ChatScreen X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.X = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        tk2 tk2Var = (tk2) n((q2e) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        tk2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new tk2(continuation, this.X);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = ChatScreen.n1;
        ChatScreen chatScreen = this.X;
        if (chatScreen.I0().a() == null) {
            ax2 ax2VarI0 = chatScreen.I0();
            boolean zF = hhd.f(ax2VarI0.b(), "SuggestionsWidgetTag");
            String str = chatScreen.O0;
            if (!zF) {
                vgc vgcVar = new vgc(new SuggestionsWidget(str, null), null, null, null, false, -1);
                vgcVar.d("SuggestionsWidgetTag");
                ax2VarI0.a.R(vgcVar);
            }
            sgc childRouter = chatScreen.getChildRouter(chatScreen.H0());
            childRouter.e = 1;
            childRouter.Q(false);
            if (!childRouter.n()) {
                childRouter.R(n06.f(new SuggestionsWidget(str, null), null, null));
            }
        }
        return jue.a;
    }
}
