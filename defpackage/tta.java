package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class tta extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ wta Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tta(wta wtaVar, Continuation continuation) {
        super(2, continuation);
        this.Z = wtaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((tta) n((bk3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        tta ttaVar = new tta(this.Z, continuation);
        ttaVar.Y = obj;
        return ttaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            bk3 bk3Var = (bk3) this.Y;
            wta wtaVar = this.Z;
            grd grdVar = wtaVar.o;
            List listQ = wta.q(wtaVar, bk3Var);
            this.X = 1;
            grdVar.setValue(listQ);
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
