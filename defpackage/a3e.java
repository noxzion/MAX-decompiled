package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a3e extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ e3e Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3e(e3e e3eVar, Continuation continuation) {
        super(2, continuation);
        this.Y = e3eVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        a3e a3eVar = (a3e) n((String) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        a3eVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        a3e a3eVar = new a3e(this.Y, continuation);
        a3eVar.X = obj;
        return a3eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        grd grdVar;
        Object value;
        Object value2;
        Object value3;
        wx3.H(obj);
        String str = (String) this.X;
        e3e e3eVar = this.Y;
        int iIntValue = ((Number) e3eVar.L0.getValue()).intValue();
        grd grdVar2 = e3eVar.M0;
        if (str == null || h0e.c0(str)) {
            g37 g37Var = (g37) e3eVar.Q0.T0(e3eVar, e3e.W0[0]);
            if (g37Var != null) {
                g37Var.cancel(null);
            }
            do {
                grdVar = e3eVar.G0;
                value = grdVar.getValue();
            } while (!grdVar.b(value, null));
            do {
                value2 = grdVar2.getValue();
            } while (!grdVar2.b(value2, null));
        } else {
            x2e x2eVar = (x2e) grdVar2.getValue();
            if (x2eVar != null && !h0e.R(str, x2eVar.k(), false)) {
                do {
                    value3 = grdVar2.getValue();
                } while (!grdVar2.b(value3, null));
            }
            e3eVar.q(iIntValue, str.toString());
        }
        return jue.a;
    }
}
