package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public final /* synthetic */ class lc2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ mc2 c;

    public /* synthetic */ lc2(mc2 mc2Var, ImageView imageView, int i) {
        this.a = i;
        this.c = mc2Var;
        this.b = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                mc2 mc2Var = this.c;
                mc2Var.K0 = true;
                int i = l9a.d;
                s59 s59Var = km4.y0;
                ImageView imageView = this.b;
                yn6 icon = s59Var.r(imageView).getIcon();
                Drawable drawableB = gq3.b(imageView.getContext(), i);
                js.D(drawableB, icon.f);
                imageView.setImageDrawable(drawableB);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setVisibility(0);
                mc2Var.w();
                break;
            case 1:
                ImageView imageView2 = this.b;
                imageView2.animate().alpha(0.0f).setDuration(500L).withEndAction(new lc2(this.c, imageView2, 2));
                break;
            default:
                mc2 mc2Var2 = this.c;
                mc2Var2.K0 = false;
                ImageView imageView3 = this.b;
                imageView3.setImageDrawable(null);
                imageView3.setVisibility(4);
                mc2Var2.w();
                break;
        }
    }

    public /* synthetic */ lc2(ImageView imageView, mc2 mc2Var) {
        this.a = 1;
        this.b = imageView;
        this.c = mc2Var;
    }
}
