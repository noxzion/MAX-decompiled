package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import one.me.sdk.media.ffmpeg.AnimatedFileDrawable;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class bqf extends ImageView implements AnimatedFileDrawable.OnNextFrameRenderedListener, cr7 {
    public String a;
    public boolean b;
    public aqf c;
    public boolean o;
    public AnimatedFileDrawable w0;
    public final gi x0;

    public bqf(Context context) {
        super(context, null);
        this.x0 = new gi(4, this);
    }

    @Override // defpackage.cr7
    public final void a() {
        AnimatedFileDrawable animatedFileDrawable;
        this.o = true;
        if (!isAttachedToWindow() || (animatedFileDrawable = this.w0) == null) {
            return;
        }
        animatedFileDrawable.start();
    }

    @Override // defpackage.cr7
    public final void c() throws InterruptedException {
        AnimatedFileDrawable animatedFileDrawable;
        if (this.w0 != null) {
            this.o = false;
            if (isAttachedToWindow() && (animatedFileDrawable = this.w0) != null) {
                animatedFileDrawable.stop();
            }
        }
        AnimatedFileDrawable animatedFileDrawable2 = this.w0;
        if (animatedFileDrawable2 != null) {
            animatedFileDrawable2.recycle();
        }
        AnimatedFileDrawable animatedFileDrawable3 = this.w0;
        if (animatedFileDrawable3 != null) {
            animatedFileDrawable3.stop();
        }
        this.w0 = null;
        setImageDrawable(null);
        this.a = null;
    }

    @Override // defpackage.cr7
    public final void d() {
        AnimatedFileDrawable animatedFileDrawable;
        if (this.w0 == null) {
            return;
        }
        this.o = false;
        if (!isAttachedToWindow() || (animatedFileDrawable = this.w0) == null) {
            return;
        }
        animatedFileDrawable.stop();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        AnimatedFileDrawable animatedFileDrawable;
        super.onAttachedToWindow();
        AnimatedFileDrawable animatedFileDrawable2 = this.w0;
        if (animatedFileDrawable2 != null) {
            animatedFileDrawable2.setCallback(this);
        }
        AnimatedFileDrawable animatedFileDrawable3 = this.w0;
        if (animatedFileDrawable3 != null) {
            animatedFileDrawable3.addParent(this.x0);
        }
        if (!this.o || (animatedFileDrawable = this.w0) == null) {
            return;
        }
        animatedFileDrawable.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatedFileDrawable animatedFileDrawable = this.w0;
        if (animatedFileDrawable != null) {
            animatedFileDrawable.stop();
        }
        AnimatedFileDrawable animatedFileDrawable2 = this.w0;
        if (animatedFileDrawable2 != null) {
            animatedFileDrawable2.removeParent(this.x0);
        }
    }

    @Override // one.me.sdk.media.ffmpeg.AnimatedFileDrawable.OnNextFrameRenderedListener
    public final void onNextFrameRendered(AnimatedFileDrawable animatedFileDrawable) {
        if (this.b) {
            aqf aqfVar = this.c;
            if (aqfVar != null) {
                cqf cqfVar = (cqf) ((xle) aqfVar).b;
                ((OneMeDraweeView) cqfVar.a.b).setVisibility(8);
                if (cqfVar.c) {
                    cqfVar.o = true;
                }
            }
            this.b = false;
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (drawable instanceof AnimatedFileDrawable) {
            AnimatedFileDrawable animatedFileDrawable = (AnimatedFileDrawable) drawable;
            this.w0 = animatedFileDrawable;
            AnimatedFileDrawable animatedFileDrawable2 = drawable instanceof AnimatedFileDrawable ? animatedFileDrawable : null;
            gi giVar = this.x0;
            if (animatedFileDrawable2 != null) {
                animatedFileDrawable2.removeParent(giVar);
            }
            animatedFileDrawable.addParent(giVar);
            this.o = true;
        } else {
            this.o = false;
        }
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        this.w0 = null;
    }

    public final void setOnFirstFrameListener(aqf aqfVar) {
        this.c = aqfVar;
        this.b = true;
    }
}
