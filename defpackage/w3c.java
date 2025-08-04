package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w3c extends l5e implements i26 {
    public int X;
    public final /* synthetic */ y3c Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3c(y3c y3cVar, Continuation continuation) {
        super(2, continuation);
        this.Y = y3cVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ((w3c) n((ou3) obj, (Continuation) obj2)).o(jue.a);
        return pu3.a;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new w3c(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            if (ek8.q(50L, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        do {
            k77[] k77VarArr = y3c.N0;
            y3c y3cVar = this.Y;
            o60 o60Var = (o60) y3cVar.z0.getValue();
            if (o60Var != null) {
                int iA = y3cVar.v().a();
                ArrayList arrayList = o60Var.a;
                double dLog10 = iA == 0 ? -45.0d : Math.log10(iA / 32768) * 20.0d;
                if (dLog10 < -45.0d) {
                    dLog10 = -45.0d;
                }
                arrayList.add(Integer.valueOf((int) (((dLog10 - (-45.0d)) * 32768) / 45.0d)));
                o60Var.a();
            }
            y3cVar.C0.m(null, new Long((System.currentTimeMillis() - y3cVar.Y) + y3cVar.X));
            this.X = 2;
        } while (ek8.q(50L, this) != pu3Var);
        return pu3Var;
    }
}
