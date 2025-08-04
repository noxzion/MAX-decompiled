package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import one.me.sdk.lists.widgets.EmptyRecyclerView;

/* loaded from: classes2.dex */
public class ty4 extends EmptyRecyclerView {
    public final LinkedHashSet d2;
    public final LinkedHashSet e2;
    public ly4 f2;
    public jy4 g2;
    public boolean h2;
    public boolean i2;
    public int j2;
    public Integer k2;
    public rf3 l2;
    public boolean m2;

    public ty4(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.d2 = new LinkedHashSet();
        this.e2 = new LinkedHashSet();
        this.j2 = 1;
        super.setOnScrollListener(new my4(0, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRefreshingNext$lambda$3(ty4 ty4Var) {
        jy4 jy4Var = ty4Var.g2;
        if (jy4Var == null) {
            return;
        }
        if (!ty4Var.h2) {
            jy4Var.m();
        } else {
            jy4Var.a.e(jy4Var.j() - 1, 1);
        }
    }

    @Override // one.me.sdk.lists.widgets.EmptyRecyclerView
    public final void G0(f6c f6cVar) {
        this.g2 = f6cVar instanceof jy4 ? (jy4) f6cVar : null;
        F0();
    }

    @Override // one.me.sdk.lists.widgets.EmptyRecyclerView
    public final f6c N0(f6c f6cVar) {
        if (f6cVar instanceof jy4) {
            return f6cVar;
        }
        if (f6cVar != null) {
            return new jy4(this, f6cVar);
        }
        return null;
    }

    public final void P0(int i) {
        if (Z()) {
            if (i > 5) {
                return;
            }
            post(new n30(i, 9, this));
        } else {
            if (this.i2) {
                jy4 jy4Var = this.g2;
                if (jy4Var != null) {
                    jy4Var.a.e(0, 1);
                    return;
                }
                return;
            }
            jy4 jy4Var2 = this.g2;
            if (jy4Var2 != null) {
                jy4Var2.a.f(0, 1);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public f6c getAdapter() {
        return this.g2;
    }

    public final boolean getIgnoreRefreshingFlagsForScrollEvent() {
        return this.m2;
    }

    public final LinearLayoutManager getLinearLayoutManager() {
        a layoutManager = super.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return (LinearLayoutManager) layoutManager;
        }
        return null;
    }

    public final o7c getRefreshingNextDelegate() {
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void h0() {
        Iterator it = this.e2.iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void m(r6c r6cVar) {
        this.d2.add(r6cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            super.onLayout(z, i, i2, i3, i4);
        } catch (Exception e) {
            udd.s("EndlessRecyclerView", "onLayout", e);
        }
        ly4 ly4Var = this.f2;
        if (ly4Var != null) {
            ly4Var.b(this, 0, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void s0(r6c r6cVar) {
        this.d2.remove(r6cVar);
    }

    public final void setIgnoreRefreshingFlagsForScrollEvent(boolean z) {
        this.m2 = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(a aVar) {
        if (!(aVar instanceof LinearLayoutManager) && !(aVar instanceof StaggeredGridLayoutManager)) {
            throw new IllegalArgumentException("layout manager must be an instance of LinearLayoutManager or StaggeredGridLayoutManager");
        }
        super.setLayoutManager(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setOnScrollListener(r6c r6cVar) {
        throw new UnsupportedOperationException("use addOnScrollListener(OnScrollListener) and removeOnScrollListener(OnScrollListener) instead");
    }

    public final void setPager(ny4 ny4Var) {
        if (ny4Var == null) {
            r6c r6cVar = this.f2;
            if (r6cVar != null) {
                s0(r6cVar);
                this.f2 = null;
                return;
            }
            return;
        }
        ly4 ly4Var = new ly4(this, ny4Var);
        int i = this.j2;
        if (i <= 0) {
            throw new IllegalArgumentException(wn6.h(i, "illegal threshold: ").toString());
        }
        ly4Var.b = i;
        m(ly4Var);
        this.f2 = ly4Var;
    }

    public final void setProgressView(int i) {
        this.k2 = Integer.valueOf(i);
        this.l2 = null;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setRefreshingNext(boolean z) {
        if (this.h2 == z) {
            return;
        }
        if (z && this.k2 == null) {
            z = false;
        }
        this.h2 = z;
        z3d.L(this, new oc4(13, this));
    }

    public final void setRefreshingNextDelegate(o7c o7cVar) {
    }

    public final void setRefreshingPrev(boolean z) {
        if (this.i2 == z) {
            return;
        }
        if (z && this.k2 == null) {
            this.i2 = false;
        } else {
            this.i2 = z;
        }
        P0(0);
    }

    public final void setThreshold(int i) {
        this.j2 = i;
        ly4 ly4Var = this.f2;
        if (ly4Var != null) {
            if (i <= 0) {
                throw new IllegalArgumentException(wn6.h(i, "illegal threshold: ").toString());
            }
            ly4Var.b = i;
        }
    }
}
