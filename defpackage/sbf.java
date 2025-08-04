package defpackage;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class sbf implements v4, pd4 {
    public final /* synthetic */ Object a;

    public /* synthetic */ sbf(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.v4
    public boolean d(View view) {
        int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
        ViewPager2 viewPager2 = (ViewPager2) ((j8e) this.a).o;
        if (viewPager2.J0) {
            viewPager2.f(currentItem, true);
        }
        return true;
    }

    @Override // defpackage.pd4
    public Map getRemoteVideoRenderers(ge1 ge1Var) {
        pd4 pd4Var = ((gx0) this.a).z1;
        return pd4Var != null ? pd4Var.getRemoteVideoRenderers(ge1Var) : Collections.emptyMap();
    }

    @Override // defpackage.pd4
    public boolean isEnabled() {
        return ((gx0) this.a).z1 != null;
    }
}
