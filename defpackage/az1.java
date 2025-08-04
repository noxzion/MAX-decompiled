package defpackage;

import android.view.MotionEvent;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class az1 extends FrameLayout implements vr3 {
    public int a;

    @Override // defpackage.vr3
    public final void a(rr3 rr3Var, rr3 rr3Var2, boolean z) {
        this.a++;
    }

    @Override // defpackage.vr3
    public final void b(rr3 rr3Var, rr3 rr3Var2, boolean z) {
        this.a--;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.a > 0 || super.onInterceptTouchEvent(motionEvent);
    }
}
