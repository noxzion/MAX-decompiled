package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class srf extends n7 implements nl8 {
    public m7 X;
    public WeakReference Y;
    public final /* synthetic */ trf Z;
    public final Context c;
    public final pl8 o;

    public srf(trf trfVar, Context context, b2b b2bVar) {
        this.Z = trfVar;
        this.c = context;
        this.X = b2bVar;
        pl8 pl8Var = new pl8(context);
        pl8Var.A0 = 1;
        this.o = pl8Var;
        pl8Var.X = this;
    }

    @Override // defpackage.n7
    public final void a() {
        trf trfVar = this.Z;
        if (trfVar.n != this) {
            return;
        }
        if (trfVar.u) {
            trfVar.o = this;
            trfVar.p = this.X;
        } else {
            this.X.i(this);
        }
        this.X = null;
        trfVar.g0(false);
        ActionBarContextView actionBarContextView = trfVar.k;
        if (actionBarContextView.C0 == null) {
            actionBarContextView.e();
        }
        trfVar.h.setHideOnContentScrollEnabled(trfVar.z);
        trfVar.n = null;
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
        return this.o;
    }

    @Override // defpackage.nl8
    public final boolean d(pl8 pl8Var, MenuItem menuItem) {
        m7 m7Var = this.X;
        if (m7Var != null) {
            return m7Var.h(this, menuItem);
        }
        return false;
    }

    @Override // defpackage.n7
    public final MenuInflater e() {
        return new a4e(this.c);
    }

    @Override // defpackage.n7
    public final CharSequence f() {
        return this.Z.k.getSubtitle();
    }

    @Override // defpackage.n7
    public final CharSequence g() {
        return this.Z.k.getTitle();
    }

    @Override // defpackage.n7
    public final void h() {
        if (this.Z.n != this) {
            return;
        }
        pl8 pl8Var = this.o;
        pl8Var.w();
        try {
            this.X.n(this, pl8Var);
        } finally {
            pl8Var.v();
        }
    }

    @Override // defpackage.n7
    public final boolean i() {
        return this.Z.k.K0;
    }

    @Override // defpackage.n7
    public final void j(View view) {
        this.Z.k.setCustomView(view);
        this.Y = new WeakReference(view);
    }

    @Override // defpackage.n7
    public final void k(int i) {
        l(this.Z.f.getResources().getString(i));
    }

    @Override // defpackage.n7
    public final void l(CharSequence charSequence) {
        this.Z.k.setSubtitle(charSequence);
    }

    @Override // defpackage.n7
    public final void m(int i) {
        n(this.Z.f.getResources().getString(i));
    }

    @Override // defpackage.n7
    public final void n(CharSequence charSequence) {
        this.Z.k.setTitle(charSequence);
    }

    @Override // defpackage.n7
    public final void o(boolean z) {
        this.a = z;
        this.Z.k.setTitleOptional(z);
    }

    @Override // defpackage.nl8
    public final void r(pl8 pl8Var) {
        if (this.X == null) {
            return;
        }
        h();
        i7 i7Var = this.Z.k.o;
        if (i7Var != null) {
            i7Var.l();
        }
    }
}
