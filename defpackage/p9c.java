package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.MainDispatcherLoader;

/* loaded from: classes.dex */
public final class p9c extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pc7 Z;
    public final /* synthetic */ ob7 w0;
    public final /* synthetic */ i26 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9c(pc7 pc7Var, ob7 ob7Var, i26 i26Var, Continuation continuation) {
        super(2, continuation);
        this.Z = pc7Var;
        this.w0 = ob7Var;
        this.x0 = i26Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((p9c) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        p9c p9cVar = new p9c(this.Z, this.w0, this.x0, continuation);
        p9cVar.Y = obj;
        return p9cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            ha4 ha4Var = oi4.a;
            zr7 immediate = MainDispatcherLoader.dispatcher.getImmediate();
            o9c o9cVar = new o9c(this.Z, this.w0, ou3Var, this.x0, null);
            this.X = 1;
            if (xs7.U(immediate, o9cVar, this) == pu3Var) {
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
