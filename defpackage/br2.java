package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class br2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kr2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br2(kr2 kr2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = kr2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((br2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new br2(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Long lValueOf;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            kr2 kr2Var = this.Y;
            udd.q(kr2Var.D0, "loadNext");
            hq2 hq2Var = (hq2) kr2Var.B0.getValue();
            boolean zIsEmpty = hq2Var.a.isEmpty();
            boolean z = hq2Var.b;
            if (zIsEmpty && z) {
                this.X = 1;
                if (kr2Var.d(this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                List list = hq2Var.a;
                if ((!list.isEmpty()) && z) {
                    rg5 rg5Var = new rg5(myc.L(new es(2, list), new hd1(22)));
                    if (rg5Var.hasNext()) {
                        lValueOf = Long.valueOf(((pi2) rg5Var.next()).z0);
                        while (rg5Var.hasNext()) {
                            Long lValueOf2 = Long.valueOf(((pi2) rg5Var.next()).z0);
                            if (lValueOf.compareTo(lValueOf2) > 0) {
                                lValueOf = lValueOf2;
                            }
                        }
                    } else {
                        lValueOf = null;
                    }
                    kr2Var.f(lValueOf != null ? lValueOf.longValue() : Long.MAX_VALUE);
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
