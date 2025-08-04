package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profile.screens.members.ChatAdminsScreen;

/* loaded from: classes2.dex */
public final class r22 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatAdminsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r22(ChatAdminsScreen chatAdminsScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = chatAdminsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        r22 r22Var = (r22) n((kj8) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        r22Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        r22 r22Var = new r22(this.Y, continuation);
        r22Var.X = obj;
        return r22Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String strU;
        wx3.H(obj);
        kj8 kj8Var = (kj8) this.X;
        boolean z = kj8Var instanceof gj8;
        ChatAdminsScreen chatAdminsScreen = this.Y;
        if (z) {
            kdb kdbVar = kdb.c;
            k77[] k77VarArr = ChatAdminsScreen.A0;
            long jM0 = chatAdminsScreen.m0();
            long j = ((gj8) kj8Var).a;
            kdbVar.getClass();
            kdbVar.R1(kdb.b2(jM0, j));
        } else if (kj8Var instanceof fj8) {
            fj8 fj8Var = (fj8) kj8Var;
            int i = fj8Var.a;
            k77[] k77VarArr2 = ChatAdminsScreen.A0;
            chatAdminsScreen.getClass();
            if (i == j8a.p0) {
                y22 y22VarL0 = chatAdminsScreen.l0();
                ap3 ap3Var = (ap3) y22VarL0.o.getValue();
                long j2 = fj8Var.b;
                ez3.N(ez3.J(new djc(new v22(ap3Var.c(j2), null, y22VarL0, j2)), ((n3a) ((pae) y22VarL0.X.getValue())).b()), y22VarL0.a);
            }
        } else if (kj8Var instanceof hj8) {
            if (((hj8) kj8Var).a == j8a.t0) {
                kdb kdbVar2 = kdb.c;
                k77[] k77VarArr3 = ChatAdminsScreen.A0;
                long jM02 = chatAdminsScreen.m0();
                kdbVar2.P1().b(":profile/add-admins?chat_id=" + jM02, null);
            }
        } else if (kj8Var instanceof jj8) {
            if (((Boolean) chatAdminsScreen.Z.getValue()).booleanValue()) {
                kdb kdbVar3 = kdb.c;
                long jM03 = chatAdminsScreen.m0();
                long jLongValue = ((Number) chatAdminsScreen.w0.getValue()).longValue();
                kdbVar3.getClass();
                kdbVar3.R1(kdb.b2(jM03, jLongValue));
            } else {
                hba hbaVar = new hba(chatAdminsScreen);
                hbaVar.i(d8.u(chatAdminsScreen.getContext(), cic.w2));
                hbaVar.j();
            }
        } else {
            if (!(kj8Var instanceof ij8)) {
                throw new NoWhenBranchMatchedException();
            }
            if (((Boolean) chatAdminsScreen.Z.getValue()).booleanValue()) {
                kdb kdbVar4 = kdb.c;
                long jM04 = chatAdminsScreen.m0();
                long j3 = ((ij8) kj8Var).a;
                kdbVar4.getClass();
                kdbVar4.R1(kdb.b2(jM04, j3));
            } else {
                hba hbaVar2 = new hba(chatAdminsScreen);
                i22 i22VarQ = chatAdminsScreen.l0().q();
                if (i22VarQ == null || !i22VarQ.G()) {
                    strU = d8.u(chatAdminsScreen.getContext(), cic.B);
                } else {
                    strU = d8.u(chatAdminsScreen.getContext(), cic.w);
                }
                hbaVar2.i(strU);
                hbaVar2.j();
            }
        }
        return jue.a;
    }
}
