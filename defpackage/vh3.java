package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vh3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ yh3 Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh3(yh3 yh3Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = yh3Var;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vh3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vh3(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            rw2 rw2Var = (rw2) this.Y.k.getValue();
            this.X = 1;
            obj = rw2Var.a(this.Z, 3, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
