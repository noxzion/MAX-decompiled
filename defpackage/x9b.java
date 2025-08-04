package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x9b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ hab Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9b(hab habVar, Continuation continuation) {
        super(2, continuation);
        this.Y = habVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        x9b x9bVar = (x9b) n((as4) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        x9bVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        x9b x9bVar = new x9b(this.Y, continuation);
        x9bVar.X = obj;
        return x9bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        as4 as4Var = (as4) this.X;
        hab habVar = this.Y;
        habVar.y0.setValue(as4Var.a);
        habVar.w0.setValue(as4Var.b);
        return jue.a;
    }
}
