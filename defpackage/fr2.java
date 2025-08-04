package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.logout.a;

/* loaded from: classes.dex */
public final class fr2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kr2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr2(kr2 kr2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = kr2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fr2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fr2(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        kr2 kr2Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            a aVar = kr2Var.Y;
            this.X = 1;
            if (aVar.a(this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        udd.q(kr2Var.D0, "handle logout");
        n1g.c(kr2Var.E0, null);
        return jue.a;
    }
}
