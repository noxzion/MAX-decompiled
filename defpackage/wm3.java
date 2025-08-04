package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wm3 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ym3 Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm3(ym3 ym3Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Z = ym3Var;
        this.w0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wm3) n((tf3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wm3 wm3Var = new wm3(this.Z, this.w0, continuation);
        wm3Var.Y = obj;
        return wm3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        long j = this.w0;
        ym3 ym3Var = this.Z;
        try {
            if (i == 0) {
                wx3.H(obj);
                if (e07.A((tf3) this.Y)) {
                    udd.q(ym3Var.getClass().getName(), "try to request info for #" + j);
                    r59 r59Var = (r59) ym3Var.r.getValue();
                    long j2 = this.w0;
                    int i2 = zp4.o;
                    long jP = mt0.P(3, eq4.SECONDS);
                    this.X = 1;
                    if (r59Var.s(j2, jP, this) == pu3Var) {
                        return pu3Var;
                    }
                }
                return ((ap3) ym3Var.g.getValue()).c(j);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            return ((ap3) ym3Var.g.getValue()).c(j);
        } catch (Throwable th) {
            udd.s(ym3Var.getClass().getName(), "fail to fetch noncontact #" + j, th);
            return new tj5(3, ((ap3) ym3Var.g.getValue()).a(j));
        }
    }
}
