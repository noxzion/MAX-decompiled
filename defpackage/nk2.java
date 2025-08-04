package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class nk2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ pj5 Y;
    public final /* synthetic */ boolean Z = false;
    public final /* synthetic */ ChatScreen w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk2(t0c t0cVar, Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = t0cVar;
        this.w0 = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nk2) n((i05) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nk2 nk2Var = new nk2((t0c) this.Y, continuation, this.w0);
        nk2Var.X = obj;
        return nk2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        it8 it8Var;
        ChatScreen chatScreen = this.w0;
        wx3.H(obj);
        Object objA = ((i05) this.X).a();
        Throwable thA = mcc.a(objA);
        jue jueVar = jue.a;
        if (thA == null) {
            try {
                k77[] k77VarArr = ChatScreen.n1;
                i05 i05Var = (i05) chatScreen.B0().H0.a.getValue();
                if (i05Var == null || (it8Var = (it8) i05Var.a) == null || !it8Var.a) {
                    nu8.y(chatScreen.B0(), true, false, 2);
                    chatScreen.w0();
                } else {
                    nu8.z(chatScreen.B0(), 0, 3);
                }
                kccVar = jueVar;
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            if (!this.Z) {
                wx3.H(kccVar);
            }
        }
        return jueVar;
    }
}
