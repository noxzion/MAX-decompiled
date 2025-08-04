package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ut2 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ fu2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut2(fu2 fu2Var, Continuation continuation) {
        super(2, continuation);
        this.Z = fu2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ut2) n((ArrayList) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ut2 ut2Var = new ut2(this.Z, continuation);
        ut2Var.Y = obj;
        return ut2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        fu2 fu2Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            ArrayList arrayList = (ArrayList) this.Y;
            fu2Var.L0.setValue(arrayList);
            if (fu2.q(fu2Var, (hq2) fu2Var.K0.a.getValue())) {
                fu2Var.M0.setValue(arrayList);
            }
            int i2 = zp4.o;
            long jP = mt0.P(1, eq4.MINUTES);
            this.X = 1;
            if (ek8.r(jP, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        fu2Var.u();
        return jue.a;
    }
}
