package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class ewd extends ViewGroup implements mhe {
    public final gwd a;
    public final RecyclerView b;

    public ewd(Context context) {
        super(context, null);
        gwd gwdVar = new gwd(context);
        this.a = gwdVar;
        RecyclerView recyclerView = new RecyclerView(context, null);
        recyclerView.setId(gaa.f);
        recyclerView.setLayoutManager(new LinearLayoutManager(0, false));
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setOverScrollMode(2);
        int iX = a24.X(4 * dh4.c().getDisplayMetrics().density);
        a24.X(12 * dh4.c().getDisplayMetrics().density);
        recyclerView.j(new vi2(iX, iX, 5));
        recyclerView.setHasFixedSize(true);
        this.b = recyclerView;
        setClipChildren(false);
        addView(gwdVar);
        addView(recyclerView);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        gwd gwdVar = this.a;
        int measuredWidth = gwdVar.getMeasuredWidth() + paddingStart;
        gwd gwdVar2 = this.a;
        xy6.z(paddingStart, paddingTop, measuredWidth, gwdVar2.getMeasuredHeight() + paddingTop, gwdVar, this);
        RecyclerView recyclerView = this.b;
        xy6.z(0, gwdVar2.getBottom(), getMeasuredWidth(), recyclerView.getMeasuredHeight() + gwdVar2.getBottom(), recyclerView, this);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        gwd gwdVar = this.a;
        gwdVar.measure(i, i2);
        RecyclerView recyclerView = this.b;
        recyclerView.measure(i, i2);
        setMeasuredDimension(size, recyclerView.getMeasuredHeight() + gwdVar.getMeasuredHeight());
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.a.onThemeChanged(pdaVar);
    }

    public final void setHeaderClickAction(s16 s16Var) {
        a24.Z(this.a.getHeaderButton(), 300L, new q6(27, s16Var));
    }
}
