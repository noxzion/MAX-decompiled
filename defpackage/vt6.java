package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class vt6 implements hx9, kx9, gx9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ wt6 b;

    public /* synthetic */ vt6(wt6 wt6Var, int i) {
        this.a = i;
        this.b = wt6Var;
    }

    @Override // defpackage.gx9
    public void d() {
        if (this.b.d != null) {
            xhd.i();
        }
    }

    @Override // defpackage.hx9
    public void l(Task task) {
        tt6 tt6VarI;
        wt6 wt6Var = this.b;
        switch (this.a) {
            case 0:
                if (task.h()) {
                    wt6Var.c = (bdc) task.f();
                    break;
                }
                break;
            default:
                if (wt6Var.d != null && (tt6VarI = o2a.a.i()) != null) {
                    List list = tt6.p;
                    tt6VarI.c(1, null);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.kx9
    public void onFailure(Exception exc) {
        if (this.b.d != null) {
            xhd.i();
        }
    }
}
