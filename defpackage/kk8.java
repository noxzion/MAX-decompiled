package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class kk8 extends l5e implements i26 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ mta Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk8(Object obj, Continuation continuation, mta mtaVar) {
        super(2, continuation);
        this.X = obj;
        this.Y = mtaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((kk8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new kk8(this.X, continuation, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return this.Y.a((tf3) this.X, false);
    }
}
