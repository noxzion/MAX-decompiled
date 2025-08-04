package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final /* synthetic */ class yr0 implements tn1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AtomicReference b;

    public /* synthetic */ yr0(AtomicReference atomicReference, int i) {
        this.a = i;
        this.b = atomicReference;
    }

    @Override // defpackage.tn1
    public final String z(sn1 sn1Var) {
        switch (this.a) {
            case 0:
                this.b.set(sn1Var);
                return "Data closed";
            case 1:
                this.b.set(new cs1(0, sn1Var));
                return "OnScreenFlashUiApplied";
            case 2:
                this.b.set(sn1Var);
                return "Data closed";
            case 3:
                this.b.set(sn1Var);
                return "acquireInputBuffer";
            case 4:
                this.b.set(sn1Var);
                return "mReleasedFuture";
            default:
                this.b.set(sn1Var);
                return "Terminate InputBuffer";
        }
    }
}
