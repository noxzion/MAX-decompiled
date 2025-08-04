package defpackage;

import java.util.Collections;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zh2 extends l5e implements i26 {
    public final /* synthetic */ di2 X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh2(di2 di2Var, long j, Continuation continuation) {
        super(2, continuation);
        this.X = di2Var;
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zh2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zh2(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String strD;
        wx3.H(obj);
        di2 di2Var = this.X;
        ap3 ap3Var = (ap3) di2Var.X.getValue();
        long j = this.Y;
        tf3 tf3Var = (tf3) ap3Var.c(j).a.getValue();
        jue jueVar = jue.a;
        if (tf3Var != null && (strD = tf3Var.d()) != null) {
            int iT = hr1.t(di2Var.A0);
            l05 l05Var = di2Var.B0;
            if (iT == 0) {
                taf.o(l05Var, pfa.k(Collections.singletonList(new Long(j)), new jge(l8a.i2, cs.g0(new Object[]{strD})), null));
            } else {
                if (iT != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                taf.o(l05Var, pfa.l(Collections.singletonList(new Long(j)), new jge(l8a.j2, cs.g0(new Object[]{strD})), null));
            }
        }
        return jueVar;
    }
}
