package defpackage;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public final class dc extends ifb {
    public final /* synthetic */ int J0;
    public final Object K0;

    public dc(Context context, int i) {
        this.J0 = i;
        switch (i) {
            case 1:
                n7d n7dVar = new n7d(context, null);
                super(n7dVar);
                o7d o7dVar = new o7d(128, 0, new hge(l8a.I), null, null, Integer.valueOf(phc.f2), w6d.a, null, null, 0, null, 1816);
                this.K0 = o7dVar;
                n7dVar.setModelItem(o7dVar);
                break;
            case 2:
                n7d n7dVar2 = new n7d(context, null);
                super(n7dVar2);
                this.K0 = n7dVar2;
                n7dVar2.setMinHeight(a24.X(56 * dh4.c().getDisplayMetrics().density));
                break;
            default:
                n7d n7dVar3 = new n7d(context, null);
                super(n7dVar3);
                o7d o7dVar2 = new o7d(64, 0, new hge(l8a.B), null, null, Integer.valueOf(phc.f2), w6d.a, null, null, 0, null, 1816);
                this.K0 = o7dVar2;
                n7dVar3.setModelItem(o7dVar2);
                break;
        }
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        switch (this.J0) {
            case 0:
                ((n7d) this.a).setModelItem(o7d.k((o7d) this.K0, null, new x6d(new lge(String.valueOf(((ybb) pg7Var).a)), null), 1983));
                return;
            case 1:
                ((n7d) this.a).setModelItem(o7d.k((o7d) this.K0, null, new x6d(new lge(String.valueOf(((kcb) pg7Var).a)), null), 1983));
                return;
            default:
                hr1.r(pg7Var);
                throw null;
        }
    }

    @Override // defpackage.ifb
    public final void H(View.OnClickListener onClickListener) {
        switch (this.J0) {
            case 0:
                a24.Z(this.a, 300L, onClickListener);
                break;
            case 1:
                a24.Z(this.a, 300L, onClickListener);
                break;
            default:
                a24.Z((n7d) this.K0, 300L, onClickListener);
                break;
        }
    }

    @Override // defpackage.ifb
    public void I(View.OnLongClickListener onLongClickListener) {
        switch (this.J0) {
            case 2:
                ((n7d) this.K0).setOnLongClickListener(onLongClickListener);
                break;
        }
    }
}
