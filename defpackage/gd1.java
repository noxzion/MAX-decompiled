package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class gd1 extends jgd {
    public final nfc X;
    public final Executor Y;

    /* JADX WARN: Illegal instructions before constructor call */
    public gd1(nfc nfcVar) {
        ExecutorService executorServiceA = nqc.a.p().a();
        super(executorServiceA);
        this.X = nfcVar;
        this.Y = executorServiceA;
    }

    @Override // defpackage.jgd, defpackage.f6c
    public final int l(int i) {
        return ((pg7) this.o.f.get(i)).getL0();
    }

    @Override // defpackage.f6c
    public final void s(b7c b7cVar, int i, List list) {
        chd chdVar = (chd) b7cVar;
        boolean zIsEmpty = list.isEmpty();
        mu muVar = this.o;
        if (zIsEmpty) {
            chdVar.A((pg7) muVar.f.get(i));
            return;
        }
        if (((pg7) muVar.f.get(i)).getL0() != 1) {
            chdVar.A((pg7) muVar.f.get(i));
            return;
        }
        fd1 fd1Var = (fd1) chdVar;
        rg5 rg5Var = new rg5(myc.L(new xi5(new es(2, list), new jtf(1), oyc.a), x51.X));
        while (rg5Var.hasNext()) {
            zc1 zc1Var = (zc1) rg5Var.next();
            boolean z = zc1Var instanceof xc1;
            View view = fd1Var.a;
            if (z) {
                ((kh3) view).setName(((xc1) zc1Var).a);
            } else {
                if (zc1Var instanceof vc1) {
                    kh3 kh3Var = (kh3) view;
                    Integer num = ((vc1) zc1Var).a;
                    kh3Var.setMessage(num != null ? kh3Var.getContext().getString(num.intValue()) : null);
                } else if (zc1Var instanceof uc1) {
                    uc1 uc1Var = (uc1) zc1Var;
                    ((kh3) view).O(uc1Var.a.a, uc1Var.b, uc1Var.c);
                } else if (zc1Var instanceof wc1) {
                    wc1 wc1Var = (wc1) zc1Var;
                    fd1Var.F(wc1Var.b, wc1Var.a);
                } else {
                    if (!(zc1Var instanceof yc1)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ((kh3) view).setIconInfo(((yc1) zc1Var).a ? Integer.valueOf(n1a.I) : null);
                }
            }
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new fd1(viewGroup.getContext(), this.X);
        }
        throw new IllegalArgumentException(rf0.f(i, "Not supported viewType=", " for CallOpponentsListAdapter"));
    }
}
