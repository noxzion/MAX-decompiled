package defpackage;

import kotlin.coroutines.Continuation;
import one.me.android.MainActivity;
import one.me.android.join.JoinChatWidget;

/* loaded from: classes.dex */
public final class m47 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ JoinChatWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m47(JoinChatWidget joinChatWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = joinChatWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        m47 m47Var = (m47) n((s47) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        m47Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        m47 m47Var = new m47(this.Y, continuation);
        m47Var.X = obj;
        return m47Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        s47 s47Var = (s47) this.X;
        k77[] k77VarArr = JoinChatWidget.B0;
        JoinChatWidget joinChatWidget = this.Y;
        if (joinChatWidget.requireActivity() instanceof efc) {
            joinChatWidget.getRouter().C();
            r47 r47Var = r47.c;
            long jLongValue = ((Number) s47Var.a).longValue();
            d34 d34VarP1 = r47Var.P1();
            mn mnVar = new mn(12);
            mnVar.b = ":chats";
            mnVar.T(Long.valueOf(jLongValue), "id");
            mnVar.T("local", "type");
            d34VarP1.c(mnVar.u(), null);
        } else {
            int i = MainActivity.e1;
            smc.m(joinChatWidget.requireActivity(), zu2.Z1(zu2.c, ((Number) s47Var.a).longValue(), "local", null, null, null, null, null, false, 508), null, null, 12);
        }
        joinChatWidget.r0(false);
        return jue.a;
    }
}
