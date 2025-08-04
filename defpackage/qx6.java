package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.login.inputname.InputNameScreen;

/* loaded from: classes2.dex */
public final class qx6 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ InputNameScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx6(Continuation continuation, InputNameScreen inputNameScreen) {
        super(2, continuation);
        this.Y = inputNameScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        qx6 qx6Var = (qx6) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        qx6Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qx6 qx6Var = new qx6(continuation, this.Y);
        qx6Var.X = obj;
        return qx6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        h05 h05Var = (h05) this.X;
        k77[] k77VarArr = InputNameScreen.F0;
        InputNameScreen inputNameScreen = this.Y;
        inputNameScreen.l0().setActiveButtonLoaderState(false);
        boolean z = h05Var instanceof ix6;
        kda kdaVar = kda.a;
        if (z) {
            ix6 ix6Var = (ix6) h05Var;
            String strValueOf = String.valueOf(((mge) ix6Var.a).a(inputNameScreen.getContext()));
            int iT = hr1.t(ix6Var.c);
            if (iT == 0) {
                inputNameScreen.m0().d(strValueOf, kdaVar);
            } else if (iT == 1) {
                inputNameScreen.n0().d(strValueOf, kdaVar);
            } else if (iT != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (h05Var instanceof uf6) {
            int iT2 = hr1.t(((uf6) h05Var).a);
            if (iT2 == 0) {
                inputNameScreen.m0().a();
            } else if (iT2 == 1) {
                inputNameScreen.n0().a();
            } else if (iT2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (h05Var instanceof a8c) {
            so7 so7Var = (so7) ((a8c) h05Var).a;
            if (so7Var instanceof ro7) {
                ro7 ro7Var = (ro7) so7Var;
                ((c70) inputNameScreen.x0.getValue()).a(new b70(ro7Var.e));
                inputNameScreen.a.getClass();
                CharSequence charSequenceA = ro7Var.c.a(inputNameScreen.getContext());
                if (charSequenceA != null) {
                    mge mgeVar = ro7Var.d;
                    CharSequence charSequenceA2 = mgeVar != null ? mgeVar.a(inputNameScreen.getContext()) : null;
                    hba hbaVar = new hba(inputNameScreen);
                    hbaVar.i(charSequenceA);
                    hbaVar.b(charSequenceA2);
                    hbaVar.e(1);
                    hbaVar.j();
                }
            } else {
                if (!(so7Var instanceof qo7)) {
                    throw new NoWhenBranchMatchedException();
                }
                inputNameScreen.m0().d(String.valueOf(((qo7) so7Var).c.a(inputNameScreen.getContext())), kdaVar);
            }
        } else if (h05Var instanceof hed) {
            inputNameScreen.n0().setHint(d8.u(inputNameScreen.getContext(), utb.oneme_login_input_name_hint_surname_short));
            inputNameScreen.n0().d(d8.u(inputNameScreen.getContext(), utb.oneme_login_input_name_surname_placeholder), kda.b);
        } else if (h05Var instanceof vf6) {
            inputNameScreen.n0().setHint(d8.u(inputNameScreen.getContext(), utb.oneme_login_input_name_hint_surname));
            inputNameScreen.n0().a();
        } else if (h05Var instanceof ged) {
            bm3.H(inputNameScreen.m0().a);
        }
        return jue.a;
    }
}
