package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.MainDispatcherLoader;

/* loaded from: classes2.dex */
public final class sx2 extends l5e implements i26 {
    public int X;
    public /* synthetic */ int Y;
    public final /* synthetic */ km4 Z;
    public final /* synthetic */ s16 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx2(km4 km4Var, s16 s16Var, Continuation continuation) {
        super(2, continuation);
        this.Z = km4Var;
        this.w0 = s16Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sx2) n(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        sx2 sx2Var = new sx2(this.Z, this.w0, continuation);
        sx2Var.Y = ((Number) obj).intValue();
        return sx2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            int i2 = this.Y;
            String str = (String) this.Z.a;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, str, wn6.h(i2, "onNewActivityFlow "), null);
            }
            o58 o58Var = (o58) this.Z.b;
            List list = (List) this.w0.invoke();
            this.X = 1;
            o58Var.getClass();
            ha4 ha4Var = oi4.a;
            Object objU = xs7.U(MainDispatcherLoader.dispatcher.getImmediate(), new s8(o58Var, list, null), this);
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
