package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class p2b extends l5e implements i26 {
    public int X;
    public final /* synthetic */ q2b Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2b(q2b q2bVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = q2bVar;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((p2b) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new p2b(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            q2b q2bVar = this.Y;
            hcd hcdVar = q2bVar.x0;
            int i2 = zp4.o;
            q02 q02VarM = vx3.M(hcdVar, mt0.Q(this.Z, eq4.MILLISECONDS));
            bw bwVar = new bw(10, q2bVar);
            this.X = 1;
            if (q02VarM.c(bwVar, this) == pu3Var) {
                return pu3Var;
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
