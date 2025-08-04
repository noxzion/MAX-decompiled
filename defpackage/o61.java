package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class o61 extends jgd {
    public final mod X;
    public final Executor Y;

    public o61(mod modVar, ExecutorService executorService) {
        super(executorService);
        this.X = modVar;
        this.Y = executorService;
    }

    @Override // defpackage.f6c
    public final void s(b7c b7cVar, int i, List list) {
        n61 n61Var = (n61) b7cVar;
        if (list.isEmpty()) {
            n61Var.A((eh6) this.o.f.get(i));
            return;
        }
        rg5 rg5Var = new rg5(myc.L(new xi5(new es(2, list), new o8(19), oyc.a), x51.c));
        while (rg5Var.hasNext()) {
            dh6 dh6Var = (dh6) rg5Var.next();
            boolean z = dh6Var instanceof bh6;
            View view = n61Var.a;
            if (z) {
                ((fh3) view).setTitle(((bh6) dh6Var).a);
            } else if (dh6Var instanceof xg6) {
                xg6 xg6Var = (xg6) dh6Var;
                boolean z2 = xg6Var.d;
                long j = xg6Var.a;
                if (z2) {
                    fh3 fh3Var = (fh3) view;
                    fh3Var.F(j, null, null);
                    fh3Var.setAvatarOverlay((oc0) n61Var.K0.getValue());
                } else {
                    fh3 fh3Var2 = (fh3) view;
                    fh3Var2.setAvatarOverlay(null);
                    String str = xg6Var.c;
                    if (str == null) {
                        str = "";
                    }
                    fh3Var2.F(j, xg6Var.b, str);
                }
            } else if (dh6Var instanceof ch6) {
                ((fh3) view).setTime(((ch6) dh6Var).a);
            } else if (dh6Var instanceof ah6) {
                ((fh3) view).C(((ah6) dh6Var).a);
            } else if (dh6Var instanceof zg6) {
                ((fh3) view).setDescription(((zg6) dh6Var).a);
            } else {
                if (!(dh6Var instanceof yg6)) {
                    throw new NoWhenBranchMatchedException();
                }
                fh3 fh3Var3 = (fh3) view;
                yg6 yg6Var = (yg6) dh6Var;
                fh3Var3.A(yg6Var.a == 1);
                fh3Var3.B(yg6Var.a == 2);
            }
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        return new n61(new fh3(viewGroup.getContext(), null), this.X);
    }
}
