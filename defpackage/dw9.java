package defpackage;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* loaded from: classes2.dex */
public class dw9 extends TextView {
    public ebf a;

    public dw9(Context context) {
        super(context, null, 0);
    }

    public final ebf getObserverSpanListener() {
        return this.a;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        ebf ebfVar;
        super.onWindowVisibilityChanged(i);
        if (i != 0) {
            if (i == 8 && (ebfVar = this.a) != null) {
                ebfVar.onViewDetachedFromWindow(this);
                return;
            }
            return;
        }
        ebf ebfVar2 = this.a;
        if (ebfVar2 != null) {
            ebfVar2.onViewAttachedToWindow(this);
        }
    }

    public final void setObserverSpanListener(ebf ebfVar) {
        this.a = ebfVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return (drawable instanceof Animatable) || super.verifyDrawable(drawable);
    }
}
