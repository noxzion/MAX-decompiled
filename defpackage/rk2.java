package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;
import one.me.keyboardmedia.MediaKeyboardWidget;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes.dex */
public final class rk2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        rk2 rk2Var = (rk2) n((i05) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        rk2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        rk2 rk2Var = new rk2(continuation, this.Y);
        rk2Var.X = obj;
        return rk2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        z68 z68Var;
        wx3.H(obj);
        kt8 kt8Var = (kt8) ((i05) this.X).a;
        k77[] k77VarArr = ChatScreen.n1;
        ChatScreen chatScreen = this.Y;
        chatScreen.getClass();
        int iT = hr1.t(kt8Var.a);
        if (iT != 0) {
            ex8 ex8Var = ex8.a;
            if (iT == 1) {
                i22 i22Var = (i22) chatScreen.L0().Z0.a.getValue();
                if (i22Var != null) {
                    k77[] k77VarArr2 = ChatScreen.n1;
                    k77 k77Var = k77VarArr2[13];
                    n0c n0cVar = chatScreen.W0;
                    if (!((sgc) n0cVar.T0(chatScreen, k77Var)).n()) {
                        sgc sgcVar = (sgc) n0cVar.T0(chatScreen, k77VarArr2[13]);
                        MediaKeyboardWidget mediaKeyboardWidget = new MediaKeyboardWidget(chatScreen.O0, i22Var.a, false, 4, null);
                        mediaKeyboardWidget.o = chatScreen.c1;
                        sgcVar.R(n06.f(mediaKeyboardWidget, null, null));
                    }
                    int i = e87.a;
                    if (e87.b(e87.c)) {
                        taf.o(chatScreen.D0().w0, ex8Var);
                    }
                    if (chatScreen.M0()) {
                        eaf.l(chatScreen.x0(), null);
                        eaf.l((az1) chatScreen.P0.T0(chatScreen, k77VarArr2[6]), null);
                        t9f.u(chatScreen.x0(), null);
                    }
                    chatScreen.I0().a.P(hw4.a, null);
                    z68 z68Var2 = chatScreen.X0;
                    if (z68Var2 != null) {
                        z68Var2.f();
                    }
                }
            } else if (iT == 2) {
                z68 z68Var3 = chatScreen.X0;
                if (z68Var3 != null && z68Var3.l) {
                    taf.o(chatScreen.D0().w0, ex8Var);
                }
                MessageWriteWidget messageWriteWidgetC0 = chatScreen.C0();
                if (messageWriteWidgetC0 != null) {
                    messageWriteWidgetC0.p0().e(true);
                }
                e07.B(new ck5(ez3.e0(new zi1(e87.f, 9), 1), new xk2(null, chatScreen), 5), chatScreen.getViewLifecycleScope());
            } else if (iT == 3 && (z68Var = chatScreen.X0) != null && z68Var.l) {
                taf.o(chatScreen.D0().w0, ex8Var);
            }
        } else {
            z68 z68Var4 = chatScreen.X0;
            if (z68Var4 != null) {
                k77[] k77VarArr3 = z68.m;
                z68Var4.e(true);
            }
        }
        return jue.a;
    }
}
