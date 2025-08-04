package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class cr extends l5e implements i26 {
    public final /* synthetic */ dr X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr(dr drVar, Continuation continuation) {
        super(2, continuation);
        this.X = drVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        cr crVar = (cr) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        crVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new cr(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        wx3.H(obj);
        dr drVar = this.X;
        k77[] k77VarArr = dr.N0;
        ud0 ud0Var = drVar.v() ? this.X.D0 : this.X.C0;
        Collection<g32> collectionValues = (this.X.v() ? this.X.A0 : this.X.B0).values();
        ArrayList arrayList = new ArrayList(q23.H(collectionValues, 10));
        for (g32 g32Var : collectionValues) {
            ud0 ud0Var2 = g32Var.b;
            arrayList.add(new g32(Boolean.valueOf(hhd.f(ud0Var, ud0Var2)), ud0Var2, g32Var.c, g32Var.o));
        }
        grd grdVar = this.X.L0;
        do {
            value = grdVar.getValue();
        } while (!grdVar.b(value, arrayList));
        return jue.a;
    }
}
