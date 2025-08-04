package defpackage;

import android.view.MotionEvent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.Set;

/* loaded from: classes2.dex */
public final class hne extends FrameLayout {
    public gne a;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                af9 af9Var = (af9) this.a;
                if (af9Var.H0.getVisibility() == 0) {
                    ViewPropertyAnimator viewPropertyAnimatorTranslationY = af9Var.G0.animate().translationY(-af9Var.Q0.n);
                    tg tgVar = af9Var.z0;
                    viewPropertyAnimatorTranslationY.setInterpolator(tgVar.a.p()).setDuration(tgVar.a.b());
                }
                af9Var.o(new ai0(8));
            } else if (action == 1) {
                af9 af9Var2 = (af9) this.a;
                if (af9Var2.H0.getVisibility() == 0) {
                    ViewPropertyAnimator viewPropertyAnimatorTranslationY2 = af9Var2.G0.animate().translationY(0.0f);
                    tg tgVar2 = af9Var2.z0;
                    viewPropertyAnimatorTranslationY2.setInterpolator(tgVar2.a.p()).setDuration(tgVar2.a.b());
                }
                af9Var2.o(new ai0(0));
            } else if (action == 2) {
                for (be9 be9Var : (Set) ((af9) this.a).a) {
                    be9Var.J0 = false;
                    zu7 zu7VarA = be9Var.I0.a();
                    zu7VarA.a = dm7.Z;
                    be9Var.I0 = zu7VarA.a();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setListener(gne gneVar) {
        this.a = gneVar;
    }
}
