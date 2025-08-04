package defpackage;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final /* synthetic */ class ar1 implements tn1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ lr1 b;

    public /* synthetic */ ar1(lr1 lr1Var, int i) {
        this.a = i;
        this.b = lr1Var;
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        int i = this.a;
        lr1 lr1Var = this.b;
        lr1Var.getClass();
        switch (i) {
            case 0:
                try {
                    lr1Var.c.execute(new dr1(lr1Var, 1, sn1Var));
                    return "isMeteringRepeatingAttached";
                } catch (RejectedExecutionException unused) {
                    sn1Var.d(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
                    return "isMeteringRepeatingAttached";
                }
            default:
                try {
                    ArrayList arrayList = new ArrayList(lr1Var.a.s().b().c);
                    arrayList.add((ut1) lr1Var.M0.Y);
                    arrayList.add(new er1(lr1Var, sn1Var));
                    ku1 ku1Var = lr1Var.b;
                    ku1Var.a.Z(lr1Var.x0.a, lr1Var.c, lp.j(arrayList));
                    return "configAndCloseTask";
                } catch (CameraAccessExceptionCompat | SecurityException e) {
                    e.getMessage();
                    lr1Var.toString();
                    sn1Var.d(e);
                    return "configAndCloseTask";
                }
        }
    }
}
