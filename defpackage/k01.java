package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k01 extends l5e implements m26 {
    public /* synthetic */ boolean X;
    public /* synthetic */ boolean Y;
    public /* synthetic */ ea Z;

    @Override // defpackage.m26
    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        k01 k01Var = new k01(4, (Continuation) obj4);
        k01Var.X = zBooleanValue;
        k01Var.Y = zBooleanValue2;
        k01Var.Z = (ea) obj3;
        return k01Var.o(jue.a);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean z = this.X;
        boolean z2 = this.Y;
        ea eaVar = this.Z;
        boolean z3 = false;
        if ((eaVar.a || eaVar.c) && z && z2) {
            z3 = true;
        }
        return Boolean.valueOf(z3);
    }
}
