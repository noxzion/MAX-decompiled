package defpackage;

import android.animation.ValueAnimator;
import android.view.ScaleGestureDetector;
import android.view.animation.AccelerateDecelerateInterpolator;
import one.me.chatscreen.videomsg.VideoMessageWidget;

/* loaded from: classes.dex */
public final class v6f implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ VideoMessageWidget a;

    public v6f(VideoMessageWidget videoMessageWidget) {
        this.a = videoMessageWidget;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        yh7 yh7VarR;
        yvf yvfVar;
        yh7 yh7VarR2;
        yvf yvfVar2;
        ValueAnimator valueAnimator;
        k77[] k77VarArr = VideoMessageWidget.y0;
        j5f j5fVarM0 = this.a.m0();
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        r6f r6fVar = (r6f) j5fVarM0;
        ValueAnimator valueAnimator2 = r6fVar.I0;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = r6fVar.I0) != null) {
            valueAnimator.cancel();
        }
        float f = 1;
        float fG = r6fVar.H0 * us8.g(scaleFactor, f, 2.0f, f);
        r6fVar.H0 = fG;
        fu1 fu1VarM = r6fVar.m();
        float fB = (fu1VarM == null || (yh7VarR2 = ((fcc) fu1VarM).b.r()) == null || (yvfVar2 = (yvf) yh7VarR2.d()) == null) ? 1.0f : yvfVar2.b();
        fu1 fu1VarM2 = r6fVar.m();
        float fI = gwf.i(fG, fB, (fu1VarM2 == null || (yh7VarR = ((fcc) fu1VarM2).b.r()) == null || (yvfVar = (yvf) yh7VarR.d()) == null) ? 10.0f : yvfVar.a());
        qb7 qb7Var = r6fVar.A0;
        ecc eccVar = qb7Var != null ? qb7Var.c.F0 : null;
        if (eccVar != null) {
            eccVar.d(fI);
        }
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        k77[] k77VarArr = VideoMessageWidget.y0;
        r6f r6fVar = (r6f) this.a.m0();
        ValueAnimator valueAnimator = r6fVar.I0;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(r6fVar.H0, 1.0f);
            valueAnimatorOfFloat.setDuration(150L);
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new c00(22, r6fVar));
            valueAnimatorOfFloat.addListener(new mf(9, r6fVar));
            r6fVar.I0 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }
}
