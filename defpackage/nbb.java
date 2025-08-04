package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nbb extends l5e implements i26 {
    public final /* synthetic */ ubb X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nbb(ubb ubbVar, Continuation continuation) {
        super(2, continuation);
        this.X = ubbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nbb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new nbb(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = ubb.H0;
        ubb ubbVar = this.X;
        i22 i22VarR = ubbVar.r();
        jue jueVar = jue.a;
        if (i22VarR == null || !i22VarR.W()) {
            return jueVar;
        }
        pk pkVar = (pk) ubbVar.X.getValue();
        ubbVar.A0.set(((gy9) pkVar).l(i22VarR.a, i22VarR.b.a, 0, null, true, null));
        return jueVar;
    }
}
