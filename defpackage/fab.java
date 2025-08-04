package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fab extends l5e implements i26 {
    public int X;
    public final /* synthetic */ hab Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fab(hab habVar, Continuation continuation) {
        super(2, continuation);
        this.Y = habVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fab) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fab(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        hab habVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            bs4 bs4Var = habVar.b;
            this.X = 1;
            obj = bs4Var.l(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            taf.o(habVar.A0, v03.b);
        }
        return jue.a;
    }
}
