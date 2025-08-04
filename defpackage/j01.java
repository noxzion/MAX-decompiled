package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j01 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ boolean Y;
    public /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j01(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Boolean bool = (Boolean) obj;
        switch (this.X) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                j01 j01Var = new j01(3, (Continuation) obj3, 0);
                j01Var.Y = zBooleanValue;
                j01Var.Z = zBooleanValue2;
                return j01Var.o(jue.a);
            case 1:
                boolean zBooleanValue3 = bool.booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                j01 j01Var2 = new j01(3, (Continuation) obj3, 1);
                j01Var2.Y = zBooleanValue3;
                j01Var2.Z = zBooleanValue4;
                return j01Var2.o(jue.a);
            default:
                boolean zBooleanValue5 = bool.booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                j01 j01Var3 = new j01(3, (Continuation) obj3, 2);
                j01Var3.Y = zBooleanValue5;
                j01Var3.Z = zBooleanValue6;
                return j01Var3.o(jue.a);
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                return Boolean.valueOf(this.Y && !this.Z);
            case 1:
                wx3.H(obj);
                return Boolean.valueOf(this.Y && !this.Z);
            default:
                wx3.H(obj);
                return Boolean.valueOf(this.Y || this.Z);
        }
    }
}
