package defpackage;

/* loaded from: classes.dex */
public final class wha extends b97 implements k26 {
    public final /* synthetic */ xha a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wha(xha xhaVar) {
        super(3);
        this.a = xhaVar;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        rr3 rr3Var = (rr3) obj;
        wr3 wr3Var = (wr3) obj2;
        xr3 xr3Var = (xr3) obj3;
        xha xhaVar = this.a;
        if (xhaVar.a != null) {
            xha.a(xhaVar, rr3Var, rr3Var, wr3Var, xr3Var);
        }
        return jue.a;
    }
}
