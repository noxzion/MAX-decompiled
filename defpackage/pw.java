package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pw extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ tw Z;
    public final /* synthetic */ dt w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw(tw twVar, dt dtVar, Continuation continuation) {
        super(2, continuation);
        this.Z = twVar;
        this.w0 = dtVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pw) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pw pwVar = new pw(this.Z, this.w0, continuation);
        pwVar.Y = obj;
        return pwVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        rj5 rj5Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            rj5Var = (rj5) this.Y;
            sce sceVar = this.Z.c;
            this.Y = rj5Var;
            this.X = 1;
            obj = sceVar.e(this.w0, this);
            if (obj == pu3Var) {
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
            rj5Var = (rj5) this.Y;
            wx3.H(obj);
        }
        this.Y = null;
        this.X = 2;
        if (rj5Var.a(obj, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
