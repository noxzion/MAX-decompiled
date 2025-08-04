package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class i2e extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kd8 Y;
    public final /* synthetic */ Set Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2e(kd8 kd8Var, LinkedHashSet linkedHashSet, Continuation continuation) {
        super(2, continuation);
        this.Y = kd8Var;
        this.Z = linkedHashSet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((i2e) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new i2e(this.Y, (LinkedHashSet) this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        kd8 kd8Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            pk pkVar = (pk) kd8Var.a;
            pn2 pn2Var = new pn2(o23.t0(this.Z));
            this.X = 1;
            obj = ((gy9) pkVar).K(pn2Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        List listC = ((wj3) obj).c();
        ArrayList arrayList = new ArrayList(q23.H(listC, 10));
        Iterator it = ((ArrayList) listC).iterator();
        while (it.hasNext()) {
            uj3 uj3Var = (uj3) it.next();
            kd8Var.getClass();
            String strC = ehe.c(uj3Var.A0);
            ArrayList arrayList2 = new ArrayList();
            kd8.n(arrayList2, uj3Var.X);
            arrayList.add(((f2b) kd8Var.b).f(uj3Var.a, arrayList2, strC, uj3Var.a(), uj3Var.d(fj0.c), null, ((ywc) ((t97) kd8Var.X).getValue()).a(uj3Var.a)));
        }
        return arrayList;
    }
}
