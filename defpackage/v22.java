package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class v22 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ y22 w0;
    public final /* synthetic */ long x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v22(t0c t0cVar, Continuation continuation, y22 y22Var, long j) {
        super(2, continuation);
        this.Z = t0cVar;
        this.w0 = y22Var;
        this.x0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((v22) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        v22 v22Var = new v22((t0c) this.Z, continuation, this.w0, this.x0);
        v22Var.Y = obj;
        return v22Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            u22 u22Var = new u22((rj5) this.Y, this.w0, this.x0);
            this.X = 1;
            if (this.Z.c(u22Var, this) == pu3Var) {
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
