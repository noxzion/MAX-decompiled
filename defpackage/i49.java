package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.logout.a;

/* loaded from: classes.dex */
public final class i49 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ a Y;
    public final /* synthetic */ q49 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i49(a aVar, q49 q49Var, Continuation continuation) {
        super(2, continuation);
        this.Y = aVar;
        this.Z = q49Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((i49) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new i49(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            if (this.Y.a(this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        q49 q49Var = this.Z;
        ((zb0) q49Var.g.getValue()).b.clear();
        n1g.c(q49Var.f, null);
        return jue.a;
    }
}
