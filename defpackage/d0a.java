package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d0a extends l5e implements i26 {
    public int X;
    public final /* synthetic */ e0a Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0a(e0a e0aVar, Continuation continuation) {
        super(2, continuation);
        this.Y = e0aVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((d0a) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new d0a(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        e0a e0aVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            b9e b9eVar = (b9e) e0aVar.b.getValue();
            b9eVar.getClass();
            y63 y63Var = new y63(0, new nic(bw4.a, new x8e(b9eVar, null)));
            this.X = 1;
            if (e07.c(y63Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        udd.q("PushToken", "Refresh current token succeed.");
        b9e b9eVar2 = (b9e) e0aVar.b.getValue();
        c0a c0aVar = new c0a(e0aVar);
        b9eVar2.getClass();
        xs7.E(b9eVar2.Z, null, null, new y8e(b9eVar2, c0aVar, null), 3);
        return jue.a;
    }
}
