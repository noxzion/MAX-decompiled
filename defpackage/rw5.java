package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* loaded from: classes.dex */
public final class rw5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ sw5 b;

    public /* synthetic */ rw5(sw5 sw5Var, int i) {
        this.a = i;
        this.b = sw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ViewParent parent = this.b.o.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                sw5 sw5Var = this.b;
                sw5Var.a();
                View view = sw5Var.o;
                if (view.isEnabled() && !view.isLongClickable() && sw5Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    sw5Var.Z = true;
                    break;
                }
                break;
        }
    }
}
