package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l8b extends l5e implements i26 {
    public int X;
    public final /* synthetic */ p8b Y;
    public final /* synthetic */ m5b Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8b(p8b p8bVar, m5b m5bVar, Continuation continuation) {
        super(2, continuation);
        this.Y = p8bVar;
        this.Z = m5bVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((l8b) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new l8b(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.a;
            h8b h8bVar = new h8b(this.Z.c);
            this.X = 1;
            if (hcdVar.a(h8bVar, this) == pu3Var) {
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
