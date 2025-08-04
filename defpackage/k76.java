package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k76 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ou3 Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ n76 x0;
    public final /* synthetic */ long y0;
    public final /* synthetic */ boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k76(ou3 ou3Var, long j, n76 n76Var, long j2, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Z = ou3Var;
        this.w0 = j;
        this.x0 = n76Var;
        this.y0 = j2;
        this.z0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((k76) n((tf3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        k76 k76Var = new k76(this.Z, this.w0, this.x0, this.y0, this.z0, continuation);
        k76Var.Y = obj;
        return k76Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v17 */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        ou3 ou3Var = this.Z;
        n76 n76Var = this.x0;
        long j = this.w0;
        try {
            if (i == 0) {
                wx3.H(obj);
                if (e07.A((tf3) this.Y)) {
                    udd.q(ou3Var.getClass().getName(), "try to request info for #" + j);
                    r59 r59Var = (r59) n76Var.b.getValue();
                    long j2 = this.w0;
                    long j3 = this.y0;
                    this.X = 1;
                    Object objS = r59Var.s(j2, j3, this);
                    this = objS;
                    if (objS == pu3Var) {
                        return pu3Var;
                    }
                }
                return ((ap3) n76Var.a.getValue()).c(j);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            this = this;
            return ((ap3) n76Var.a.getValue()).c(j);
        } catch (Throwable th) {
            udd.s(ou3Var.getClass().getName(), "fail to fetch noncontact #" + j, th);
            return new tj5(3, this.z0 ? ((ap3) n76Var.a.getValue()).a(j) : null);
        }
    }
}
