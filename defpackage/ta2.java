package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ta2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ua2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta2(ua2 ua2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ua2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ta2 ta2Var = (ta2) n((x40) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ta2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ta2 ta2Var = new ta2(this.Y, continuation);
        ta2Var.X = obj;
        return ta2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ua2.w(this.Y, (x40) this.X);
        return jue.a;
    }
}
