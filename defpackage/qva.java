package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qva extends l5e implements i26 {
    public int X;
    public final /* synthetic */ tva Y;
    public final /* synthetic */ i22 Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ long x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qva(tva tvaVar, i22 i22Var, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.Y = tvaVar;
        this.Z = i22Var;
        this.w0 = j;
        this.x0 = j2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((qva) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new qva(this.Y, this.Z, this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            pj2 pj2Var = (pj2) this.Y.f.getValue();
            long j = this.Z.a;
            this.X = 1;
            if (pj2Var.a(j, this.w0, this.x0, false, this) == pu3Var) {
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
