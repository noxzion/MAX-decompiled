package ru.ok.tamtam.stickers.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.f6c;
import defpackage.gc6;
import defpackage.jw4;

/* loaded from: classes2.dex */
public class RecyclerAutofitGridView extends RecyclerView {
    public final GridLayoutManager Z1;
    public int a2;
    public int b2;
    public View c2;
    public final jw4 d2;

    public RecyclerAutofitGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a2 = 5;
        this.d2 = new jw4(5, this);
        getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.a2);
        this.Z1 = gridLayoutManager;
        setLayoutManager(gridLayoutManager);
    }

    public final void F0() {
        if (this.c2 == null) {
            return;
        }
        f6c adapter = getAdapter();
        this.c2.setVisibility((adapter == null || adapter.j() <= 0) ? 0 : 8);
    }

    public int getSpanCount() {
        return this.a2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.b2 > 0) {
            this.Z1.A1(Math.max(1, getMeasuredWidth() / this.b2));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(f6c f6cVar) {
        f6c adapter = getAdapter();
        jw4 jw4Var = this.d2;
        if (adapter != null) {
            adapter.B(jw4Var);
        }
        super.setAdapter(f6cVar);
        if (this.c2 != null) {
            if (f6cVar != null) {
                f6cVar.z(jw4Var);
            }
            F0();
        }
    }

    public void setColumnWidth(int i) {
        this.b2 = i;
        requestLayout();
    }

    public void setDefaultColumns(int i) {
        this.a2 = i;
        this.Z1.A1(i);
        setLayoutManager(null);
        setLayoutManager(this.Z1);
    }

    public void setEmptyView(View view) {
        this.c2 = view;
        f6c adapter = getAdapter();
        if (adapter != null) {
            adapter.z(this.d2);
        }
        F0();
    }

    public void setSpanSizeLookup(gc6 gc6Var) {
        this.Z1.K = gc6Var;
    }
}
