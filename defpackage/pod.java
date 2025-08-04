package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class pod extends n7 implements nl8 {
    public m7 X;
    public WeakReference Y;
    public boolean Z;
    public Context c;
    public ActionBarContextView o;
    public pl8 w0;

    @Override // defpackage.n7
    public final void a() {
        if (this.Z) {
            return;
        }
        this.Z = true;
        this.X.i(this);
    }

    @Override // defpackage.n7
    public final View b() {
        WeakReference weakReference = this.Y;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.n7
    public final pl8 c() {
        return this.w0;
    }

    @Override // defpackage.nl8
    public final boolean d(pl8 pl8Var, MenuItem menuItem) {
        return this.X.h(this, menuItem);
    }

    @Override // defpackage.n7
    public final MenuInflater e() {
        return new a4e(this.o.getContext());
    }

    @Override // defpackage.n7
    public final CharSequence f() {
        return this.o.getSubtitle();
    }

    @Override // defpackage.n7
    public final CharSequence g() {
        return this.o.getTitle();
    }

    @Override // defpackage.n7
    public final void h() {
        this.X.n(this, this.w0);
    }

    @Override // defpackage.n7
    public final boolean i() {
        return this.o.K0;
    }

    @Override // defpackage.n7
    public final void j(View view) {
        this.o.setCustomView(view);
        this.Y = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.n7
    public final void k(int i) {
        l(this.c.getString(i));
    }

    @Override // defpackage.n7
    public final void l(CharSequence charSequence) {
        this.o.setSubtitle(charSequence);
    }

    @Override // defpackage.n7
    public final void m(int i) {
        n(this.c.getString(i));
    }

    @Override // defpackage.n7
    public final void n(CharSequence charSequence) {
        this.o.setTitle(charSequence);
    }

    @Override // defpackage.n7
    public final void o(boolean z) {
        this.a = z;
        this.o.setTitleOptional(z);
    }

    @Override // defpackage.nl8
    public final void r(pl8 pl8Var) {
        h();
        i7 i7Var = this.o.o;
        if (i7Var != null) {
            i7Var.l();
        }
    }
}
