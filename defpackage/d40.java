package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d40 extends l5e implements i26 {
    public final /* synthetic */ e40 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d40(e40 e40Var, Continuation continuation) {
        super(2, continuation);
        this.X = e40Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((d40) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new d40(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        Object value2;
        boolean z;
        Float f;
        Object value3;
        wx3.H(obj);
        e40 e40Var = this.X;
        k77[] k77VarArr = e40.h;
        long jL = ((nb9) e40Var.b()).l();
        Long l = this.X.e;
        jue jueVar = jue.a;
        if (l == null || jL != l.longValue()) {
            grd grdVar = this.X.f;
            do {
                value = grdVar.getValue();
                ((ah7) value).getClass();
            } while (!grdVar.b(value, new ah7(null, false)));
            return jueVar;
        }
        if (this.X.b().b()) {
            grd grdVar2 = this.X.f;
            do {
                value3 = grdVar2.getValue();
            } while (!grdVar2.b(value3, new ah7(null, false)));
            return jueVar;
        }
        e40 e40Var2 = this.X;
        grd grdVar3 = e40Var2.f;
        do {
            value2 = grdVar3.getValue();
            ah7 ah7Var = (ah7) value2;
            z = ((nb9) e40Var2.b()).x;
            f = ah7Var.a;
            ah7Var.getClass();
        } while (!grdVar3.b(value2, new ah7(f, z)));
        return jueVar;
    }
}
