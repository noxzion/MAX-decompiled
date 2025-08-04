package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.a;
import com.futuremind.recyclerviewfastscroll.FastScroller;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class ly4 extends r6c {
    public final /* synthetic */ int a;
    public int b;
    public final Object c;
    public final Object d;

    public ly4(ty4 ty4Var, ny4 ny4Var) {
        this.a = 0;
        this.d = ty4Var;
        this.c = ny4Var;
        this.b = 1;
    }

    @Override // defpackage.r6c
    public void a(RecyclerView recyclerView, int i) {
        switch (this.a) {
            case 1:
                FastScroller fastScroller = (FastScroller) this.c;
                if (i == 0 && this.b != 0) {
                    mpc viewProvider = fastScroller.getViewProvider();
                    viewProvider.getClass();
                    if (viewProvider.a() != null) {
                        viewProvider.a().getClass();
                    }
                } else if (i != 0 && this.b == 0) {
                    mpc viewProvider2 = fastScroller.getViewProvider();
                    viewProvider2.getClass();
                    if (viewProvider2.a() != null) {
                        viewProvider2.a().getClass();
                    }
                }
                this.b = i;
                break;
        }
    }

    @Override // defpackage.r6c
    public final void b(RecyclerView recyclerView, final int i, final int i2) {
        switch (this.a) {
            case 0:
                final ty4 ty4Var = (ty4) this.d;
                ty4Var.post(new Runnable() { // from class: ky4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int iY0;
                        ly4 ly4Var = this;
                        ny4 ny4Var = (ny4) ly4Var.c;
                        if (i != 0 || i2 != 0) {
                            ny4Var.getClass();
                        }
                        ty4 ty4Var2 = ty4Var;
                        a layoutManager = ty4Var2.getLayoutManager();
                        int iW0 = 0;
                        if (layoutManager instanceof StaggeredGridLayoutManager) {
                            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                            int i3 = staggeredGridLayoutManager.p;
                            int[] iArr = new int[i3];
                            for (int i4 = 0; i4 < staggeredGridLayoutManager.p; i4++) {
                                lod lodVar = staggeredGridLayoutManager.q[i4];
                                boolean z = ((StaggeredGridLayoutManager) lodVar.f).w;
                                ArrayList arrayList = (ArrayList) lodVar.e;
                                iArr[i4] = z ? lodVar.g(0, arrayList.size(), true, false) : lodVar.g(arrayList.size() - 1, -1, true, false);
                            }
                            iY0 = iArr[i3 - 1];
                        } else {
                            iY0 = layoutManager instanceof LinearLayoutManager ? ((LinearLayoutManager) layoutManager).Y0() : 0;
                        }
                        f6c adapter = ty4Var2.getAdapter();
                        if (adapter != null) {
                            if (adapter.j() - iY0 <= ly4Var.b && ((ty4Var2.getIgnoreRefreshingFlagsForScrollEvent() || !ty4Var2.h2) && ny4Var.m())) {
                                if (ty4Var2.k2 != null) {
                                    ty4Var2.getRefreshingNextDelegate();
                                    ty4Var2.setRefreshingNext(true);
                                }
                                ny4Var.l();
                            }
                            a layoutManager2 = ty4Var2.getLayoutManager();
                            if (layoutManager2 instanceof StaggeredGridLayoutManager) {
                                StaggeredGridLayoutManager staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) layoutManager2;
                                int i5 = staggeredGridLayoutManager2.p;
                                int[] iArr2 = new int[i5];
                                for (int i6 = 0; i6 < staggeredGridLayoutManager2.p; i6++) {
                                    lod lodVar2 = staggeredGridLayoutManager2.q[i6];
                                    boolean z2 = ((StaggeredGridLayoutManager) lodVar2.f).w;
                                    ArrayList arrayList2 = (ArrayList) lodVar2.e;
                                    iArr2[i6] = z2 ? lodVar2.g(arrayList2.size() - 1, -1, true, false) : lodVar2.g(0, arrayList2.size(), true, false);
                                }
                                iW0 = iArr2[i5 - 1];
                            } else if (layoutManager2 instanceof LinearLayoutManager) {
                                iW0 = ((LinearLayoutManager) layoutManager2).W0();
                            }
                            if (iW0 < 0 || iW0 > ly4Var.b) {
                                return;
                            }
                            if ((ty4Var2.getIgnoreRefreshingFlagsForScrollEvent() || !ty4Var2.i2) && ny4Var.c()) {
                                if (ty4Var2.k2 != null) {
                                    ty4Var2.setRefreshingPrev(true);
                                }
                                ny4Var.i();
                            }
                        }
                    }
                });
                break;
            default:
                FastScroller fastScroller = (FastScroller) this.c;
                if (fastScroller.o != null && !fastScroller.D0 && fastScroller.b.getChildCount() > 0) {
                    c(recyclerView);
                    break;
                }
                break;
        }
    }

    public void c(RecyclerView recyclerView) {
        int iComputeHorizontalScrollOffset;
        int iComputeHorizontalScrollExtent;
        int iComputeHorizontalScrollRange;
        FastScroller fastScroller = (FastScroller) this.c;
        if (fastScroller.c()) {
            iComputeHorizontalScrollOffset = recyclerView.computeVerticalScrollOffset();
            iComputeHorizontalScrollExtent = recyclerView.computeVerticalScrollExtent();
            iComputeHorizontalScrollRange = recyclerView.computeVerticalScrollRange();
        } else {
            iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            iComputeHorizontalScrollExtent = recyclerView.computeHorizontalScrollExtent();
            iComputeHorizontalScrollRange = recyclerView.computeHorizontalScrollRange();
        }
        fastScroller.setScrollerPosition(iComputeHorizontalScrollOffset / (iComputeHorizontalScrollRange - iComputeHorizontalScrollExtent));
        Iterator it = ((ArrayList) this.d).iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
    }

    public ly4(FastScroller fastScroller) {
        this.a = 1;
        this.d = new ArrayList();
        this.b = 0;
        this.c = fastScroller;
    }
}
