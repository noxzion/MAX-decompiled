package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ci2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ di2 Y;
    public final /* synthetic */ List Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci2(di2 di2Var, List list, Continuation continuation) {
        super(2, continuation);
        this.Y = di2Var;
        this.Z = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ci2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ci2(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            di2 di2Var = this.Y;
            i22 i22VarQ = di2Var.q();
            if (i22VarQ == null) {
                return jueVar;
            }
            ee4 ee4Var = (ee4) di2Var.Z.getValue();
            long j = i22VarQ.b.a;
            boolean z = di2Var.z0.get();
            this.X = 1;
            ee4Var.a(di2Var.b, j, this.Z, z);
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
