package defpackage;

import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class el3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kl3 Y;
    public final /* synthetic */ uj3 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el3(kl3 kl3Var, uj3 uj3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = kl3Var;
        this.Z = uj3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((el3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new el3(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ap3 ap3Var = (ap3) this.Y.X.getValue();
            List listSingletonList = Collections.singletonList(this.Z);
            mi3 mi3Var = mi3.b;
            this.X = 1;
            obj = ap3Var.a.t(listSingletonList, mi3Var);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
