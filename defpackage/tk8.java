package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class tk8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ cl8 Y;
    public final /* synthetic */ i22 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk8(cl8 cl8Var, i22 i22Var, Continuation continuation) {
        super(2, continuation);
        this.Y = cl8Var;
        this.Z = i22Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((tk8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new tk8(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            v86 v86Var = (v86) this.Y.A0.getValue();
            long j = this.Z.b.a;
            this.X = 1;
            obj = v86Var.a(j, ch2.MEMBER, 0L, null, this);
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
