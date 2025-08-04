package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class an2 extends l5e implements i26 {
    public long X;
    public int Y;
    public final /* synthetic */ nn2 Z;
    public final /* synthetic */ Long w0;
    public final /* synthetic */ long x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an2(nn2 nn2Var, Long l, long j, Continuation continuation) {
        super(2, continuation);
        this.Z = nn2Var;
        this.w0 = l;
        this.x0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((an2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new an2(this.Z, this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        long j;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        nn2 nn2Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            i22 i22Var = (i22) nn2Var.Z0.a.getValue();
            if (i22Var != null) {
                gw8 gw8Var = (gw8) nn2Var.J0.getValue();
                long j2 = i22Var.a;
                this.X = j2;
                this.Y = 1;
                obj = gw8Var.a(j2, this.w0, this);
                if (obj == pu3Var) {
                    return pu3Var;
                }
                j = j2;
            }
            return jueVar;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        long j3 = this.X;
        wx3.H(obj);
        j = j3;
        t0d t0dVar = new t0d(j, this.x0, 1);
        t0dVar.b = (sq8) obj;
        nn2.r(nn2Var).a(new u0d(t0dVar));
        return jueVar;
    }
}
