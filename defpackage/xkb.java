package defpackage;

import android.net.Uri;
import java.io.File;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xkb extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ykb Z;
    public final /* synthetic */ File w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xkb(ykb ykbVar, File file, Continuation continuation) {
        super(2, continuation);
        this.Z = ykbVar;
        this.w0 = file;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xkb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xkb xkbVar = new xkb(this.Z, this.w0, continuation);
        xkbVar.Y = obj;
        return xkbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        Object objU;
        Object kccVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        ykb ykbVar = this.Z;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            lkc lkcVar = ykbVar.c;
            this.Y = ou3Var;
            this.X = 1;
            lkcVar.getClass();
            objU = xs7.U(sk9.a.plus(lkcVar.b), new kkc(this.w0, lkcVar, null), this);
            if (objU == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            objU = obj;
        }
        Uri uri = (Uri) objU;
        jue jueVar = jue.a;
        if (uri == null) {
            return jueVar;
        }
        try {
            kccVar = ((xh0) ykbVar.Z).d(uri.toString());
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        e7f e7fVar = (e7f) (kccVar instanceof kcc ? null : kccVar);
        tk7 tk7Var = new tk7(3, uri.toString().hashCode(), uri.toString(), e7fVar != null ? e7fVar.a : uri.toString(), 0, 0L, "video/mp4", 0L, null);
        taf.o(ykbVar.A0, new mkb(tk7Var, ykbVar.o.f.r(tk7Var)));
        return jueVar;
    }
}
