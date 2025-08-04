package defpackage;

import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ey8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ zz8 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey8(String str, zz8 zz8Var, Continuation continuation) {
        super(2, continuation);
        this.Y = str;
        this.Z = zz8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ey8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ey8(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            String str = this.Y;
            Uri uri = Uri.parse(str);
            zz8 zz8Var = this.Z;
            bc bcVarE = ((ef7) zz8Var.a1.getValue()).e(uri);
            ac acVar = new ac(zz8Var, 28, str);
            this.X = 1;
            if (bcVarE.c(acVar, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
