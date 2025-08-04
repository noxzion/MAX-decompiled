package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class jbb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ubb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jbb(ubb ubbVar, Continuation continuation) {
        super(2, continuation);
        this.Y = ubbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        jbb jbbVar = (jbb) n((i22) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        jbbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        jbb jbbVar = new jbb(this.Y, continuation);
        jbbVar.X = obj;
        return jbbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        i22 i22Var = (i22) this.X;
        if (i22Var.H() && !i22Var.x()) {
            taf.o(this.Y.F0, v03.b);
        }
        return jue.a;
    }
}
