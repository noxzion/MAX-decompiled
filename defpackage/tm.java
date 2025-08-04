package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class tm extends ccf {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tm(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.ccf, defpackage.bcf
    public void b() {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                ((sm) obj).b.K0.setVisibility(0);
                break;
            case 1:
                dn dnVar = (dn) obj;
                dnVar.K0.setVisibility(0);
                if (dnVar.K0.getParent() instanceof View) {
                    View view = (View) dnVar.K0.getParent();
                    WeakHashMap weakHashMap = eaf.a;
                    r9f.c(view);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.bcf
    public final void c() {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                sm smVar = (sm) obj;
                smVar.b.K0.setAlpha(1.0f);
                dn dnVar = smVar.b;
                dnVar.N0.d(null);
                dnVar.N0 = null;
                break;
            case 1:
                dn dnVar2 = (dn) obj;
                dnVar2.K0.setAlpha(1.0f);
                dnVar2.N0.d(null);
                dnVar2.N0 = null;
                break;
            default:
                b2b b2bVar = (b2b) obj;
                ((dn) b2bVar.c).K0.setVisibility(8);
                dn dnVar3 = (dn) b2bVar.c;
                PopupWindow popupWindow = dnVar3.L0;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (dnVar3.K0.getParent() instanceof View) {
                    View view = (View) dnVar3.K0.getParent();
                    WeakHashMap weakHashMap = eaf.a;
                    r9f.c(view);
                }
                dnVar3.K0.e();
                dnVar3.N0.d(null);
                dnVar3.N0 = null;
                ViewGroup viewGroup = dnVar3.P0;
                WeakHashMap weakHashMap2 = eaf.a;
                r9f.c(viewGroup);
                break;
        }
    }
}
