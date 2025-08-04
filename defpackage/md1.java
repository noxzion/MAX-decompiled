package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class md1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ td1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md1(td1 td1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = td1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        md1 md1Var = (md1) n((sg9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        md1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        md1 md1Var = new md1(this.Y, continuation);
        md1Var.X = obj;
        return md1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        taf.o(this.Y.G0, (sg9) this.X);
        return jue.a;
    }
}
