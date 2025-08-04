package defpackage;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes2.dex */
public final class uzb implements View.OnLayoutChangeListener {
    public final /* synthetic */ vzb a;
    public final /* synthetic */ View b;
    public final /* synthetic */ long c;

    public uzb(vzb vzbVar, View view, long j) {
        this.a = vzbVar;
        this.b = view;
        this.c = j;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        View view2 = this.b;
        vzb vzbVar = this.a;
        Rect rectC = vzb.c(vzbVar, view2);
        if (rectC == null) {
            return;
        }
        vzbVar.b.d(this.c, rectC);
    }
}
