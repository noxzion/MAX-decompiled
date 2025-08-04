package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class pt5 extends l5e implements i26 {
    public ot5 X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ qt5 w0;
    public final /* synthetic */ k7c x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt5(qt5 qt5Var, k7c k7cVar, Continuation continuation) {
        super(2, continuation);
        this.w0 = qt5Var;
        this.x0 = k7cVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pt5) n((d5b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pt5 pt5Var = new pt5(this.w0, this.x0, continuation);
        pt5Var.Z = obj;
        return pt5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ot5 ot5Var;
        d5b d5bVar;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        qt5 qt5Var = this.w0;
        if (i == 0) {
            wx3.H(obj);
            d5b d5bVar2 = (d5b) this.Z;
            ot5Var = new ot5(this.x0, d5bVar2);
            qt5Var.Y.i.add(ot5Var);
            Boolean boolValueOf = Boolean.valueOf(qt5Var.Y.c());
            this.Z = d5bVar2;
            this.X = ot5Var;
            this.Y = 1;
            if (((a5b) d5bVar2).a.o(boolValueOf, this) == pu3Var) {
                return pu3Var;
            }
            d5bVar = d5bVar2;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jue.a;
            }
            ot5Var = this.X;
            d5bVar = (d5b) this.Z;
            wx3.H(obj);
        }
        zu4 zu4Var = new zu4(qt5Var, 9, ot5Var);
        this.Z = null;
        this.X = null;
        this.Y = 2;
        if (at7.d(d5bVar, zu4Var, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
