package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class yw6 extends FrameLayout implements iu0 {
    public final float a;
    public final float b;
    public long c;
    public vw6 o;
    public final ku0 w0;
    public xw6 x0;
    public final n14 y0;

    public yw6(Context context) {
        super(context, null);
        this.a = dh4.c().getDisplayMetrics().density * 16.0f;
        this.b = dh4.c().getDisplayMetrics().density * 6.0f;
        ku0 ku0Var = new ku0(getContext());
        this.w0 = ku0Var;
        this.y0 = new n14(300L);
        ku0Var.setClickListener(this);
        ku0Var.setId(a7a.L);
        addView(ku0Var, new ViewGroup.LayoutParams(-1, -1));
    }

    public final void setClickListener(xw6 xw6Var) {
        this.x0 = xw6Var;
    }
}
