package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ok5 extends l5e implements i26 {
    public final /* synthetic */ Object A0;
    public int X;
    public final /* synthetic */ k7c Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ long x0;
    public final /* synthetic */ hu3 y0;
    public final /* synthetic */ d5b z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok5(k7c k7cVar, long j, long j2, long j3, hu3 hu3Var, d5b d5bVar, Object obj, Continuation continuation) {
        super(2, continuation);
        this.Y = k7cVar;
        this.Z = j;
        this.w0 = j2;
        this.x0 = j3;
        this.y0 = hu3Var;
        this.z0 = d5bVar;
        this.A0 = obj;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ok5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ok5(this.Y, this.Z, this.w0, this.x0, this.y0, this.z0, this.A0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        k7c k7cVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            long j = k7cVar.a - this.Z;
            this.X = 1;
            if (ek8.q(j, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jue.a;
            }
            wx3.H(obj);
        }
        if (this.w0 == k7cVar.a) {
            int i2 = zp4.o;
            k7cVar.a = zp4.e(mt0.Q(System.nanoTime(), eq4.NANOSECONDS)) + this.x0;
            nk5 nk5Var = new nk5(this.z0, this.A0, null);
            this.X = 2;
            if (xs7.U(this.y0, nk5Var, this) == pu3Var) {
                return pu3Var;
            }
        }
        return jue.a;
    }
}
