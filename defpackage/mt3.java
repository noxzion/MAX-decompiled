package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.futuremind.recyclerviewfastscroll.FastScroller;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class mt3 implements ViewGroup.OnHierarchyChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mt3(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = ((CoordinatorLayout) obj).H0;
                if (onHierarchyChangeListener != null) {
                    onHierarchyChangeListener.onChildViewAdded(view, view2);
                    break;
                }
                break;
            case 1:
                int i = FastScroller.F0;
                ((FastScroller) obj).b();
                break;
            default:
                o4a o4aVar = (o4a) obj;
                o4aVar.getClass();
                boolean z = view2 instanceof TextView;
                WeakHashMap weakHashMap = o4aVar.b;
                zqd zqdVar = o4aVar.a;
                if (!z) {
                    if (view2 instanceof rt5) {
                        weakHashMap.get(view2);
                        ((rt5) view2).a((yq4) zqdVar.getValue());
                        break;
                    }
                } else {
                    weakHashMap.put(view2, jue.a);
                    TextView textView = (TextView) view2;
                    yq4 yq4Var = (yq4) zqdVar.getValue();
                    Object tag = textView.getTag(m9a.a);
                    nge ngeVar = tag instanceof nge ? (nge) tag : null;
                    if (ngeVar != null) {
                        ngeVar.b(textView, yq4Var);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj;
                coordinatorLayout.o(2);
                ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = coordinatorLayout.H0;
                if (onHierarchyChangeListener != null) {
                    onHierarchyChangeListener.onChildViewRemoved(view, view2);
                    break;
                }
                break;
            case 1:
                int i = FastScroller.F0;
                ((FastScroller) obj).b();
                break;
            default:
                o4a o4aVar = (o4a) obj;
                o4aVar.getClass();
                if ((view2 instanceof TextView) || (view2 instanceof rt5)) {
                    o4aVar.b.remove(view2);
                    break;
                }
                break;
        }
    }
}
