package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* loaded from: classes.dex */
public final class ax9 implements OnBackAnimationCallback {
    public final /* synthetic */ u16 a;
    public final /* synthetic */ u16 b;
    public final /* synthetic */ s16 c;
    public final /* synthetic */ s16 d;

    public ax9(u16 u16Var, u16 u16Var2, s16 s16Var, s16 s16Var2) {
        this.a = u16Var;
        this.b = u16Var2;
        this.c = s16Var;
        this.d = s16Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        this.b.invoke(new gd0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        this.a.invoke(new gd0(backEvent));
    }
}
