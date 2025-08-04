package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class mk2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mk2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mk2(continuation, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            ChatScreen chatScreen = this.Y;
            if (chatScreen.getView() == null) {
                return jueVar;
            }
            pj5 pj5VarZ = ez3.z(new v11(chatScreen.F0().Y, chatScreen.L0().e1, new c3(chatScreen, null, 6), 4));
            lk2 lk2Var = new lk2(null, chatScreen);
            this.X = 1;
            Object objC = pj5VarZ.c(new bk5(bl9.a, lk2Var, 4), this);
            if (objC != pu3Var) {
                objC = jueVar;
            }
            if (objC != pu3Var) {
                objC = jueVar;
            }
            if (objC == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
