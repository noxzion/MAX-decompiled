package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cz8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zz8 Y;
    public final /* synthetic */ List Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz8(zz8 zz8Var, List list, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
        this.Z = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((cz8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new cz8(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Long l;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        zz8 zz8Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            i22 i22Var = (i22) zz8Var.r1.a.getValue();
            if (i22Var != null && (l = (Long) o23.X(this.Z)) != null) {
                long jLongValue = l.longValue();
                pj2 pj2Var = (pj2) zz8Var.S0.getValue();
                long j = i22Var.b.a;
                this.X = 1;
                if (pj2Var.a(i22Var.a, j, jLongValue, false, this) == pu3Var) {
                    return pu3Var;
                }
            }
            return jueVar;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wx3.H(obj);
        taf.o(zz8Var.y1, qr8.a);
        return jueVar;
    }
}
