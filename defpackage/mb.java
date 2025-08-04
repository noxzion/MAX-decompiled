package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class mb extends l5e implements i26 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ qb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb(Object obj, Continuation continuation, qb qbVar) {
        super(2, continuation);
        this.X = obj;
        this.Y = qbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mb(this.X, continuation, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return this.Y.b((tf3) this.X);
    }
}
