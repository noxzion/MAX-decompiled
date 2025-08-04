package defpackage;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class la7 implements ed3 {
    public final ed3 a;
    public final /* synthetic */ w4 b;

    public la7(w4 w4Var, Context context, ExecutorService executorService, nfc nfcVar, r7e r7eVar) {
        this.b = w4Var;
        this.a = new jd3(context, executorService, nfcVar, r7eVar);
    }

    @Override // defpackage.ed3
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.ed3
    public final wd3 b() {
        return this.a.b();
    }

    @Override // defpackage.ed3
    public final void c(dd3 dd3Var) {
        this.a.c(dd3Var);
    }

    @Override // defpackage.ed3
    public final boolean d() {
        return this.a.d();
    }

    @Override // defpackage.ed3
    public final void e(dd3 dd3Var) {
        this.a.e(dd3Var);
    }

    @Override // defpackage.ed3
    public final boolean f() {
        return this.a.f();
    }

    @Override // defpackage.ed3
    public final boolean g() {
        if (this.a.g()) {
            return true;
        }
        ((rf4) this.b.c(rf4.class)).e();
        return false;
    }

    @Override // defpackage.ed3
    public final void invalidate() {
        this.a.invalidate();
    }
}
