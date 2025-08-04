package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.MainDispatcherLoader;

/* loaded from: classes.dex */
public final class xb7 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ yb7 Y;
    public final /* synthetic */ i26 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb7(yb7 yb7Var, vb7 vb7Var, Continuation continuation) {
        super(2, continuation);
        this.Y = yb7Var;
        this.Z = vb7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xb7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xb7(this.Y, (vb7) this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            pc7 pc7Var = ((ac7) this.Y).a;
            this.X = 1;
            ob7 ob7Var = ob7.o;
            ha4 ha4Var = oi4.a;
            if (xs7.U(MainDispatcherLoader.dispatcher.getImmediate(), new ila(pc7Var, ob7Var, this.Z, null), this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
