package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m8b extends l5e implements i26 {
    public int X;
    public final /* synthetic */ p8b Y;
    public final /* synthetic */ jh0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8b(p8b p8bVar, jh0 jh0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = p8bVar;
        this.Z = jh0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((m8b) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new m8b(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            p8b p8bVar = this.Y;
            hcd hcdVar = p8bVar.a;
            jh0 jh0Var = this.Z;
            i8b i8bVar = new i8b(new Long(jh0Var.a), p8b.a(p8bVar, jh0Var.b));
            this.X = 1;
            if (hcdVar.a(i8bVar, this) == pu3Var) {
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
