package defpackage;

import kotlin.coroutines.Continuation;
import one.me.profile.screens.changeowner.ChangeOwnerScreen;

/* loaded from: classes2.dex */
public final class yz1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChangeOwnerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz1(Continuation continuation, ChangeOwnerScreen changeOwnerScreen) {
        super(2, continuation);
        this.Y = changeOwnerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        yz1 yz1Var = (yz1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        yz1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yz1 yz1Var = new yz1(continuation, this.Y);
        yz1Var.X = obj;
        return yz1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        kj8 kj8Var = (kj8) this.X;
        boolean z = kj8Var instanceof gj8;
        ChangeOwnerScreen changeOwnerScreen = this.Y;
        if (z) {
            k77[] k77VarArr = ChangeOwnerScreen.y0;
            e02 e02Var = (e02) changeOwnerScreen.Y.getValue();
            long j = ((gj8) kj8Var).a;
            boolean zM0 = changeOwnerScreen.m0();
            tf3 tf3Var = (tf3) ((ap3) e02Var.X.getValue()).c(j).a.getValue();
            String strD = tf3Var != null ? tf3Var.d() : null;
            if (strD == null) {
                strD = "";
            }
            i22 i22Var = (i22) ((aw2) ((bv2) e02Var.o.getValue())).m(e02Var.b).a.getValue();
            if (i22Var != null) {
                taf.o(e02Var.Z, new c02(new hge(zM0 ? l8a.d0 : l8a.k0), i22Var.G() ? new jge(l8a.g0, cs.g0(new Object[]{strD, i22Var.p()})) : new jge(l8a.i0, cs.g0(new Object[]{i22Var.p(), strD})), j));
            }
        } else if (kj8Var instanceof jj8) {
            hba hbaVar = new hba(changeOwnerScreen);
            hbaVar.i(d8.u(changeOwnerScreen.getContext(), cic.w2));
            hbaVar.j();
        }
        return jue.a;
    }
}
