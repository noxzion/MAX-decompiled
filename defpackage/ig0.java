package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import androidx.viewpager2.widget.ViewPager2;
import java.util.List;

/* loaded from: classes.dex */
public final class ig0 extends chd {
    public final gg0 J0;
    public final tn3 K0;

    public ig0(Context context, sn3 sn3Var) {
        gg0 gg0Var = (gg0) zf0.a.getAccessor().c(gg0.class);
        ViewPager2 viewPager2 = new ViewPager2(context);
        swb.r(viewPager2);
        super(viewPager2);
        this.J0 = gg0Var;
        tn3 tn3Var = new tn3(sn3Var);
        this.K0 = tn3Var;
        viewPager2.setId(nz9.a);
        viewPager2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        viewPager2.setAdapter(tn3Var);
        viewPager2.setOrientation(0);
        viewPager2.setOffscreenPageLimit(2);
        viewPager2.setClipToPadding(false);
        viewPager2.setClipChildren(false);
        viewPager2.setPageTransformer(new j9(viewPager2, 2, this));
        viewPager2.b(new hg0(0, this));
    }

    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(yf0 yf0Var) {
        b bVar = new b(13, this);
        List list = yf0Var.b;
        this.K0.F(list, bVar);
        ViewPager2 viewPager2 = (ViewPager2) this.a;
        viewPager2.setUserInputEnabled(list.size() > 1);
        if (list.size() == 1 && ((un3) list.get(0)).a == 1) {
            viewPager2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        } else {
            viewPager2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        }
    }
}
