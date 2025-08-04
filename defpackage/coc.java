package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class coc extends l5e implements i26 {
    public int X;
    public final /* synthetic */ doc Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public coc(doc docVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = docVar;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ((coc) n((ou3) obj, (Continuation) obj2)).o(jue.a);
        return pu3.a;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new coc(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        long jLongValue;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        doc docVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            long jLongValue2 = ((Number) docVar.x0.getValue()).longValue();
            this.X = 1;
            if (ek8.q(jLongValue2, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        do {
            grd grdVar = docVar.y0;
            do {
                value = grdVar.getValue();
            } while (!grdVar.b(value, new Long((System.currentTimeMillis() - this.Z) / 1000)));
            jLongValue = ((Number) docVar.x0.getValue()).longValue();
            this.X = 2;
        } while (ek8.q(jLongValue, this) != pu3Var);
        return pu3Var;
    }
}
