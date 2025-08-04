package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class v43 extends l5e implements i26 {
    public final /* synthetic */ a53 X;
    public final /* synthetic */ m43 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v43(a53 a53Var, m43 m43Var, Continuation continuation) {
        super(2, continuation);
        this.X = a53Var;
        this.Y = m43Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((v43) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new v43(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = a53.m;
        return ((aw2) ((bv2) this.X.f.getValue())).m(((k43) this.Y).a).a.getValue();
    }
}
