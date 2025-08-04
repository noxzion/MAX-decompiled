package defpackage;

import android.location.Location;
import com.google.android.gms.tasks.Task;

/* loaded from: classes2.dex */
public final /* synthetic */ class sa6 implements hx9, kx9 {
    public final /* synthetic */ za6 a;

    public /* synthetic */ sa6(za6 za6Var) {
        this.a = za6Var;
    }

    @Override // defpackage.hx9
    public void l(Task task) {
        boolean zH = task.h();
        za6 za6Var = this.a;
        if (!zH || task.f() == null) {
            ((km7) za6Var.a).U0();
            return;
        }
        Location location = (Location) task.f();
        ((km7) za6Var.a).p1(new dm7(location.getLatitude(), location.getLongitude(), location.getAltitude(), location.getAccuracy(), location.getBearing(), location.getSpeed()));
    }

    @Override // defpackage.kx9
    public void onFailure(Exception exc) {
        ((km7) this.a.a).U0();
    }
}
