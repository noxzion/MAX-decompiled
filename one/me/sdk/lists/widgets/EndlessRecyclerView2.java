package one.me.sdk.lists.widgets;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.a;
import defpackage.cc3;
import defpackage.ez3;
import defpackage.f6c;
import defpackage.ny4;
import defpackage.o7c;
import defpackage.oy4;
import defpackage.py4;
import defpackage.r6c;
import defpackage.ry4;
import defpackage.sy4;
import defpackage.t97;
import defpackage.udd;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u00070J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010 \u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\u0011R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\u0011\u0010/\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", "Lone/me/sdk/lists/widgets/EmptyRecyclerView;", "Lo7c;", "delegate", "Ljue;", "setRefreshingNextDelegate", "(Lo7c;)V", "Lpy4;", "setDelegate", "(Lpy4;)V", "Landroidx/recyclerview/widget/a;", "layout", "setLayoutManager", "(Landroidx/recyclerview/widget/a;)V", "", "value", "setRefreshingNext", "(Z)V", "setRefreshingPrev", "Lny4;", "pager", "setPager", "(Lny4;)V", "", "threshold", "setThreshold", "(I)V", "h2", "Z", "getIgnoreRefreshingFlagsForScrollEvent", "()Z", "setIgnoreRefreshingFlagsForScrollEvent", "ignoreRefreshingFlagsForScrollEvent", "", "k2", "Lt97;", "getFrameIntervalNanos", "()J", "frameIntervalNanos", "", "l2", "getTag", "()Ljava/lang/String;", "tag", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLinearLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "ry4", "lists_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class EndlessRecyclerView2 extends EmptyRecyclerView {
    public static final /* synthetic */ int m2 = 0;
    public ry4 d2;
    public int e2;
    public boolean f2;
    public boolean g2;

    /* renamed from: h2, reason: from kotlin metadata */
    public boolean ignoreRefreshingFlagsForScrollEvent;
    public py4 i2;
    public final sy4 j2;

    /* renamed from: k2, reason: from kotlin metadata */
    public final t97 frameIntervalNanos;

    /* renamed from: l2, reason: from kotlin metadata */
    public final t97 tag;

    public EndlessRecyclerView2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
    }

    private final long getFrameIntervalNanos() {
        return ((Number) this.frameIntervalNanos.getValue()).longValue();
    }

    private final String getTag() {
        return (String) this.tag.getValue();
    }

    @Override // one.me.sdk.lists.widgets.EmptyRecyclerView
    public final void G0(f6c f6cVar) {
        if (f6cVar != null) {
            EmptyRecyclerView.K0(f6cVar, this.j2);
        }
    }

    @Override // one.me.sdk.lists.widgets.EmptyRecyclerView
    public final void H0(f6c f6cVar) {
        if (f6cVar != null) {
            EmptyRecyclerView.K0(f6cVar, this.j2);
        }
    }

    @Override // one.me.sdk.lists.widgets.EmptyRecyclerView
    public final void I0() {
        f6c adapter = getAdapter();
        if (adapter != null) {
            EmptyRecyclerView.L0(adapter, this.j2);
        }
    }

    @Override // one.me.sdk.lists.widgets.EmptyRecyclerView
    public final void J0() {
        f6c adapter = getAdapter();
        if (adapter != null) {
            EmptyRecyclerView.L0(adapter, this.j2);
        }
    }

    public final boolean O0() {
        return getChildCount() != 0 && getChildAt(0).getTop() <= getTop() && getChildAt(getChildCount() - 1).getBottom() >= getBottom();
    }

    public final boolean getIgnoreRefreshingFlagsForScrollEvent() {
        return this.ignoreRefreshingFlagsForScrollEvent;
    }

    public final LinearLayoutManager getLinearLayoutManager() {
        return (LinearLayoutManager) getLayoutManager();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            super.onLayout(z, i, i2, i3, i4);
        } catch (Exception e) {
            udd.s("EndlessRecyclerView2", "onLayout", e);
        }
        ry4 ry4Var = this.d2;
        if (ry4Var != null) {
            ry4Var.b(this, 0, 0);
        }
    }

    public final void setDelegate(py4 delegate) {
        this.i2 = delegate;
    }

    public final void setIgnoreRefreshingFlagsForScrollEvent(boolean z) {
        this.ignoreRefreshingFlagsForScrollEvent = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(a layout) {
        if (!(layout instanceof LinearLayoutManager)) {
            throw new IllegalArgumentException("layout manager must be an instance of LinearLayoutManager or StaggeredGridLayoutManager");
        }
        super.setLayoutManager(layout);
    }

    public final void setPager(ny4 pager) {
        if (pager == null) {
            r6c r6cVar = this.d2;
            if (r6cVar != null) {
                s0(r6cVar);
                this.d2 = null;
                return;
            }
            return;
        }
        ry4 ry4Var = new ry4(this, pager);
        int i = this.e2;
        if (i > 0) {
            ry4Var.b = i;
        }
        m(ry4Var);
        this.d2 = ry4Var;
    }

    public final void setRefreshingNext(boolean value) {
        if (this.f2 == value) {
            return;
        }
        if (value) {
            py4 py4Var = this.i2;
            if (py4Var != null) {
                py4Var.d();
            }
        } else {
            py4 py4Var2 = this.i2;
            if (py4Var2 != null) {
                py4Var2.g();
            }
        }
        this.f2 = value;
    }

    public final void setRefreshingNextDelegate(o7c delegate) {
    }

    public final void setRefreshingPrev(boolean value) {
        if (this.g2 == value) {
            return;
        }
        this.g2 = value;
    }

    public final void setThreshold(int threshold) {
        this.e2 = threshold;
        ry4 ry4Var = this.d2;
        if (ry4Var == null || threshold <= 0) {
            return;
        }
        ry4Var.b = threshold;
    }

    public EndlessRecyclerView2(Context context, AttributeSet attributeSet, int i) {
        super(context, (i & 2) != 0 ? null : attributeSet, 0);
        this.e2 = 1;
        this.j2 = new sy4(this);
        this.frameIntervalNanos = ez3.O(3, new cc3(context, 4));
        this.tag = ez3.O(3, new oy4(this, 0));
    }
}
