package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l6e extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ n6e Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6e(n6e n6eVar, Continuation continuation) {
        super(2, continuation);
        this.Y = n6eVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((l6e) n((ys8) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        l6e l6eVar = new l6e(this.Y, continuation);
        l6eVar.X = obj;
        return l6eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ys8 ys8Var = (ys8) this.X;
        return ys8Var.d == 2 ? am7.c(((gt3) this.Y.d.getValue()).a(ys8Var)) : new tj5(3, ys8Var);
    }
}
