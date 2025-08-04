package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* loaded from: classes.dex */
public final class urf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ View X;
    public final /* synthetic */ asf a;
    public final /* synthetic */ nsf b;
    public final /* synthetic */ nsf c;
    public final /* synthetic */ int o;

    public urf(asf asfVar, nsf nsfVar, nsf nsfVar2, int i, View view) {
        this.a = asfVar;
        this.b = nsfVar;
        this.c = nsfVar2;
        this.o = i;
        this.X = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        asf asfVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        asf asfVar2 = this.a;
        asfVar2.a.d(animatedFraction);
        float fB = asfVar2.a.b();
        PathInterpolator pathInterpolator = wrf.e;
        int i = Build.VERSION.SDK_INT;
        nsf nsfVar = this.b;
        esf dsfVar = i >= 30 ? new dsf(nsfVar) : new csf(nsfVar);
        int i2 = 1;
        while (i2 <= 256) {
            if ((this.o & i2) == 0) {
                dsfVar.c(i2, nsfVar.a.f(i2));
                f = fB;
                asfVar = asfVar2;
            } else {
                qy6 qy6VarF = nsfVar.a.f(i2);
                qy6 qy6VarF2 = this.c.a.f(i2);
                int i3 = (int) (((qy6VarF.a - qy6VarF2.a) * r10) + 0.5d);
                int i4 = (int) (((qy6VarF.b - qy6VarF2.b) * r10) + 0.5d);
                f = fB;
                int i5 = (int) (((qy6VarF.c - qy6VarF2.c) * r10) + 0.5d);
                float f2 = (qy6VarF.d - qy6VarF2.d) * (1.0f - fB);
                asfVar = asfVar2;
                int i6 = (int) (f2 + 0.5d);
                int iMax = Math.max(0, qy6VarF.a - i3);
                int iMax2 = Math.max(0, qy6VarF.b - i4);
                int iMax3 = Math.max(0, qy6VarF.c - i5);
                int iMax4 = Math.max(0, qy6VarF.d - i6);
                if (iMax != i3 || iMax2 != i4 || iMax3 != i5 || iMax4 != i6) {
                    qy6VarF = qy6.b(iMax, iMax2, iMax3, iMax4);
                }
                dsfVar.c(i2, qy6VarF);
            }
            i2 <<= 1;
            fB = f;
            asfVar2 = asfVar;
        }
        wrf.g(this.X, dsfVar.b(), Collections.singletonList(asfVar2));
    }
}
