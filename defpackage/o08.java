package defpackage;

import android.animation.ValueAnimator;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.MediaBarWidget;

/* loaded from: classes.dex */
public final class o08 extends l5e implements i26 {
    public /* synthetic */ boolean X;
    public final /* synthetic */ MediaBarWidget Y;
    public final /* synthetic */ z0b Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o08(MediaBarWidget mediaBarWidget, z0b z0bVar, Continuation continuation) {
        super(2, continuation);
        this.Y = mediaBarWidget;
        this.Z = z0bVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((o08) n(bool, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        o08 o08Var = new o08(this.Y, this.Z, continuation);
        o08Var.X = ((Boolean) obj).booleanValue();
        return o08Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean z = this.X;
        k77[] k77VarArr = MediaBarWidget.h1;
        final MediaBarWidget mediaBarWidget = this.Y;
        Object value = mediaBarWidget.A0().E0.a.getValue();
        p3b p3bVar = p3b.b;
        jue jueVar = jue.a;
        if (value == p3bVar) {
            return jueVar;
        }
        if (this.Z.getScrollState() == x0b.b && mediaBarWidget.w0().w0 == null) {
            mediaBarWidget.w0().k();
        }
        ValueAnimator valueAnimator = mediaBarWidget.R0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final int alpha = mediaBarWidget.Q0.getAlpha();
        final int i = z ? (km4.y0.r(mediaBarWidget.s0()).b().d >> 24) & 255 : 0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: k08
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                MediaBarWidget mediaBarWidget2 = mediaBarWidget;
                Integer numEvaluate = mediaBarWidget2.Y.evaluate(valueAnimator2.getAnimatedFraction(), Integer.valueOf(alpha), Integer.valueOf(i));
                mediaBarWidget2.Q0.setAlpha(numEvaluate.intValue());
                mediaBarWidget2.G0.setAlpha(numEvaluate.intValue());
            }
        });
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.start();
        mediaBarWidget.R0 = valueAnimatorOfFloat;
        return jueVar;
    }
}
