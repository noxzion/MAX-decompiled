package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hz4 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ iz4 Z;
    public final /* synthetic */ String w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz4(iz4 iz4Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Z = iz4Var;
        this.w0 = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hz4) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hz4 hz4Var = new hz4(this.Z, this.w0, continuation);
        hz4Var.Y = obj;
        return hz4Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        iz4 iz4Var = this.Z;
        try {
            if (i == 0) {
                wx3.H(obj);
                ou3 ou3Var2 = (ou3) this.Y;
                iz4Var.x0 = true;
                r7e r7eVar = dy4.a;
                String strA = dy4.a(this.w0);
                if (!n1g.A(ou3Var2)) {
                    return jueVar;
                }
                i03 i03Var = (i03) ((f03) iz4Var.b.getValue());
                boolean zF = hhd.f(i03Var.g.getString("app.pin_" + i03Var.s(), null), strA);
                l05 l05Var = iz4Var.X;
                if (!zF) {
                    taf.o(l05Var, jz4.b);
                    return jueVar;
                }
                taf.o(l05Var, jz4.a);
                this.Y = ou3Var2;
                this.X = 1;
                if (ek8.q(1000L, this) == pu3Var) {
                    return pu3Var;
                }
                ou3Var = ou3Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ou3Var = (ou3) this.Y;
                wx3.H(obj);
            }
            if (n1g.A(ou3Var)) {
                taf.o(iz4Var.Y, jueVar);
            }
            return jueVar;
        } finally {
            iz4Var.x0 = false;
        }
    }
}
