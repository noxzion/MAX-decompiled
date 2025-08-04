package defpackage;

import java.io.File;
import kotlin.coroutines.Continuation;
import one.me.sdk.transfer.domain.UploadException;

/* loaded from: classes2.dex */
public final class t5e extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ h6e Z;
    public final /* synthetic */ fwe w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5e(h6e h6eVar, fwe fweVar, Continuation continuation) {
        super(2, continuation);
        this.Z = h6eVar;
        this.w0 = fweVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((t5e) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        t5e t5eVar = new t5e(this.Z, this.w0, continuation);
        t5eVar.Y = obj;
        return t5eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        rj5 rj5Var;
        Object kccVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            rj5Var = (rj5) this.Y;
            String str = this.Z.b;
            fwe fweVar = this.w0;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, str, "Starting uploading data=" + fweVar, null);
            }
            h6e h6eVar = this.Z;
            fwe fweVar2 = this.w0;
            h6eVar.getClass();
            try {
                kccVar = Long.valueOf(new File(fweVar2.a).lastModified());
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            if (kccVar instanceof kcc) {
                kccVar = 0L;
            }
            long jLongValue = ((Number) kccVar).longValue();
            if (jLongValue != 0 && jLongValue != fweVar2.b) {
                udd.q(h6eVar.b, "File is changed during uploading, aborting!");
                throw new UploadException("Error to upload, file changed");
            }
            h6e h6eVar2 = this.Z;
            fwe fweVar3 = this.w0;
            this.Y = rj5Var;
            this.X = 1;
            obj = h6e.a(h6eVar2, fweVar3, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jue.a;
            }
            rj5Var = (rj5) this.Y;
            wx3.H(obj);
        }
        wve wveVar = (wve) obj;
        String str2 = this.Z.b;
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.X, str2, "Retrieved upload from repository = " + wveVar, null);
        }
        this.Y = null;
        this.X = 2;
        if (rj5Var.a(wveVar, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
