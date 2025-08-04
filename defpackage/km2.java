package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class km2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ nn2 Z;
    public final /* synthetic */ jv5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km2(long j, nn2 nn2Var, jv5 jv5Var, Continuation continuation) {
        super(2, continuation);
        this.Y = j;
        this.Z = nn2Var;
        this.w0 = jv5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((km2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new km2(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        nn2 nn2Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            et0 et0VarQ = nn2.q(nn2Var);
            this.X = 1;
            obj = yl2.d.a(this.Y, 1, et0VarQ, this.w0, false, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        taf.o(nn2Var.c1, (yl2) obj);
        return jue.a;
    }
}
