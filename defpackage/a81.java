package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a81 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ d81 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a81(d81 d81Var, Continuation continuation) {
        super(2, continuation);
        this.Y = d81Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        a81 a81Var = (a81) n((Long) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        a81Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        a81 a81Var = new a81(this.Y, continuation);
        a81Var.X = obj;
        return a81Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        String strH;
        wx3.H(obj);
        Long l = (Long) this.X;
        d81 d81Var = this.Y;
        grd grdVar = d81Var.Z;
        do {
            value = grdVar.getValue();
            if (l != null) {
                d81Var.o.getClass();
                strH = rf0.h("· ", xk1.d(l));
            } else {
                strH = null;
            }
            if (strH == null) {
                strH = "";
            }
        } while (!grdVar.b(value, strH));
        return jue.a;
    }
}
