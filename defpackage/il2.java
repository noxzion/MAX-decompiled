package defpackage;

import android.net.Uri;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class il2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        il2 il2Var = (il2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        il2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        il2 il2Var = new il2(continuation, this.Y);
        il2Var.X = obj;
        return il2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        au8 au8Var = (au8) this.X;
        k77[] k77VarArr = ChatScreen.n1;
        ChatScreen chatScreen = this.Y;
        chatScreen.getClass();
        if (au8Var instanceof wt8) {
            chatScreen.L0().s();
            nn2 nn2VarL0 = chatScreen.L0();
            jv5 jv5Var = ((wt8) au8Var).a;
            i22 i22Var = (i22) nn2VarL0.Z0.a.getValue();
            if (i22Var != null) {
                taf.n(nn2VarL0, ((n3a) nn2VarL0.u()).b(), null, new km2(i22Var.a, nn2VarL0, jv5Var, null), 2);
            }
        } else if (au8Var instanceof xt8) {
            nn2 nn2VarL02 = chatScreen.L0();
            Uri uri = ((xt8) au8Var).a;
            Long lW = chatScreen.B0().w();
            qod qodVarD = xs7.D(nn2VarL02.a, ((n3a) nn2VarL02.u()).b(), ru3.b, new xm2(nn2VarL02, uri, lW, null));
            nn2VarL02.M0.o1(nn2VarL02, nn2.g1[0], qodVarD);
        } else if (au8Var instanceof yt8) {
            ((yt8) au8Var).getClass();
            chatScreen.N0(true);
        } else if (hhd.f(au8Var, zt8.a)) {
            chatScreen.O0();
        } else {
            if (!(au8Var instanceof vt8)) {
                throw new NoWhenBranchMatchedException();
            }
            nn2 nn2VarL03 = chatScreen.L0();
            CharSequence charSequence = ((vt8) au8Var).a;
            Long lU = chatScreen.B0().u();
            k77[] k77VarArr2 = nn2.g1;
            nn2VarL03.t(charSequence, lU, null, false);
            nu8.C(chatScreen.B0(), null, null, null, 14);
        }
        return jue.a;
    }
}
