package defpackage;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.b;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public final class e7c implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;

    public /* synthetic */ e7c(int i) {
        this.a = i;
    }

    private final void a(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.a) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) view;
                yqd yqdVarS = gp0.s(recyclerView);
                if (yqdVarS != null) {
                    b recycledViewPool = recyclerView.getRecycledViewPool();
                    recyclerView.setRecycledViewPool(null);
                    f6c adapter = recyclerView.getAdapter();
                    f6c f6cVar = yqdVarS.a;
                    if (adapter != f6cVar) {
                        recyclerView.setAdapter(f6cVar);
                    }
                    recyclerView.setRecycledViewPool(recycledViewPool);
                    if (yqdVarS.b != -1) {
                        a layoutManager = recyclerView.getLayoutManager();
                        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                        if (linearLayoutManager != null) {
                            linearLayoutManager.n1(yqdVarS.b, yqdVarS.c);
                            break;
                        }
                    }
                }
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = eaf.a;
                r9f.c(view);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.a) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) view;
                yqd yqdVarS = gp0.s(recyclerView);
                if (yqdVarS != null) {
                    a layoutManager = recyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (linearLayoutManager != null) {
                        yqdVarS.b = linearLayoutManager.W0();
                        View childAt = recyclerView.getChildAt(0);
                        yqdVarS.c = childAt != null ? childAt.getTop() : 0;
                    }
                    b recycledViewPool = recyclerView.getRecycledViewPool();
                    recyclerView.setRecycledViewPool(null);
                    recyclerView.setAdapter(null);
                    recyclerView.setRecycledViewPool(recycledViewPool);
                    break;
                }
                break;
        }
    }
}
