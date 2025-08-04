package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ypa extends l5e implements i26 {
    public grd X;
    public int Y;
    public final /* synthetic */ zpa Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ypa(zpa zpaVar, Continuation continuation) {
        super(2, continuation);
        this.Z = zpaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ypa) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ypa(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        grd grdVar;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            zpa zpaVar = this.Z;
            grd grdVar2 = zpaVar.d;
            ap3 ap3Var = (ap3) zpaVar.a.getValue();
            this.X = grdVar2;
            this.Y = 1;
            obj = ap3Var.e();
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
        grdVar.setValue(Boolean.valueOf(((Number) obj).intValue() == 0));
        return jue.a;
    }
}
