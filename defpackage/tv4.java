package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class tv4 extends l5e implements i26 {
    public final /* synthetic */ u16 X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ uv4 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv4(u16 u16Var, int i, uv4 uv4Var, Continuation continuation) {
        super(2, continuation);
        this.X = u16Var;
        this.Y = i;
        this.Z = uv4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        tv4 tv4Var = (tv4) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        tv4Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new tv4(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int i = this.Y;
        u16 u16Var = this.X;
        if (u16Var != null) {
            u16Var.invoke(new Integer(i));
        }
        uv4 uv4Var = this.Z;
        List<hx1> list = ((rv4) uv4Var.y0.a.getValue()).a;
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        for (hx1 hx1VarK : list) {
            if (hx1VarK.a == i) {
                hx1VarK = hx1.k(hx1VarK, true);
            } else if (hx1VarK.c) {
                hx1VarK = hx1.k(hx1VarK, false);
            }
            arrayList.add(hx1VarK);
        }
        grd grdVar = uv4Var.x0;
        grdVar.m(null, new rv4(arrayList, ((rv4) grdVar.getValue()).b));
        return jue.a;
    }
}
