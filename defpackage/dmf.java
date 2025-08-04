package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dmf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kmf Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ byte[] w0;
    public final /* synthetic */ String x0;
    public final /* synthetic */ String y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmf(kmf kmfVar, String str, byte[] bArr, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.Y = kmfVar;
        this.Z = str;
        this.w0 = bArr;
        this.x0 = str2;
        this.y0 = str3;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dmf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dmf(this.Y, this.Z, this.w0, this.x0, this.y0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String str;
        String str2;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            b0d b0dVar = this.Y.G0;
            this.X = 1;
            b0dVar.getClass();
            r57 r57Var = r57.d;
            r57Var.getClass();
            knf knfVar = (knf) r57Var.a(knf.Companion.serializer(), this.Z);
            byte[] bArr = this.w0;
            Object objO = ((us0) b0dVar.X).o(new g57(knfVar, (bArr == null || (str = this.x0) == null || (str2 = this.y0) == null) ? null : new hnf(str, str2, bArr)), this);
            if (objO != pu3Var) {
                objO = jueVar;
            }
            if (objO == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
