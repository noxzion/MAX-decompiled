package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ll5 extends l5e implements m26 {
    public int X;
    public /* synthetic */ Throwable Y;
    public /* synthetic */ long Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ i26 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll5(long j, i26 i26Var, Continuation continuation) {
        super(4, continuation);
        this.w0 = j;
        this.x0 = i26Var;
    }

    @Override // defpackage.m26
    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj3).longValue();
        ll5 ll5Var = new ll5(this.w0, this.x0, (Continuation) obj4);
        ll5Var.Y = (Throwable) obj2;
        ll5Var.Z = jLongValue;
        return ll5Var.o(jue.a);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            Throwable th = this.Y;
            if (this.Z < this.w0) {
                this.X = 1;
                obj = this.x0.invoke(th, this);
                if (obj == pu3Var) {
                    return pu3Var;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wx3.H(obj);
        boolean z = ((Boolean) obj).booleanValue();
        return Boolean.valueOf(z);
    }
}
