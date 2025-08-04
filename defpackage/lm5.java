package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public final class lm5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ lc9 w0;
    public final /* synthetic */ Object x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm5(pj5 pj5Var, grd grdVar, Object obj, Continuation continuation) {
        super(2, continuation);
        this.Z = pj5Var;
        this.w0 = grdVar;
        this.x0 = obj;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((lm5) n((tcd) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lm5 lm5Var = new lm5(this.Z, (grd) this.w0, this.x0, continuation);
        lm5Var.Y = obj;
        return lm5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            int iOrdinal = ((tcd) this.Y).ordinal();
            lc9 lc9Var = this.w0;
            if (iOrdinal == 0) {
                this.X = 1;
                if (this.Z.c(lc9Var, this) == pu3Var) {
                    return pu3Var;
                }
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                Symbol symbol = icd.a;
                Object obj2 = this.x0;
                if (obj2 == symbol) {
                    lc9Var.f();
                } else {
                    lc9Var.g(obj2);
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
