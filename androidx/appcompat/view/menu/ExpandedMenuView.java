package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.jm8;
import defpackage.ol8;
import defpackage.pl8;
import defpackage.ul8;
import defpackage.ydc;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements ol8, jm8, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public pl8 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        ydc ydcVarD = ydc.D(context, attributeSet, b, R.attr.listViewStyle, 0);
        TypedArray typedArray = (TypedArray) ydcVarD.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(ydcVarD.y(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(ydcVarD.y(1));
        }
        ydcVarD.E();
    }

    @Override // defpackage.ol8
    public final boolean a(ul8 ul8Var) {
        return this.a.q(ul8Var, null, 0);
    }

    @Override // defpackage.jm8
    public final void b(pl8 pl8Var) {
        this.a = pl8Var;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        a((ul8) getAdapter().getItem(i));
    }
}
