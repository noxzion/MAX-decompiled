package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class h41 extends chd {
    public final /* synthetic */ int J0 = 1;
    public final Object K0;

    public h41(f41 f41Var) {
        super(f41Var);
        this.K0 = f41Var;
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        List list;
        switch (this.J0) {
            case 0:
                ((f41) this.K0).setLabel(((e41) pg7Var).b);
                break;
            case 1:
                View view = this.a;
                nr5 nr5Var = view instanceof nr5 ? (nr5) view : null;
                if (nr5Var != null) {
                    nr5Var.setIcon(phc.A0);
                    nr5Var.setTitle(new hge(jtb.chats_list_empty_state_title));
                    nr5Var.x(nr5Var.getContext().getString(jtb.chats_list_empty_state_action), new d5(29, this));
                    break;
                }
                break;
            default:
                tr5 tr5Var = (tr5) pg7Var;
                View view2 = this.a;
                xr5 xr5Var = view2 instanceof xr5 ? (xr5) view2 : null;
                if (xr5Var != null) {
                    zr5 zr5Var = tr5Var instanceof zr5 ? (zr5) tr5Var : null;
                    if (zr5Var != null && (list = zr5Var.a) != null) {
                        xr5Var.setVisibility(list.isEmpty() ^ true ? 0 : 8);
                        xr5Var.Z1.E(list);
                        xr5Var.setListener((vr5) this.K0);
                        break;
                    }
                }
                break;
        }
    }

    public h41(Context context, ExecutorService executorService, zx1 zx1Var) {
        super(new xr5(context, executorService));
        this.K0 = zx1Var;
    }

    public h41(Context context, gu2 gu2Var) {
        nr5 nr5Var = new nr5(context, null);
        nr5Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        super(nr5Var);
        this.K0 = gu2Var;
    }
}
