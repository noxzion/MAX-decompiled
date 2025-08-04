package ru.ok.tamtam.markdown.ui.markdownmenu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.a24;
import defpackage.n6c;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lru/ok/tamtam/markdown/ui/markdownmenu/HorizontalMenuLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "markdown-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class HorizontalMenuLinearLayoutManager extends LinearLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final boolean e() {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final boolean f() {
        return false;
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean g(n6c n6cVar) {
        return n6cVar != null;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final n6c s() {
        n6c n6cVarS = super.s();
        t1(n6cVarS);
        return n6cVarS;
    }

    @Override // androidx.recyclerview.widget.a
    public final n6c t(Context context, AttributeSet attributeSet) {
        n6c n6cVar = new n6c(context, attributeSet);
        t1(n6cVar);
        return n6cVar;
    }

    public final void t1(n6c n6cVar) {
        ((ViewGroup.MarginLayoutParams) n6cVar).width = a24.W(((this.n - K()) - J()) / G());
    }

    @Override // androidx.recyclerview.widget.a
    public final n6c u(ViewGroup.LayoutParams layoutParams) {
        n6c n6cVarU = super.u(layoutParams);
        t1(n6cVarU);
        return n6cVarU;
    }
}
