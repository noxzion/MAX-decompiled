package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* loaded from: classes.dex */
public final class uv7 implements OnBackAnimationCallback {
    public final /* synthetic */ sv7 a;
    public final /* synthetic */ vv7 b;

    public uv7(vv7 vv7Var, sv7 sv7Var) {
        this.b = vv7Var;
        this.a = sv7Var;
    }

    public final void onBackCancelled() {
        if (this.b.a != null) {
            this.a.d();
        }
    }

    public final void onBackInvoked() {
        this.a.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        if (this.b.a != null) {
            this.a.b(new gd0(backEvent));
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        if (this.b.a != null) {
            this.a.c(new gd0(backEvent));
        }
    }
}
