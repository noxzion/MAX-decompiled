package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import one.me.rlottie.RLottieDrawable;
import one.me.rlottie.RLottieFactory;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class vzb extends r6c {
    public final RecyclerView a;
    public final dzb b;
    public final s16 c;
    public final String d = vzb.class.getName();
    public final LinkedHashSet e = new LinkedHashSet();
    public final LinkedList f = new LinkedList();
    public boolean g;

    public vzb(EndlessRecyclerView2 endlessRecyclerView2, dzb dzbVar, qk8 qk8Var) {
        this.a = endlessRecyclerView2;
        this.b = dzbVar;
        this.c = qk8Var;
    }

    public static final Rect c(vzb vzbVar, View view) {
        View view2 = (View) vzbVar.c.invoke();
        if (view2 == null || view == null) {
            return null;
        }
        return mcf.c(view, view2);
    }

    public static final void d(vzb vzbVar, String str, long j, Rect rect) {
        String str2 = vzbVar.d;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str2, us8.i(j, "Play message "), null);
        }
        RLottieFactory rLottieFactory = RLottieFactory.INSTANCE;
        RLottieDrawable rLottieDrawableCreateByUrl$default = RLottieFactory.createByUrl$default(str, a24.X(mzb.b.getWidth() * dh4.c().getDisplayMetrics().density), a24.X(mzb.b.getHeight() * dh4.c().getDisplayMetrics().density), false, false, true, false, true, false, 72, null);
        rLottieDrawableCreateByUrl$default.setAutoRepeat(0);
        vzbVar.b.a(j, rLottieDrawableCreateByUrl$default, rect);
    }

    @Override // defpackage.r6c
    public final void b(RecyclerView recyclerView, int i, int i2) {
        this.b.setScrollOffset(-i2);
        if (!this.g) {
            g(false);
        } else {
            this.g = false;
            afa.a(recyclerView, new vp6(22, recyclerView, this));
        }
    }

    public final void e(long j, ryb rybVar, String str) {
        String str2 = this.d;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str2, "Add reaction effect, reaction:" + ((Object) rybVar) + ", " + j, null);
        }
        this.e.add(new szb(j, rybVar, str));
    }

    public final boolean f(int i) {
        RecyclerView recyclerView = this.a;
        LinearLayoutManager linearLayoutManagerQ = gp0.q(recyclerView);
        int iW0 = linearLayoutManagerQ != null ? linearLayoutManagerQ.W0() : -1;
        LinearLayoutManager linearLayoutManagerQ2 = gp0.q(recyclerView);
        return i == -1 || iW0 > i || i > (linearLayoutManagerQ2 != null ? linearLayoutManagerQ2.Y0() : -1);
    }

    public final void g(boolean z) {
        long jLongValue;
        b7c b7cVarN;
        Object next;
        LinkedList linkedList = this.f;
        Long l = (Long) linkedList.peek();
        if (l == null || (b7cVarN = this.a.N((jLongValue = l.longValue()))) == null) {
            return;
        }
        Iterator it = this.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((szb) next).a == jLongValue) {
                    break;
                }
            }
        }
        szb szbVar = (szb) next;
        if (szbVar == null) {
            linkedList.remove(l);
        } else {
            RecyclerView recyclerView = this.a;
            afa.a(recyclerView, new tzb(recyclerView, this, b7cVarN, jLongValue, szbVar, z));
        }
    }
}
