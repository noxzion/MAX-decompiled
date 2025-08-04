package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class cq4 extends l5e implements i26 {
    public long X;
    public int Y;
    public final /* synthetic */ dq4 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq4(dq4 dq4Var, Continuation continuation) {
        super(2, continuation);
        this.Z = dq4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ((cq4) n((ou3) obj, (Continuation) obj2)).o(jue.a);
        return pu3.a;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new cq4(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        long jCurrentTimeMillis;
        Object value;
        long jLongValue;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        dq4 dq4Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue2 = ((Number) dq4Var.c.getValue()).longValue();
            this.X = jCurrentTimeMillis;
            this.Y = 1;
            if (ek8.q(jLongValue2, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.X;
            wx3.H(obj);
        }
        do {
            grd grdVar = dq4Var.d;
            do {
                value = grdVar.getValue();
            } while (!grdVar.b(value, new Long((System.currentTimeMillis() - jCurrentTimeMillis) / 1000)));
            jLongValue = ((Number) dq4Var.c.getValue()).longValue();
            this.X = jCurrentTimeMillis;
            this.Y = 2;
        } while (ek8.q(jLongValue, this) != pu3Var);
        return pu3Var;
    }
}
