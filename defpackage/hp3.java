package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hp3 extends l5e implements i26 {
    public final /* synthetic */ jp3 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp3(jp3 jp3Var, String str, int i, Continuation continuation) {
        super(2, continuation);
        this.X = jp3Var;
        this.Y = str;
        this.Z = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hp3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new hp3(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        jp3 jp3Var = this.X;
        List listF = jp3Var.c.f(this.Y, this.Z, hw4.a, jp3Var.e);
        jp3Var.getClass();
        return listF;
    }
}
