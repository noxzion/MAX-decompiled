package one.me.calls.ui.view.mode.grid;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import defpackage.e3;
import defpackage.fc6;
import defpackage.n6c;
import defpackage.o51;
import defpackage.og0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lone/me/calls/ui/view/mode/grid/CallGridLayoutManager;", "Landroidx/recyclerview/widget/GridLayoutManager;", "o51", "og0", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class CallGridLayoutManager extends GridLayoutManager {
    public final Context M;
    public final int N;
    public final og0 O;
    public o51 P;

    public CallGridLayoutManager(Context context, int i, og0 og0Var) {
        super(2);
        this.M = context;
        this.N = i;
        this.O = og0Var;
        this.P = new e3(this);
    }

    public final void C1(fc6 fc6Var) {
        int iH = this.P.h();
        og0 og0Var = this.O;
        ((ViewGroup.MarginLayoutParams) fc6Var).height = ((iH - (og0Var.k() * this.N)) + 1) / og0Var.k();
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.a
    public final boolean g(n6c n6cVar) {
        n6c n6cVarS = s();
        return (n6cVar instanceof fc6) && ((ViewGroup.MarginLayoutParams) n6cVarS).width == ((ViewGroup.MarginLayoutParams) n6cVar).width && ((ViewGroup.MarginLayoutParams) n6cVarS).height == ((ViewGroup.MarginLayoutParams) n6cVar).height;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final n6c s() {
        n6c n6cVarS = super.s();
        C1((fc6) n6cVarS);
        return n6cVarS;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.a
    public final n6c t(Context context, AttributeSet attributeSet) {
        n6c n6cVarT = super.t(context, attributeSet);
        C1((fc6) n6cVarT);
        return n6cVarT;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.a
    public final n6c u(ViewGroup.LayoutParams layoutParams) {
        n6c n6cVarU = super.u(layoutParams);
        C1((fc6) n6cVarU);
        return n6cVarU;
    }
}
