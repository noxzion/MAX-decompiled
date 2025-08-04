package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dqa extends l5e implements i26 {
    public int X;
    public final /* synthetic */ gqa Y;
    public final /* synthetic */ i22 Z;
    public final /* synthetic */ long[] w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqa(gqa gqaVar, i22 i22Var, long[] jArr, Continuation continuation) {
        super(2, continuation);
        this.Y = gqaVar;
        this.Z = i22Var;
        this.w0 = jArr;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dqa) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dqa(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = gqa.l;
            gqa gqaVar = this.Y;
            if (((ed3) gqaVar.f.getValue()).f()) {
                AtomicLong atomicLong = gqaVar.i;
                pk pkVar = (pk) gqaVar.b.getValue();
                atomicLong.set(((gy9) pkVar).d(gqaVar.a, this.Z.b.a, cs.f0(this.w0), true));
                return jueVar;
            }
            hcd hcdVar = gqaVar.g;
            aqa aqaVar = aqa.a;
            this.X = 1;
            if (hcdVar.a(aqaVar, this) == pu3Var) {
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
