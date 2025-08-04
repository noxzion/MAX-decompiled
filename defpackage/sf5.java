package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sf5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ float Y;
    public final /* synthetic */ d5b Z;
    public final /* synthetic */ ag5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf5(d5b d5bVar, ag5 ag5Var, Continuation continuation) {
        super(2, continuation);
        this.Z = d5bVar;
        this.w0 = ag5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sf5) n(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        sf5 sf5Var = new sf5(this.Z, this.w0, continuation);
        sf5Var.Y = ((Number) obj).floatValue();
        return sf5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            mcc mccVar = new mcc(new ixe(this.Y * 100.0f, this.w0.j, null));
            this.X = 1;
            if (((a5b) this.Z).a.o(mccVar, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
