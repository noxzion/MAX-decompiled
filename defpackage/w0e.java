package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public final class w0e extends pl8 implements SubMenu {
    public final pl8 O0;
    public final ul8 P0;

    public w0e(Context context, pl8 pl8Var, ul8 ul8Var) {
        super(context);
        this.O0 = pl8Var;
        this.P0 = ul8Var;
    }

    @Override // defpackage.pl8
    public final boolean d(ul8 ul8Var) {
        return this.O0.d(ul8Var);
    }

    @Override // defpackage.pl8
    public final boolean e(pl8 pl8Var, MenuItem menuItem) {
        return super.e(pl8Var, menuItem) || this.O0.e(pl8Var, menuItem);
    }

    @Override // defpackage.pl8
    public final boolean f(ul8 ul8Var) {
        return this.O0.f(ul8Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.P0;
    }

    @Override // defpackage.pl8
    public final String j() {
        ul8 ul8Var = this.P0;
        int i = ul8Var != null ? ul8Var.a : 0;
        if (i == 0) {
            return null;
        }
        return wn6.h(i, "android:menu:actionviewstates:");
    }

    @Override // defpackage.pl8
    public final pl8 k() {
        return this.O0.k();
    }

    @Override // defpackage.pl8
    public final boolean m() {
        return this.O0.m();
    }

    @Override // defpackage.pl8
    public final boolean n() {
        return this.O0.n();
    }

    @Override // defpackage.pl8
    public final boolean o() {
        return this.O0.o();
    }

    @Override // defpackage.pl8, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.O0.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.P0.setIcon(drawable);
        return this;
    }

    @Override // defpackage.pl8, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.O0.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.P0.setIcon(i);
        return this;
    }
}
