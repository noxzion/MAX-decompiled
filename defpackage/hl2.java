package defpackage;

import android.view.View;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes.dex */
public final class hl2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hl2 hl2Var = (hl2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hl2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hl2 hl2Var = new hl2(continuation, this.Y);
        hl2Var.X = obj;
        return hl2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        MessageWriteWidget messageWriteWidgetC0;
        View view;
        wx3.H(obj);
        mx8 mx8Var = (mx8) this.X;
        boolean z = mx8Var instanceof lx8;
        ChatScreen chatScreen = this.Y;
        if (z) {
            k77[] k77VarArr = ChatScreen.n1;
            Long lW = chatScreen.B0().w();
            lx8 lx8Var = (lx8) mx8Var;
            long j = lx8Var.a;
            if (lW != null && lW.longValue() == j && (messageWriteWidgetC0 = chatScreen.C0()) != null && (view = messageWriteWidgetC0.getView()) != null) {
                view.requestFocus();
            }
            chatScreen.B0().D(new Long(lx8Var.a));
        } else if (mx8Var instanceof kx8) {
            k77[] k77VarArr2 = ChatScreen.n1;
            nu8 nu8VarB0 = chatScreen.B0();
            Long l = new Long(((kx8) mx8Var).a);
            MessageWriteWidget messageWriteWidgetC02 = chatScreen.C0();
            CharSequence text = messageWriteWidgetC02 != null ? messageWriteWidgetC02.p0().getText() : null;
            MessageWriteWidget messageWriteWidgetC03 = chatScreen.C0();
            nu8.C(nu8VarB0, l, text, messageWriteWidgetC03 != null ? new Integer(messageWriteWidgetC03.p0().getCursorPosition()) : null, 8);
        } else if (mx8Var instanceof ix8) {
            k77[] k77VarArr3 = ChatScreen.n1;
            if (chatScreen.G0().getState() == paa.c || chatScreen.G0().getState() == paa.o) {
                chatScreen.G0().b();
            }
        } else {
            if (!(mx8Var instanceof jx8)) {
                throw new NoWhenBranchMatchedException();
            }
            k77[] k77VarArr4 = ChatScreen.n1;
            nn2 nn2VarL0 = chatScreen.L0();
            String str = ((jx8) mx8Var).a;
            Long lW2 = chatScreen.B0().w();
            pt8 pt8VarV = chatScreen.B0().v();
            i22 i22Var = (i22) nn2VarL0.Z0.a.getValue();
            if (i22Var != null) {
                nn2VarL0.R0.o1(nn2VarL0, nn2.g1[5], xs7.D(nn2VarL0.a, ((n3a) nn2VarL0.u()).b(), ru3.b, new um2(str, i22Var, nn2VarL0, lW2, pt8VarV, null)));
            }
        }
        return jue.a;
    }
}
