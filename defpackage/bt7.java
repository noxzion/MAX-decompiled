package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bt7 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ez2 Z;
    public final /* synthetic */ int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt7(ez2 ez2Var, int i, Continuation continuation) {
        super(2, continuation);
        this.Z = ez2Var;
        this.w0 = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bt7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        bt7 bt7Var = new bt7(this.Z, this.w0, continuation);
        bt7Var.Y = obj;
        return bt7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        ez2 ez2Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var2 = (ou3) this.Y;
            nfc nfcVar = (nfc) ez2Var.c;
            this.Y = ou3Var2;
            this.X = 1;
            bv6 bv6Var = (bv6) nfcVar.b;
            Object objU = xs7.U(((n3a) bv6Var.c).b(), new pu6(bv6Var, null), this);
            if (objU == pu3Var) {
                return pu3Var;
            }
            ou3Var = ou3Var2;
            obj = objU;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ou3Var = (ou3) this.Y;
            wx3.H(obj);
        }
        ncc nccVar = (ncc) obj;
        udd.q("ez2", "onStateChanged: allMediaCountResult is " + nccVar);
        if (nccVar instanceof jcc) {
            udd.S("ez2", "onStateChanged: error", ((jcc) nccVar).a);
        } else {
            if (!(nccVar instanceof lcc)) {
                throw new NoWhenBranchMatchedException();
            }
            if (this.w0 != ((Number) ((lcc) nccVar).a).intValue() && n1g.A(ou3Var)) {
                ((s16) ez2Var.o).invoke();
            }
        }
        return jue.a;
    }
}
