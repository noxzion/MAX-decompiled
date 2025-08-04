package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pi3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ hj3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi3(hj3 hj3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = hj3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pi3 pi3Var = (pi3) n((sr4) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pi3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pi3 pi3Var = new pi3(this.Y, continuation);
        pi3Var.X = obj;
        return pi3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        sr4 sr4Var;
        grd grdVar;
        Object value2;
        grd grdVar2;
        Object value3;
        wx3.H(obj);
        sr4 sr4Var2 = (sr4) this.X;
        hj3 hj3Var = this.Y;
        grd grdVar3 = hj3Var.j;
        do {
            value = grdVar3.getValue();
            sr4Var = (sr4) value;
        } while (!grdVar3.b(value, sr4Var != null ? sr4.c(sr4Var, null, null, null, null, null, sr4Var2.i, null, false, null, 7935) : null));
        boolean z = hj3Var.B.get();
        String str = sr4Var2.a;
        sr4 sr4Var3 = (sr4) hj3Var.i.getValue();
        x7b x7bVar = new x7b(str, sr4Var2.b, sr4Var2.c, sr4Var2.d, sr4Var3 != null && sr4Var3.a((es4) hj3Var.j.getValue()), z, z ? 2 : 1);
        List listA = hj3Var.f().a(hj3Var);
        do {
            grdVar = hj3Var.b;
            value2 = grdVar.getValue();
        } while (!grdVar.b(value2, x7bVar));
        do {
            grdVar2 = hj3Var.c;
            value3 = grdVar2.getValue();
        } while (!grdVar2.b(value3, listA));
        return jue.a;
    }
}
