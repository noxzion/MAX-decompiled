package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class m27 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ o27 b;

    public m27(o27 o27Var) {
        this.b = o27Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        o27 o27Var;
        View viewN;
        if (!this.a || (viewN = (o27Var = this.b).n(motionEvent)) == null || o27Var.G0.T(viewN) == null) {
            return;
        }
        n27 n27Var = o27Var.B0;
        RecyclerView recyclerView = o27Var.G0;
        int i = n27Var.b;
        int i2 = n27Var.c;
        int i3 = (i2 << 16) | (i << 8) | i | i2;
        WeakHashMap weakHashMap = eaf.a;
        if ((n27.b(i3, recyclerView.getLayoutDirection()) & 16711680) != 0) {
            int pointerId = motionEvent.getPointerId(0);
            int i4 = o27Var.A0;
            if (pointerId == i4) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i4);
                float x = motionEvent.getX(iFindPointerIndex);
                float y = motionEvent.getY(iFindPointerIndex);
                o27Var.o = x;
                o27Var.X = y;
                o27Var.x0 = 0.0f;
                o27Var.w0 = 0.0f;
                o27Var.B0.getClass();
            }
        }
    }
}
