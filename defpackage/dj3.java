package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dj3 extends l5e implements i26 {
    public final /* synthetic */ hj3 X;
    public final /* synthetic */ fze Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj3(hj3 hj3Var, fze fzeVar, Continuation continuation) {
        super(2, continuation);
        this.X = hj3Var;
        this.Y = fzeVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dj3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dj3(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        pk pkVar = (pk) this.X.z.getValue();
        eze ezeVar = new eze();
        ezeVar.q = this.Y;
        return new Long(pkVar.a(new gze(ezeVar)));
    }
}
