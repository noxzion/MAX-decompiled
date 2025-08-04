package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class kd1 extends l5e implements i26 {
    public final /* synthetic */ td1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd1(td1 td1Var, Continuation continuation) {
        super(2, continuation);
        this.X = td1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kd1 kd1Var = (kd1) n((bka) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kd1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new kd1(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        td1 td1Var = this.X;
        String str = td1Var.A0;
        xs7.E(td1Var.a, ((n3a) td1Var.o).e(), null, new rd1(td1Var, str, null), 2);
        return jue.a;
    }
}
