package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import one.me.rlottie.RLottieDrawable;
import one.me.rlottie.RLottieImageView;
import one.me.rlottie.RLottieImageViewUtils;

/* loaded from: classes2.dex */
public final class dzb extends FrameLayout {
    public final String a;
    public int b;

    public dzb(Context context) {
        super(context, null, 0);
        this.a = dzb.class.getName();
        this.b = 3;
        setBackgroundColor(0);
        setClipChildren(false);
    }

    public static float c(int i, Rect rect) {
        return ((a24.X(20 * dh4.c().getDisplayMetrics().density) / 2) + me4.c(10, dh4.c().getDisplayMetrics().density, rect.left)) - (i / 2.0f);
    }

    private final dyc getLotties() {
        return myc.L(new es(8, this), x51.Z);
    }

    public final void a(long j, RLottieDrawable rLottieDrawable, Rect rect) {
        rg5 rg5Var = new rg5(myc.L(getLotties(), new je2(j, 5)));
        while (rg5Var.hasNext()) {
            RLottieImageView rLottieImageView = (RLottieImageView) rg5Var.next();
            rLottieImageView.stopAnimation();
            removeView(rLottieImageView);
        }
        int childCount = getChildCount();
        int i = this.b;
        String str = this.a;
        if (childCount >= i) {
            udd.T(str, "Reaction effect. Reached max count of lotties effects", new Object[0]);
            return;
        }
        int intrinsicWidth = rLottieDrawable.getIntrinsicWidth();
        int intrinsicHeight = rLottieDrawable.getIntrinsicHeight();
        RLottieImageView rLottieImageView2 = new RLottieImageView(getContext());
        RLottieImageViewUtils.setLottieDrawable(rLottieImageView2, rLottieDrawable);
        rLottieImageView2.playAnimation();
        hhd.P(xqb.tag_reaction_effects_view, rLottieImageView2, Long.valueOf(j));
        setLayoutDirection(0);
        rLottieImageView2.setLayoutParams(new FrameLayout.LayoutParams(intrinsicWidth, intrinsicHeight));
        rLottieImageView2.setX(c(intrinsicWidth, rect));
        rLottieImageView2.setY(rect.centerY() - (intrinsicHeight / 2.0f));
        addView(rLottieImageView2);
        bzb bzbVar = new bzb(this, rLottieImageView2);
        rLottieDrawable.addDrawableLoadListener(bzbVar);
        czb czbVar = new czb(this, rLottieImageView2);
        rLottieDrawable.addOnAllFramesRenderedListener(czbVar);
        if (rLottieImageView2.isAttachedToWindow()) {
            rLottieImageView2.addOnAttachStateChangeListener(new azb(rLottieImageView2, this, rLottieDrawable, bzbVar, czbVar));
            return;
        }
        udd.q(str, "onDetach");
        rLottieDrawable.removeDrawableLoadListener(bzbVar);
        rLottieDrawable.removeOnAllFramesRenderedListener(czbVar);
    }

    public final void b() {
        for (RLottieImageView rLottieImageView : getLotties()) {
            rLottieImageView.stopAnimation();
            removeView(rLottieImageView);
        }
    }

    public final void d(long j, Rect rect) {
        Object next;
        Iterator it = getLotties().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (hhd.f(hhd.E((RLottieImageView) next, xqb.tag_reaction_effects_view), Long.valueOf(j))) {
                    break;
                }
            }
        }
        RLottieImageView rLottieImageView = (RLottieImageView) next;
        if (rLottieImageView == null) {
            return;
        }
        if (!rLottieImageView.isPlaying()) {
            udd.q(this.a, "Reaction effect. Skip move");
            return;
        }
        rLottieImageView.setX(c(rLottieImageView.getDrawable().getIntrinsicWidth(), rect));
        rLottieImageView.setY(rect.centerY() - (r4.getIntrinsicHeight() / 2.0f));
    }

    public final int getLottieMaxCount() {
        return this.b;
    }

    public final void setLottieMaxCount(int i) {
        this.b = i;
    }

    public final void setScrollOffset(int i) {
        float f = i;
        u1 u1Var = new u1(4, this);
        while (u1Var.hasNext()) {
            View view = (View) u1Var.next();
            view.setTranslationY(view.getTranslationY() + f);
        }
    }
}
