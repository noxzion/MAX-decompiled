package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class eo extends vx3 {
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ WeakReference i;
    public final /* synthetic */ jo j;

    public eo(jo joVar, int i, int i2, WeakReference weakReference) {
        this.j = joVar;
        this.g = i;
        this.h = i2;
        this.i = weakReference;
    }

    @Override // defpackage.vx3
    public final void D(int i) {
    }

    @Override // defpackage.vx3
    public final void E(Typeface typeface) {
        int i = this.g;
        if (i != -1) {
            typeface = io.a(typeface, i, (this.h & 2) != 0);
        }
        jo joVar = this.j;
        if (joVar.m) {
            joVar.l = typeface;
            TextView textView = (TextView) this.i.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new fo(textView, typeface, joVar.j, 0));
                } else {
                    textView.setTypeface(typeface, joVar.j);
                }
            }
        }
    }
}
