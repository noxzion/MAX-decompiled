package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class n6c extends ViewGroup.MarginLayoutParams {
    public b7c a;
    public final Rect b;
    public boolean c;
    public boolean o;

    public n6c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.o = false;
    }

    public n6c(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.o = false;
    }

    public n6c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.o = false;
    }

    public n6c(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.o = false;
    }

    public n6c(n6c n6cVar) {
        super((ViewGroup.LayoutParams) n6cVar);
        this.b = new Rect();
        this.c = true;
        this.o = false;
    }
}
