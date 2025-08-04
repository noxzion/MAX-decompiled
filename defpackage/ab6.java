package defpackage;

import com.google.android.gms.tasks.Task;

/* loaded from: classes2.dex */
public final /* synthetic */ class ab6 implements hx9, kx9, gx9 {
    public final /* synthetic */ eb6 a;

    public /* synthetic */ ab6(eb6 eb6Var) {
        this.a = eb6Var;
    }

    @Override // defpackage.gx9
    public void d() {
        eb6 eb6Var = this.a;
        udd.q(eb6Var.e, "startRetriever: canceled");
        eb6Var.h = null;
    }

    @Override // defpackage.hx9
    public void l(Task task) {
        eb6 eb6Var = this.a;
        udd.q(eb6Var.e, "retriever is complete");
        eb6Var.h = null;
    }

    @Override // defpackage.kx9
    public void onFailure(Exception exc) {
        eb6 eb6Var = this.a;
        udd.u(eb6Var.e, new uu3("startRetriever: failed", exc), null, new Object[0]);
        eb6Var.h = null;
    }
}
