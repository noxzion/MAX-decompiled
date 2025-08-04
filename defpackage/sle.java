package defpackage;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class sle extends ViewGroup.MarginLayoutParams {
    public int a;
    public int b;

    public sle(int i) {
        super(i, -2);
        this.b = 0;
        this.a = 8388627;
    }

    public sle(sle sleVar) {
        super((ViewGroup.MarginLayoutParams) sleVar);
        this.a = 0;
        this.a = sleVar.a;
    }

    public sle(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }
}
