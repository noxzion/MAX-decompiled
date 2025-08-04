package defpackage;

import android.os.SystemClock;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class rbf implements v4, of3, c1g {
    public final Object a;

    public /* synthetic */ rbf(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        zwb zwbVar = (zwb) obj;
        pf8 pf8Var = (pf8) this.a;
        ((fje) ((eje) pf8Var.j)).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (Map.Entry entry : ((HashMap) pf8Var.d).entrySet()) {
            xrd xrdVar = (xrd) entry.getKey();
            uwf uwfVar = (uwf) entry.getValue();
            if ((uwfVar.b.toMillis(uwfVar.a) + uwfVar.c) - 10 < jElapsedRealtime) {
                uwfVar.c = jElapsedRealtime;
                xrdVar.a(zwbVar);
            }
        }
    }

    @Override // defpackage.v4
    public boolean d(View view) {
        int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
        ViewPager2 viewPager2 = (ViewPager2) ((j8e) this.a).o;
        if (viewPager2.J0) {
            viewPager2.f(currentItem, true);
        }
        return true;
    }

    @Override // defpackage.c1g
    public Object n() {
        y3g y3gVar = (y3g) ((c1g) this.a).n();
        if (y3gVar != null) {
            return y3gVar;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public rbf(i6g i6gVar, ih7 ih7Var) {
        this.a = i6gVar;
    }
}
