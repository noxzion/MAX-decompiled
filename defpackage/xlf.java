package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xlf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kmf Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xlf(kmf kmfVar, Continuation continuation) {
        super(2, continuation);
        this.Y = kmfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xlf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xlf(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            kmf kmfVar = this.Y;
            grd grdVar = kmfVar.I0;
            Boolean bool = Boolean.FALSE;
            grdVar.m(null, bool);
            kmfVar.J0.m(null, bool);
            kmfVar.E0 = null;
            Iterator it = ((List) kmfVar.G0.o).iterator();
            while (it.hasNext()) {
                ((q57) it.next()).d(null);
            }
            Object objU = xs7.U(((n3a) ((pae) kmfVar.y0.getValue())).b(), new zlf(kmfVar, null), this);
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
