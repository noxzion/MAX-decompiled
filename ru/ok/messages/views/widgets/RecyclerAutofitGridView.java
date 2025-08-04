package ru.ok.messages.views.widgets;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.a;
import defpackage.ty4;

/* loaded from: classes2.dex */
public class RecyclerAutofitGridView extends ty4 {
    public int n2;
    public int o2;
    public int p2;

    public RecyclerAutofitGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (2 == getContext().getResources().getConfiguration().orientation) {
            this.p2 = 8;
        } else {
            this.p2 = 4;
        }
        getContext();
        setLayoutManager(new GridLayoutManager(this.p2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        a layoutManager = getLayoutManager();
        if ((layoutManager instanceof GridLayoutManager) && this.n2 > 0) {
            int iMax = Math.max(2, getMeasuredWidth() / this.n2);
            int i3 = this.p2;
            if (iMax > i3) {
                iMax = i3;
            }
            ((GridLayoutManager) layoutManager).A1(iMax);
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager) || this.o2 <= 0) {
            return;
        }
        int iMax2 = Math.max(2, getMeasuredWidth() / this.o2);
        int i4 = this.p2;
        if (iMax2 > i4) {
            iMax2 = i4;
        }
        ((StaggeredGridLayoutManager) layoutManager).m1(iMax2);
    }

    public void setColumnWidth(int i) {
        this.n2 = i;
        requestLayout();
    }

    public void setMaxColumns(int i) {
        this.p2 = i;
    }

    public void setStaggeredColumnWidth(int i) {
        this.o2 = i;
        requestLayout();
    }
}
