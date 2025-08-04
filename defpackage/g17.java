package defpackage;

import kotlin.coroutines.Continuation;
import one.me.inviteactions.invitebyphone.InviteByPhoneScreen;

/* loaded from: classes.dex */
public final class g17 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ InviteByPhoneScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g17(Continuation continuation, InviteByPhoneScreen inviteByPhoneScreen) {
        super(2, continuation);
        this.Y = inviteByPhoneScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        g17 g17Var = (g17) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        g17Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        g17 g17Var = new g17(continuation, this.Y);
        g17Var.X = obj;
        return g17Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        iv3 iv3Var = (iv3) this.X;
        v3a v3aVar = iv3Var.a;
        k77[] k77VarArr = InviteByPhoneScreen.F0;
        InviteByPhoneScreen inviteByPhoneScreen = this.Y;
        inviteByPhoneScreen.getClass();
        k77 k77Var = InviteByPhoneScreen.F0[6];
        inviteByPhoneScreen.D0.b(inviteByPhoneScreen, v3aVar);
        b07 b07Var = inviteByPhoneScreen.C0;
        t97 t97Var = inviteByPhoneScreen.B0;
        int i = iv3Var.b;
        v3a v3aVar2 = iv3Var.a;
        if (b07Var == null) {
            b07 b07Var2 = new b07((loa) t97Var.getValue(), v3aVar2.a, v3aVar2.b, i);
            inviteByPhoneScreen.C0 = b07Var2;
            inviteByPhoneScreen.n0().A0.addTextChangedListener(b07Var2);
        } else {
            b07Var.b(v3aVar2.b, v3aVar2.a);
            b07 b07Var3 = inviteByPhoneScreen.C0;
            if (b07Var3 != null) {
                b07Var3.Y = i;
            }
        }
        r17 r17VarO0 = inviteByPhoneScreen.o0();
        loa loaVar = (loa) t97Var.getValue();
        cpa cpaVarE = loaVar.e(v3aVar2.a);
        r17VarO0.D0 = !loaVar.m(cpaVarE) ? Integer.MAX_VALUE : loaVar.d(cpaVarE, 1).length();
        CharSequence charSequenceA = iv3Var.c.a(inviteByPhoneScreen.getContext());
        if (charSequenceA == null) {
            charSequenceA = "";
        }
        y7a y7aVarN0 = inviteByPhoneScreen.n0();
        y7aVarN0.setHint(charSequenceA);
        y7aVarN0.setCountry(v3aVar2);
        return jue.a;
    }
}
