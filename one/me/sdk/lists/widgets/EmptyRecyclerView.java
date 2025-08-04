package one.me.sdk.lists.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.f6c;
import defpackage.h6c;
import defpackage.hc9;
import defpackage.hhd;
import defpackage.hr1;
import defpackage.jw4;
import defpackage.k77;
import defpackage.kw4;
import defpackage.m7c;
import defpackage.u2;
import defpackage.udd;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Metadata;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R/\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0011¨\u0006\u0019"}, d2 = {"Lone/me/sdk/lists/widgets/EmptyRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lf6c;", "adapter", "Ljue;", "setAdapter", "(Lf6c;)V", "Landroid/view/View;", "emptyView", "setEmptyView", "(Landroid/view/View;)V", "<set-?>", "Z1", "Lp0c;", "getMEmptyView", "()Landroid/view/View;", "setMEmptyView", "mEmptyView", "lists_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public class EmptyRecyclerView extends RecyclerView {
    public static final /* synthetic */ k77[] c2;
    public final u2 Z1;
    public h6c a2;
    public final LinkedHashSet b2;

    static {
        hc9 hc9Var = new hc9(EmptyRecyclerView.class, "mEmptyView", "getMEmptyView()Landroid/view/View;");
        m7c.a.getClass();
        c2 = new k77[]{hc9Var};
    }

    public EmptyRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Z1 = new kw4(this, 0);
        this.b2 = new LinkedHashSet();
    }

    public static void K0(f6c f6cVar, h6c h6cVar) {
        if (h6cVar == null) {
            return;
        }
        try {
            f6cVar.z(h6cVar);
        } catch (Exception e) {
            udd.S(f6cVar.getClass().getName(), "fail to unregister data observer", e);
        }
    }

    public static void L0(f6c f6cVar, h6c h6cVar) {
        if (h6cVar == null) {
            return;
        }
        try {
            f6cVar.B(h6cVar);
        } catch (Exception e) {
            udd.S(f6cVar.getClass().getName(), "fail to unregister data observer", e);
        }
    }

    private final View getMEmptyView() {
        k77 k77Var = c2[0];
        return (View) this.Z1.b;
    }

    private final void setMEmptyView(View view) {
        this.Z1.o1(this, c2[0], view);
    }

    public final void F0() {
        if (getMEmptyView() == null || getAdapter() == null) {
            return;
        }
        f6c adapter = getAdapter();
        boolean z = adapter != null && adapter.j() == 0;
        View mEmptyView = getMEmptyView();
        if (mEmptyView != null) {
            mEmptyView.setVisibility(z ? 0 : 8);
        }
        setVisibility(z ? 8 : 0);
    }

    public void G0(f6c f6cVar) {
    }

    public void H0(f6c f6cVar) {
    }

    public void I0() {
    }

    public void J0() {
    }

    public final void M0(f6c f6cVar, boolean z) {
        f6c adapter = getAdapter();
        if (adapter != null) {
            L0(adapter, this.a2);
        }
        J0();
        f6c f6cVarN0 = N0(f6cVar);
        setLayoutFrozen(false);
        y0(f6cVarN0, true, z);
        k0(true);
        requestLayout();
        if (f6cVarN0 != null) {
            K0(f6cVarN0, this.a2);
        }
        H0(f6cVarN0);
    }

    public f6c N0(f6c f6cVar) {
        return f6cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void setAdapter(f6c adapter) {
        h6c h6cVar;
        f6c adapter2 = getAdapter();
        if (adapter2 != null && (h6cVar = this.a2) != null) {
            L0(adapter2, h6cVar);
            this.a2 = null;
        }
        f6c f6cVarN0 = N0(adapter);
        I0();
        super.setAdapter(f6cVarN0);
        if (f6cVarN0 != null && getMEmptyView() != null) {
            jw4 jw4Var = new jw4(0, this);
            this.a2 = jw4Var;
            K0(f6cVarN0, jw4Var);
        }
        G0(f6cVarN0);
        F0();
    }

    public final void setEmptyView(View emptyView) {
        if (hhd.f(emptyView, getMEmptyView())) {
            return;
        }
        View mEmptyView = getMEmptyView();
        if (mEmptyView != null) {
            mEmptyView.setVisibility(8);
        }
        setMEmptyView(emptyView);
        F0();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        Iterator it = this.b2.iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
    }

    public EmptyRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Z1 = new kw4(this, 1);
        this.b2 = new LinkedHashSet();
    }
}
