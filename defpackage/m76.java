package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m76 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ n76 Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ long x0;
    public final /* synthetic */ boolean y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m76(n76 n76Var, long j, long j2, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Z = n76Var;
        this.w0 = j;
        this.x0 = j2;
        this.y0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((m76) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        m76 m76Var = new m76(this.Z, this.w0, this.x0, this.y0, continuation);
        m76Var.Y = obj;
        return m76Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            bc bcVarN = vx3.n(ez3.H(((ap3) this.Z.a.getValue()).c(this.w0), new k76(ou3Var, this.w0, this.Z, this.x0, this.y0, null)), zp4.e(this.x0), new l76(2, null));
            this.X = 1;
            obj = ez3.D(bcVarN, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        Object obj2 = ((mcc) obj).a;
        if (obj2 instanceof kcc) {
            return null;
        }
        return obj2;
    }
}
