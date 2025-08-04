package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class my extends l5e implements i26 {
    public final /* synthetic */ boolean A0;
    public Integer X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ ny w0;
    public final /* synthetic */ vo8 x0;
    public final /* synthetic */ int y0;
    public final /* synthetic */ Long z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my(ny nyVar, vo8 vo8Var, int i, Long l, boolean z, Continuation continuation) {
        super(2, continuation);
        this.w0 = nyVar;
        this.x0 = vo8Var;
        this.y0 = i;
        this.z0 = l;
        this.A0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((my) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        my myVar = new my(this.w0, this.x0, this.y0, this.z0, this.A0, continuation);
        myVar.Z = obj;
        return myVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        yc4 yc4VarD;
        Object objAwaitInternal;
        String str;
        Object objA;
        Integer num;
        Integer num2;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        Integer num3 = null;
        vo8 vo8Var = this.x0;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Z;
            ny nyVar = this.w0;
            xm8 xm8VarA = rp8.a((rp8) nyVar.e.getValue(), vo8Var);
            zc4 zc4VarD = xs7.d(ou3Var, null, new ly(this.w0, this.x0, this.z0, this.A0, null), 3);
            int i2 = this.y0;
            yc4VarD = xs7.d(ou3Var, null, new ky(this.w0, xm8VarA, this.z0, i2 == 0 ? ((w6a) nyVar.h.getValue()).f() : i2, null), 3);
            this.Z = yc4VarD;
            this.Y = 1;
            objAwaitInternal = zc4VarD.awaitInternal(this);
            if (objAwaitInternal == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                num = this.X;
                String str2 = (String) this.Z;
                wx3.H(obj);
                str = str2;
                objA = obj;
                CharSequence charSequence = (CharSequence) objA;
                num2 = new Integer(vo8Var.b());
                int iIntValue = num2.intValue();
                if (this.z0 == null && iIntValue > 1) {
                    num3 = num2;
                }
                return new iy(charSequence, str, num, num3);
            }
            yc4VarD = (yc4) this.Z;
            wx3.H(obj);
            objAwaitInternal = obj;
        }
        wia wiaVar = (wia) objAwaitInternal;
        str = (String) wiaVar.a;
        Integer num4 = (Integer) wiaVar.b;
        this.Z = str;
        this.X = num4;
        this.Y = 2;
        objA = yc4VarD.a(this);
        if (objA == pu3Var) {
            return pu3Var;
        }
        num = num4;
        CharSequence charSequence2 = (CharSequence) objA;
        num2 = new Integer(vo8Var.b());
        int iIntValue2 = num2.intValue();
        if (this.z0 == null) {
            num3 = num2;
        }
        return new iy(charSequence2, str, num, num3);
    }
}
