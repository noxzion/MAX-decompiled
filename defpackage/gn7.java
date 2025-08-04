package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gn7 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ t97 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn7(t97 t97Var, Continuation continuation) {
        super(2, continuation);
        this.Z = t97Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gn7) n((List) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gn7 gn7Var = new gn7(this.Z, continuation);
        gn7Var.Y = obj;
        return gn7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            List list = (List) this.Y;
            zec zecVar = (zec) this.Z.getValue();
            this.X = 1;
            Object objU = xs7.U(((n3a) zecVar.a).b(), new uec(zecVar, list, null), this);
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
