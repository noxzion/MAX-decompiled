package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gy6 extends l5e implements i26 {
    public final /* synthetic */ t97 X;
    public final /* synthetic */ v3a Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy6(t97 t97Var, v3a v3aVar, Continuation continuation) {
        super(2, continuation);
        this.X = t97Var;
        this.Y = v3aVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gy6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gy6(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return new Integer(gt0.z((loa) this.X.getValue(), this.Y.a));
    }
}
