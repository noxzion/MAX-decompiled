package defpackage;

import android.view.ViewParent;
import androidx.fragment.app.a;
import androidx.fragment.app.c;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class mu7 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public final Object f;

    public mu7(t97 t97Var, t97 t97Var2, rw6 rw6Var, t97 t97Var3, long j) {
        this.a = j;
        this.b = mu7.class.getName();
        this.c = t97Var;
        this.d = t97Var2;
        this.e = rw6Var;
        this.f = t97Var3;
    }

    public static ViewPager2 a(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return (ViewPager2) parent;
        }
        throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
    }

    public void b(boolean z) {
        int currentItem;
        a aVar;
        o88 o88Var = (o88) this.f;
        if (!o88Var.X.Q() && ((ViewPager2) this.e).getScrollState() == 0) {
            uq7 uq7Var = o88Var.Y;
            if (uq7Var.h() == 0) {
                return;
            }
            List list = o88Var.B0;
            if (list.size() != 0 && (currentItem = ((ViewPager2) this.e).getCurrentItem()) < list.size()) {
                long j = currentItem;
                if ((j != this.a || z) && (aVar = (a) uq7Var.c(j)) != null && aVar.p0()) {
                    this.a = j;
                    c cVar = o88Var.X;
                    cVar.getClass();
                    hd0 hd0Var = new hd0(cVar);
                    ArrayList arrayList = new ArrayList();
                    a aVar2 = null;
                    for (int i = 0; i < uq7Var.h(); i++) {
                        long jE = uq7Var.e(i);
                        a aVar3 = (a) uq7Var.i(i);
                        if (aVar3.p0()) {
                            if (jE != this.a) {
                                hd0Var.i(aVar3, ob7.o);
                                gvf gvfVar = o88Var.y0;
                                gvfVar.getClass();
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it = ((CopyOnWriteArrayList) gvfVar.b).iterator();
                                if (it.hasNext()) {
                                    hr1.r(it.next());
                                    throw null;
                                }
                                arrayList.add(arrayList2);
                            } else {
                                aVar2 = aVar3;
                            }
                            aVar3.a1(jE == this.a);
                        }
                    }
                    if (aVar2 != null) {
                        hd0Var.i(aVar2, ob7.X);
                        gvf gvfVar2 = o88Var.y0;
                        gvfVar2.getClass();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = ((CopyOnWriteArrayList) gvfVar2.b).iterator();
                        if (it2.hasNext()) {
                            hr1.r(it2.next());
                            throw null;
                        }
                        arrayList.add(arrayList3);
                    }
                    if (hd0Var.a.isEmpty()) {
                        return;
                    }
                    hd0Var.e();
                    Collections.reverse(arrayList);
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        List list2 = (List) it3.next();
                        o88Var.y0.getClass();
                        gvf.e(list2);
                    }
                }
            }
        }
    }

    public mu7(o88 o88Var) {
        this.f = o88Var;
        this.a = -1L;
    }
}
