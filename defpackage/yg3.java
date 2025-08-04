package defpackage;

import android.net.Uri;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yg3 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ bh3 Z;
    public final /* synthetic */ String w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg3(bh3 bh3Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Z = bh3Var;
        this.w0 = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yg3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yg3 yg3Var = new yg3(this.Z, this.w0, continuation);
        yg3Var.Y = obj;
        return yg3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        bh3 bh3Var = this.Z;
        try {
            if (i == 0) {
                wx3.H(obj);
                taf.o(bh3Var.A0, tg3.a);
                String str = this.w0;
                ikc ikcVar = bh3Var.c;
                this.X = 1;
                obj = ikc.c(ikcVar, str, false, this);
                if (obj == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
            kccVar = (Uri) obj;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        boolean z = kccVar instanceof kcc;
        if (!z) {
            if (z) {
                kccVar = null;
            }
            Uri uri = (Uri) kccVar;
            if (uri != null) {
                taf.o(bh3Var.A0, new rg3(uri));
            }
        } else {
            Throwable thA = mcc.a(kccVar);
            if (!(thA instanceof CancellationException)) {
                udd.s(bh3Var.o, "share: failed", thA);
                taf.o(bh3Var.A0, new qg3(new hge(cic.S2), true));
            }
        }
        taf.o(bh3Var.A0, pg3.a);
        return jue.a;
    }
}
