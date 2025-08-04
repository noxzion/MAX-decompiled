package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class sxb extends LinearLayout {
    public qxb a;
    public int b;
    public List c;

    private final void setDataList(List<rxb> list) {
        int size = list.size();
        int i = this.b;
        if (size <= i) {
            this.c = list;
            a();
            return;
        }
        this.c = o23.n0(list, i);
        a();
        udd.s(sxb.class.getName(), "Buttons count out of limit. Size -> " + list.size(), null);
    }

    private final void setMaxButtonsCount(int i) {
        if (i < 1) {
            return;
        }
        this.b = i;
        requestLayout();
    }

    public final void a() {
        int iX;
        if (getChildCount() < this.c.size()) {
            int size = this.c.size() - getChildCount();
            for (int i = 0; i < size; i++) {
                pxb pxbVar = new pxb(getContext());
                pxbVar.setId(View.generateViewId());
                addView(pxbVar);
            }
        }
        int i2 = 0;
        while (true) {
            if (!(i2 < getChildCount())) {
                int i3 = 0;
                for (Object obj : this.c) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        p23.G();
                        throw null;
                    }
                    rxb rxbVar = (rxb) obj;
                    pxb pxbVar2 = (pxb) getChildAt(i3);
                    pxbVar2.setId(rxbVar.a);
                    pxbVar2.setVisibility(0);
                    oxb oxbVar = rxbVar.b;
                    pxbVar2.setSize(oxbVar);
                    pxbVar2.setEnabled(rxbVar.d);
                    pxbVar2.setText(rxbVar.c);
                    a24.Z(pxbVar2, 300L, new xv5(this, 22, rxbVar));
                    ViewGroup.LayoutParams layoutParams = pxbVar2.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (i3 != 0) {
                        int iOrdinal = oxbVar.ordinal();
                        if (iOrdinal == 0) {
                            iX = a24.X(40 * dh4.c().getDisplayMetrics().density);
                        } else {
                            if (iOrdinal != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            iX = a24.X(24 * dh4.c().getDisplayMetrics().density);
                        }
                        marginLayoutParams.setMarginStart(iX);
                        pxbVar2.setLayoutParams(marginLayoutParams);
                    }
                    i3 = i4;
                }
                return;
            }
            int i5 = i2 + 1;
            View childAt = getChildAt(i2);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            childAt.setVisibility(8);
            i2 = i5;
        }
    }

    public final void setButtonToolDataList(List<rxb> list) {
        setDataList(list);
    }

    public final void setListener(qxb qxbVar) {
        this.a = qxbVar;
    }
}
