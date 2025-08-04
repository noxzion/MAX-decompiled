package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h82 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ b92 Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h82(b92 b92Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = b92Var;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((h82) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new h82(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            String str = b92.O0;
            b92 b92Var = this.Y;
            udc udcVarE = b92Var.e();
            String str2 = this.Z;
            ArrayList arrayListE = udcVarE.e(str2);
            boolean zF = hhd.f(str2, "all.chat.folder");
            this.X = 1;
            obj = b92.b(b92Var, arrayListE, zF, this);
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
