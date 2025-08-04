package defpackage;

import android.widget.FrameLayout;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class y51 extends chd {
    public final w51 J0;

    public y51(FrameLayout frameLayout) {
        super(frameLayout);
        this.J0 = (w51) frameLayout.findViewById(uob.call_opponents);
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        this.J0.setOpponents((dga) pg7Var);
    }

    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void B(dga dgaVar, Object obj) {
        List list = obj instanceof List ? (List) obj : null;
        w51 w51Var = this.J0;
        if (list == null || list.isEmpty()) {
            w51Var.setOpponents(dgaVar);
            return;
        }
        rg5 rg5Var = new rg5(myc.L(new xi5(new es(2, list), new o8(18), oyc.a), x51.b));
        while (rg5Var.hasNext()) {
            cga cgaVar = (cga) rg5Var.next();
            if (!(cgaVar instanceof cga)) {
                throw new NoWhenBranchMatchedException();
            }
            w51Var.setOpponents(cgaVar.a);
        }
    }
}
