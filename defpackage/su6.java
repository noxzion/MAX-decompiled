package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final /* synthetic */ class su6 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ su6(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        byte b = 0;
        int i = 2;
        jue jueVar = jue.a;
        int i2 = this.b;
        switch (this.a) {
            case 0:
                Throwable th = (Throwable) obj;
                if (th != null) {
                    udd.s(bv6.I0, "prefetch " + i2 + " fetchVirtualAlbums() completed by error", th);
                }
                return jueVar;
            case 1:
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    udd.s(bv6.I0, "prefetch " + i2 + " fetchRealAlbums() completed by error", th2);
                }
                return jueVar;
            case 2:
                k77[] k77VarArr = OneMeButton.F0;
                return Boolean.valueOf(((View) obj).getId() != i2);
            default:
                hx6 hx6Var = (hx6) obj;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.addUpdateListener(new pkd(hx6Var, b == true ? 1 : 0));
                valueAnimatorOfFloat.addListener(new qg(i2, i, hx6Var));
                valueAnimatorOfFloat.start();
                return jueVar;
        }
    }

    public /* synthetic */ su6(vkd vkdVar, int i) {
        this.a = 3;
        this.b = i;
    }
}
