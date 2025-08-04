package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e30 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ h30 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e30(h30 h30Var, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.Y = h30Var;
        this.Z = j;
        this.w0 = j2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((e30) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new e30(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        jj7 jj7Var;
        o10 o10VarX;
        l00 l00Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        h30 h30Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            ju3 ju3VarB = ((n3a) ((pae) h30Var.Z.getValue())).b();
            d30 d30Var = new d30(h30Var, this.w0, null);
            this.X = 1;
            obj = xs7.U(ju3VarB, d30Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        vo8 vo8Var = (vo8) obj;
        jue jueVar = jue.a;
        if (vo8Var == null || !vo8Var.s() || (jj7Var = vo8Var.D0) == null || (o10VarX = jj7Var.x(j10.X)) == null || (l00Var = o10VarX.e) == null) {
            return jueVar;
        }
        to8 to8Var = (to8) h30Var.Y.getValue();
        to8Var.getClass();
        to8Var.t(vo8Var, o10VarX.q, new z42(to8Var, this.Z, l00Var.c));
        return jueVar;
    }
}
