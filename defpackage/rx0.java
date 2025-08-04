package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import java.util.BitSet;
import one.me.sdk.uikit.common.views.EmptySearchView;
import org.apache.http.util.LangUtils;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class rx0 extends chd {
    public final /* synthetic */ int J0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rx0(View view, int i) {
        super(view);
        this.J0 = i;
    }

    private final void G(pg7 pg7Var) {
    }

    private final void H(pg7 pg7Var) {
    }

    private final void I(pg7 pg7Var) {
    }

    private final void J(pg7 pg7Var) {
    }

    private final void K(pg7 pg7Var) {
    }

    private final void L(pg7 pg7Var) {
    }

    private final void M(pg7 pg7Var) {
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) throws Resources.NotFoundException {
        switch (this.J0) {
            case 0:
                if (pg7Var instanceof xy0) {
                    View view = this.a;
                    ((TextView) view).setText(((xy0) pg7Var).a.a(((TextView) view).getContext()));
                    break;
                }
                break;
            case 1:
                if (pg7Var instanceof wy0) {
                    View view2 = this.a;
                    ((TextView) view2).setText(((wy0) pg7Var).a.a(((TextView) view2).getContext()));
                    break;
                }
                break;
            case 2:
                ((r51) this.a).setOpponents(((vb1) pg7Var).b);
                break;
            case 4:
                break;
            case 5:
                F((xb1) pg7Var);
                break;
            case 6:
                View view3 = this.a;
                yu2 yu2Var = (yu2) view3;
                if (yu2Var.b == null) {
                    xu2 xu2Var = new xu2();
                    yu2Var.c.c(xu2Var);
                    yu2Var.b = xu2Var;
                }
                view3.requestLayout();
                view3.invalidate();
                break;
            case 7:
                EmptySearchView emptySearchView = (EmptySearchView) this.a;
                emptySearchView.setTitle(rhc.c0);
                emptySearchView.setDescription(rhc.b0);
                emptySearchView.setIsButtonVisible(false);
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                if (pg7Var instanceof gtc) {
                    View view4 = this.a;
                    ((TextView) view4).setText(((gtc) pg7Var).a.a(((TextView) view4).getContext()));
                    break;
                }
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                if (pg7Var instanceof zsc) {
                    View view5 = this.a;
                    ((TextView) view5).setText(((zsc) pg7Var).a.a(((TextView) view5).getContext()));
                    break;
                }
                break;
            case LangUtils.HASH_SEED /* 17 */:
                if (pg7Var instanceof ysc) {
                    View view6 = this.a;
                    ((TextView) view6).setText(((ysc) pg7Var).a.a(((TextView) view6).getContext()));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.chd
    public void B(pg7 pg7Var, Object obj) throws Resources.NotFoundException {
        switch (this.J0) {
            case 2:
                vb1 vb1Var = (vb1) pg7Var;
                ub1 ub1Var = obj instanceof ub1 ? (ub1) obj : null;
                View view = this.a;
                if (ub1Var == null) {
                    ((r51) view).setOpponents(vb1Var.b);
                    break;
                } else if (((BitSet) ub1Var.b).get(0)) {
                    ((r51) view).setOpponents(vb1Var.b);
                    break;
                }
                break;
            case 5:
                xb1 xb1Var = (xb1) pg7Var;
                wb1 wb1Var = obj instanceof wb1 ? (wb1) obj : null;
                if (wb1Var == null) {
                    F(xb1Var);
                    break;
                } else {
                    BitSet bitSet = (BitSet) wb1Var.b;
                    boolean z = bitSet.get(0);
                    View view2 = this.a;
                    if (z) {
                        ai1 ai1Var = xb1Var.c;
                        view2.setVisibility(ai1Var.a() ? 0 : 8);
                        uj1 uj1Var = (uj1) view2;
                        boolean z2 = uj1Var.L0;
                        boolean z3 = ai1Var.e;
                        if (z2 != z3) {
                            uj1Var.L0 = z3;
                            uj1Var.M0.setEndView(new z6d(z3, true));
                        }
                    }
                    if (bitSet.get(1)) {
                        ((uj1) view2).setTitle(xb1Var.b);
                        break;
                    }
                }
                break;
            default:
                super.B(pg7Var, obj);
                break;
        }
    }

    @Override // defpackage.chd
    public void D() {
        switch (this.J0) {
            case 6:
                yu2 yu2Var = (yu2) this.a;
                xu2 xu2Var = yu2Var.b;
                if (xu2Var != null) {
                    yu2Var.c.f(xu2Var);
                }
                yu2Var.b = null;
                break;
        }
    }

    public void F(xb1 xb1Var) throws Resources.NotFoundException {
        ai1 ai1Var = xb1Var.c;
        int i = ai1Var.a() ? 0 : 8;
        View view = this.a;
        view.setVisibility(i);
        uj1 uj1Var = (uj1) view;
        boolean z = uj1Var.L0;
        boolean z2 = ai1Var.e;
        if (z != z2) {
            uj1Var.L0 = z2;
            uj1Var.M0.setEndView(new z6d(z2, true));
        }
        uj1Var.setTitle(xb1Var.b);
    }
}
