package defpackage;

import com.google.android.gms.tasks.Task;

/* loaded from: classes2.dex */
public final /* synthetic */ class va6 implements hx9, kx9 {
    public final /* synthetic */ om7 a;

    @Override // defpackage.hx9
    public void l(Task task) {
        boolean zH = task.h();
        om7 om7Var = this.a;
        if (zH) {
            om7Var.j();
        } else {
            om7Var.k(null);
        }
    }

    @Override // defpackage.kx9
    public void onFailure(Exception exc) {
        this.a.k(exc);
    }
}
