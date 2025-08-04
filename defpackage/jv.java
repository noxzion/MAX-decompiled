package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class jv extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fw Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv(fw fwVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = fwVar;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jv) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jv(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        fw fwVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = fw.F;
            bv2 bv2Var = (bv2) fwVar.p.getValue();
            this.X = 1;
            obj = bv2Var.d(fwVar.a, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                fwVar.r(this.Z);
                return jue.a;
            }
            wx3.H(obj);
        }
        i22 i22Var = (i22) obj;
        if (!i22Var.J()) {
            s76 s76Var = (s76) fwVar.x.getValue();
            long j = i22Var.b.a;
            this.X = 2;
            if (s76Var.a(j, true, this) == pu3Var) {
                return pu3Var;
            }
        }
        fwVar.r(this.Z);
        return jue.a;
    }
}
