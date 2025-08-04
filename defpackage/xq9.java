package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xq9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ cr9 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq9(cr9 cr9Var, Continuation continuation) {
        super(2, continuation);
        this.Y = cr9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xq9 xq9Var = (xq9) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xq9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xq9 xq9Var = new xq9(this.Y, continuation);
        xq9Var.X = obj;
        return xq9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.Z.setValue((List) this.X);
        return jue.a;
    }
}
