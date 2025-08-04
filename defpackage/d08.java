package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d08 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ i08 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d08(i08 i08Var, Continuation continuation) {
        super(2, continuation);
        this.Y = i08Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((d08) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new d08(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        boolean z;
        int i;
        pu3 pu3Var = pu3.a;
        int i2 = this.X;
        if (i2 == 0) {
            wx3.H(obj);
            i08 i08Var = this.Y;
            CharSequence charSequence = i08.q(i08Var).f.k;
            t97 t97Var = i08Var.o;
            ((wk7) t97Var.getValue()).f.k = null;
            grd grdVar = i08Var.w0;
            int iOrdinal = ((qz) grdVar.getValue()).ordinal();
            if (iOrdinal == 0) {
                z = false;
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                z = true;
            }
            pwc pwcVar = ((wk7) t97Var.getValue()).f;
            qz qzVar = (qz) grdVar.getValue();
            qzVar.getClass();
            int i3 = pz.$EnumSwitchMapping$0[qzVar.ordinal()];
            if (i3 != 1) {
                i = 2;
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = 3;
            }
            pwcVar.p(i);
            taf.o(i08Var.A0, new vz7(charSequence, ((wk7) t97Var.getValue()).f.d(), z));
            vy7 vy7Var = new vy7(true);
            this.X = 1;
            if (i08Var.x0.o(vy7Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
