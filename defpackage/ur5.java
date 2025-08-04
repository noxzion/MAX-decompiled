package defpackage;

import android.view.ViewGroup;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class ur5 extends jgd {
    public final /* synthetic */ int X = 1;
    public final Object Y;
    public final Object Z;
    public final n26 w0;

    public ur5(ExecutorService executorService, zx1 zx1Var, gu2 gu2Var) {
        super(executorService);
        this.Y = executorService;
        this.Z = zx1Var;
        this.w0 = gu2Var;
    }

    @Override // defpackage.f6c
    public void s(b7c b7cVar, int i, List list) {
        switch (this.X) {
            case 1:
                chd chdVar = (chd) b7cVar;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next() instanceof ci8) {
                            chdVar.B((pg7) this.o.f.get(i), o23.e0(list));
                            break;
                        }
                    }
                }
                r(chdVar, i);
                break;
            default:
                super.s(b7cVar, i, list);
                break;
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        switch (this.X) {
            case 0:
                if (i == xob.oneme_folder_widget_section_view_type) {
                    return new h41(viewGroup.getContext(), (ExecutorService) ((Executor) this.Y), (zx1) ((vr5) this.Z));
                }
                if (i == xob.oneme_folder_widget_section_empty_view_type) {
                    return new h41(viewGroup.getContext(), (gu2) ((s16) this.w0));
                }
                throw new IllegalStateException(("Not supported viewType " + i + " for " + ur5.class.getName()).toString());
            default:
                if (i != a7a.D) {
                    return new rq3(viewGroup.getContext(), (h87) ((u16) this.Z));
                }
                return new rq3(viewGroup.getContext(), (smc) this.Y, (io8) ((u16) this.w0));
        }
    }

    public ur5(ExecutorService executorService, smc smcVar, h87 h87Var, io8 io8Var) {
        super(executorService);
        this.Y = smcVar;
        this.Z = h87Var;
        this.w0 = io8Var;
    }
}
