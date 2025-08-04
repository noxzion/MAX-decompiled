package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class li1 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ aj1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li1(aj1 aj1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = aj1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((li1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new li1(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i = 3;
        pu3 pu3Var = pu3.a;
        int i2 = this.X;
        jue jueVar = jue.a;
        if (i2 == 0) {
            wx3.H(obj);
            aj1 aj1Var = this.Y;
            grd grdVarB = aj1Var.c.b();
            po1 po1Var = aj1Var.c;
            zqd zqdVarE = po1Var.e();
            grd grdVar = ((x11) po1Var.f).k;
            grd grdVarF = po1Var.f();
            grd grdVar2 = ((py0) po1Var.l).F0;
            ki1 ki1Var = new ki1(aj1Var, null);
            this.X = 1;
            Object objG = d8.g(bl9.a, yr3.Z, new zl5((Continuation) null, (Object) ki1Var, i), this, new pj5[]{grdVarB, zqdVarE, grdVar, grdVarF, grdVar2});
            if (objG != pu3Var) {
                objG = jueVar;
            }
            if (objG != pu3Var) {
                objG = jueVar;
            }
            if (objG == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
