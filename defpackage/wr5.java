package defpackage;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class wr5 implements q6c {
    @Override // defpackage.q6c
    public final void a(MotionEvent motionEvent) {
    }

    @Override // defpackage.q6c
    public final boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 2) {
            return false;
        }
        recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }

    @Override // defpackage.q6c
    public final void e(boolean z) {
    }
}
