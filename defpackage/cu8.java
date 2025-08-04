package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cu8 extends l5e implements m26 {
    public int X;
    public /* synthetic */ ot8 Y;
    public /* synthetic */ rt8 Z;
    public /* synthetic */ boolean w0;
    public final /* synthetic */ nu8 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu8(nu8 nu8Var, Continuation continuation) {
        super(4, continuation);
        this.x0 = nu8Var;
    }

    @Override // defpackage.m26
    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        cu8 cu8Var = new cu8(this.x0, (Continuation) obj4);
        cu8Var.Y = (ot8) obj;
        cu8Var.Z = (rt8) obj2;
        cu8Var.w0 = zBooleanValue;
        return cu8Var.o(jue.a);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ot8 ot8Var = this.Y;
            rt8 rt8Var = this.Z;
            boolean z = this.w0;
            this.Y = null;
            this.X = 1;
            obj = nu8.q(this.x0, ot8Var, rt8Var, z, this);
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
