package defpackage;

import android.animation.ValueAnimator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class unc implements aq6 {
    public float a;
    public ValueAnimator b;
    public final /* synthetic */ vnc c;

    public unc(vnc vncVar) {
        this.c = vncVar;
    }

    @Override // defpackage.aq6
    public final void a(long j, cs1 cs1Var) {
        vnc vncVar = this.c;
        this.a = vncVar.getBrightness();
        vncVar.setBrightness(1.0f);
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Objects.requireNonNull(cs1Var);
        pzb pzbVar = new pzb(7, cs1Var);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(vncVar.getVisibilityRampUpAnimationDurationMillis());
        valueAnimatorOfFloat.addUpdateListener(new c00(15, vncVar));
        valueAnimatorOfFloat.addListener(new mf(7, pzbVar));
        valueAnimatorOfFloat.start();
        this.b = valueAnimatorOfFloat;
    }

    @Override // defpackage.aq6
    public final void clear() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b = null;
        }
        vnc vncVar = this.c;
        vncVar.setAlpha(0.0f);
        vncVar.setBrightness(this.a);
    }
}
