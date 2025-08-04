package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q4d extends l5e implements i26 {
    public grd X;
    public int Y;
    public final /* synthetic */ v4d Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4d(v4d v4dVar, Continuation continuation) {
        super(2, continuation);
        this.Z = v4dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((q4d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new q4d(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        grd grdVar;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            v4d v4dVar = this.Z;
            grd grdVar2 = v4dVar.D0;
            this.X = grdVar2;
            this.Y = 1;
            obj = v4dVar.c.a(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
            grdVar = grdVar2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            grdVar = this.X;
            wx3.H(obj);
        }
        grdVar.setValue(obj);
        return jue.a;
    }
}
