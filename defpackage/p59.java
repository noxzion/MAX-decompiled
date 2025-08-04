package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class p59 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ r59 Y;
    public final /* synthetic */ long[] Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p59(r59 r59Var, Continuation continuation, long[] jArr) {
        super(2, continuation);
        this.Y = r59Var;
        this.Z = jArr;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((p59) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new p59(this.Y, continuation, this.Z);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        try {
            if (i == 0) {
                wx3.H(obj);
                pk pkVar = (pk) this.Y.b.getValue();
                pn2 pn2Var = new pn2(this.Z);
                this.X = 1;
                obj = ((gy9) pkVar).K(pn2Var, this);
                if (obj == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
            long[] jArr = this.Z;
            wj3 wj3Var = (wj3) obj;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, "MissedContactsController", "success CONTACT_INFO request: " + wj3Var + "; " + cs.b0(jArr, ", ", "", "", -1, "...", null) + "}", null);
            }
            return (wj3) obj;
        } catch (Throwable th) {
            udd.s("MissedContactsController", "fail to fetch contact info ".concat(cs.b0(this.Z, ", ", "", "", -1, "...", null)), th);
            return null;
        }
    }
}
