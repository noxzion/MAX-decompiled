package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z0d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ b1d Y;
    public final /* synthetic */ j7c Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0d(b1d b1dVar, j7c j7cVar, Continuation continuation) {
        super(2, continuation);
        this.Y = b1dVar;
        this.Z = j7cVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((z0d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new z0d(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            b1d b1dVar = this.Y;
            d0d d0dVar = b1dVar.a;
            if (d0dVar == null) {
                d0dVar = null;
            }
            in7 in7Var = (in7) d0dVar.w.getValue();
            lxc lxcVar = new lxc(b1dVar, 1, this.Z);
            this.X = 1;
            zec zecVarB = in7Var.b();
            Object objU = xs7.U(((n3a) zecVarB.a).b(), new wec(zecVarB, lxcVar, null), this);
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
