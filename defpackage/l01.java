package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l01 extends l5e implements o26 {
    public /* synthetic */ boolean X;
    public /* synthetic */ boolean Y;
    public /* synthetic */ boolean Z;
    public /* synthetic */ boolean w0;
    public final /* synthetic */ t97 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l01(t97 t97Var, Continuation continuation) {
        super(5, continuation);
        this.x0 = t97Var;
    }

    @Override // defpackage.o26
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
        l01 l01Var = new l01(this.x0, (Continuation) obj5);
        l01Var.X = zBooleanValue;
        l01Var.Y = zBooleanValue2;
        l01Var.Z = zBooleanValue3;
        l01Var.w0 = zBooleanValue4;
        return l01Var.o(jue.a);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean z = this.X;
        boolean z2 = this.Y;
        boolean z3 = this.Z;
        boolean z4 = this.w0;
        boolean z5 = false;
        if (((kb5) ((jb5) this.x0.getValue())).p() && z4 && !z3 && z2 && z) {
            z5 = true;
        }
        return Boolean.valueOf(z5);
    }
}
