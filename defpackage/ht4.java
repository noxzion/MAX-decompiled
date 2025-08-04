package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import kotlin.coroutines.Continuation;
import one.me.rlottie.RLottieDrawable;

/* loaded from: classes.dex */
public final class ht4 extends chd implements bu4 {
    public static final /* synthetic */ int L0 = 0;
    public ku4 J0;
    public final gi K0;

    public ht4(Context context, u5g u5gVar) {
        ImageView imageView = new ImageView(context);
        super(imageView);
        this.K0 = new gi(1, this);
        int iX = a24.X(32 * dh4.c().getDisplayMetrics().density);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(iX, iX));
        me4.o(2, dh4.c().getDisplayMetrics().density, imageView);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setOnClickListener(new ub(this, 26, u5gVar));
        urd.B(new pf0(this, (Continuation) null, 5), imageView);
        imageView.addOnAttachStateChangeListener(new ck(4, this));
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        if (pg7Var instanceof ku4) {
            ku4 ku4Var = (ku4) pg7Var;
            this.J0 = ku4Var;
            if (ku4Var.Y == 0) {
                F(true);
            }
            View view = this.a;
            ((ImageView) view).setImageDrawable(ku4Var.X);
            Drawable drawable = ((ImageView) view).getDrawable();
            zj zjVar = drawable instanceof zj ? (zj) drawable : null;
            if (zjVar != null) {
                Drawable drawableB = zjVar.b();
                RLottieDrawable rLottieDrawable = zjVar.B0;
                if (drawableB == rLottieDrawable && rLottieDrawable != null) {
                    rLottieDrawable.addParentView(this.K0);
                }
                zjVar.start();
            }
        }
    }

    public final void F(boolean z) {
        Drawable drawable = ((ImageView) this.a).getDrawable();
        zj zjVar = drawable instanceof zj ? (zj) drawable : null;
        if (zjVar != null) {
            RLottieDrawable rLottieDrawable = zjVar.B0;
            if (rLottieDrawable != null) {
                rLottieDrawable.removeParentView(this.K0);
            }
            RLottieDrawable rLottieDrawable2 = zjVar.B0;
            if (rLottieDrawable2 == null || !rLottieDrawable2.hasParentViews() || z) {
                zjVar.stop();
            }
        }
    }

    @Override // defpackage.bu4
    public final void b() {
        Drawable drawable;
        ku4 ku4Var = this.J0;
        if (ku4Var == null || (drawable = ku4Var.X) == null) {
            return;
        }
        ((ImageView) this.a).invalidateDrawable(drawable);
    }
}
