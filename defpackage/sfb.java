package defpackage;

import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sfb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fgb Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sfb(fgb fgbVar, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = fgbVar;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sfb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sfb(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            fgb fgbVar = this.Y;
            ef7 ef7Var = (ef7) fgbVar.B0.getValue();
            ef7Var.getClass();
            String str = this.Z;
            bc bcVarE = ef7Var.e(Uri.parse(str));
            of9 of9Var = new of9(fgbVar, 7, str);
            this.X = 1;
            if (bcVarE.c(of9Var, this) == pu3Var) {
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
