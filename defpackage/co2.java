package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class co2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ fo2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co2(fo2 fo2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = fo2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((co2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        co2 co2Var = new co2(this.Y, continuation);
        co2Var.X = obj;
        return co2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        boolean zBooleanValue = ((Boolean) this.Y.d.invoke()).booleanValue();
        jue jueVar = jue.a;
        if (!zBooleanValue) {
            return jueVar;
        }
        this.Y.j = false;
        g37 g37Var = this.Y.f;
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        fo2 fo2Var = this.Y;
        fo2Var.f = xs7.E(ou3Var, fo2Var.l, null, new yn2(fo2Var, null), 2);
        fo2 fo2Var2 = this.Y;
        bc bcVar = new bc(new ik5(((aw2) fo2Var2.c).m(fo2Var2.a), 2), 13, this.Y);
        int i = zp4.o;
        ez3.N(new bc(new ck5(ez3.x(bcVar, ek8.b0(mt0.P(10, eq4.SECONDS))), new zn2(this.Y, null), 5), 17, new ao2(3, null, 0)), ou3Var);
        return jueVar;
    }
}
