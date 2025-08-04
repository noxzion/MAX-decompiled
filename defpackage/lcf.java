package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes2.dex */
public final class lcf implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ s16 a;
    public final /* synthetic */ ViewTreeObserver b;
    public final /* synthetic */ View c;

    public lcf(s16 s16Var, ViewTreeObserver viewTreeObserver, ViewGroup viewGroup) {
        this.a = s16Var;
        this.b = viewTreeObserver;
        this.c = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (((Boolean) this.a.invoke()).booleanValue()) {
            mcf.a(this, this.b, (ViewGroup) this.c);
        }
    }
}
