package defpackage;

import androidx.appcompat.widget.ActionBarContextView;

/* loaded from: classes.dex */
public final class w implements bcf {
    public int a;
    public boolean b;
    public Object c;

    @Override // defpackage.bcf
    public void a() {
        this.b = true;
    }

    @Override // defpackage.bcf
    public void b() {
        super/*android.view.View*/.setVisibility(0);
        this.b = false;
    }

    @Override // defpackage.bcf
    public void c() {
        if (this.b) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.x0 = null;
        super/*android.view.View*/.setVisibility(this.a);
    }
}
