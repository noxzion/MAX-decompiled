package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a6e extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ h6e Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6e(h6e h6eVar, Continuation continuation) {
        super(2, continuation);
        this.Y = h6eVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        a6e a6eVar = (a6e) n((wve) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        a6eVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        a6e a6eVar = new a6e(this.Y, continuation);
        a6eVar.X = obj;
        return a6eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        wve wveVar = (wve) this.X;
        String str = this.Y.b;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "uploadFile: " + wveVar, null);
        }
        return jue.a;
    }
}
