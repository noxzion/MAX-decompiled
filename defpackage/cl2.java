package defpackage;

import android.content.Context;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class cl2 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ChatScreen Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Z = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((cl2) n(obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        cl2 cl2Var = new cl2(continuation, this.Z);
        cl2Var.Y = obj;
        return cl2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            n62 n62Var = (n62) this.Y;
            k77[] k77VarArr = ChatScreen.n1;
            ChatScreen chatScreen = this.Z;
            e3e e3eVar = (e3e) chatScreen.J0.getValue();
            Context context = chatScreen.getContext();
            this.X = 1;
            Object objU = xs7.U(((n3a) ((pae) e3eVar.Y.getValue())).a(), new b3e(n62Var, e3eVar, context, null), this);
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
        return jueVar;
    }
}
