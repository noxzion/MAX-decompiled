package defpackage;

import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t extends l5e implements i26 {
    public int X;
    public final /* synthetic */ v Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar, Continuation continuation) {
        super(2, continuation);
        this.Y = vVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((t) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new t(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            v vVar = this.Y;
            grd grdVar = vVar.o;
            int i2 = by9.b;
            hge hgeVar = new hge(cy9.b);
            ((q0a) vVar.b.getValue()).getClass();
            List listSingletonList = Collections.singletonList(new igd(i2, hgeVar, new lge("25.7.2")));
            this.X = 1;
            grdVar.setValue(listSingletonList);
            if (jueVar == pu3Var) {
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
