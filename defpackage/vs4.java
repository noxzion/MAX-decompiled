package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes.dex */
public final class vs4 extends j06 {
    public final /* synthetic */ int w0;

    public /* synthetic */ vs4(int i) {
        this.w0 = i;
    }

    @Override // defpackage.j06
    public final void g(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        float fSin;
        float fCos;
        switch (this.w0) {
            case 0:
                RectF rectFC = j06.c(tabLayout, view);
                RectF rectFC2 = j06.c(tabLayout, view2);
                if (rectFC.left < rectFC2.left) {
                    double d = (f * 3.141592653589793d) / 2.0d;
                    fSin = (float) (1.0d - Math.cos(d));
                    fCos = (float) Math.sin(d);
                } else {
                    double d2 = (f * 3.141592653589793d) / 2.0d;
                    fSin = (float) Math.sin(d2);
                    fCos = (float) (1.0d - Math.cos(d2));
                }
                drawable.setBounds(og.c((int) rectFC.left, fSin, (int) rectFC2.left), drawable.getBounds().top, og.c((int) rectFC.right, fCos, (int) rectFC2.right), drawable.getBounds().bottom);
                break;
            default:
                if (f >= 0.5f) {
                    view = view2;
                }
                RectF rectFC3 = j06.c(tabLayout, view);
                float fB = f < 0.5f ? og.b(1.0f, 0.0f, 0.0f, 0.5f, f) : og.b(0.0f, 1.0f, 0.5f, 1.0f, f);
                drawable.setBounds((int) rectFC3.left, drawable.getBounds().top, (int) rectFC3.right, drawable.getBounds().bottom);
                drawable.setAlpha((int) (fB * 255.0f));
                break;
        }
    }
}
