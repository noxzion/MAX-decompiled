package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class nm2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ nn2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm2(nn2 nn2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = nn2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nm2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new nm2(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        o62 o62Var;
        String str;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            nn2 nn2Var = this.Y;
            i22 i22Var = (i22) nn2Var.Z0.a.getValue();
            if (i22Var != null && (o62Var = i22Var.b) != null && (str = o62Var.I) != null) {
                l47 l47Var = (l47) nn2Var.L0.getValue();
                this.X = 1;
                if (l47Var.a(str, this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
