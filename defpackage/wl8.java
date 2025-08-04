package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class wl8 extends FrameLayout implements i23 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public wl8(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // defpackage.i23
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // defpackage.i23
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
