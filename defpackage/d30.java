package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d30 extends l5e implements i26 {
    public final /* synthetic */ h30 X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d30(h30 h30Var, long j, Continuation continuation) {
        super(2, continuation);
        this.X = h30Var;
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((d30) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new d30(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return ((to8) this.X.Y.getValue()).q(this.Y);
    }
}
