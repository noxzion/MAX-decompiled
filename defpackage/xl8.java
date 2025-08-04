package defpackage;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class xl8 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final /* synthetic */ yl8 b;

    public xl8(yl8 yl8Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = yl8Var;
        this.a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.a.onMenuItemActionCollapse(this.b.M(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.a.onMenuItemActionExpand(this.b.M(menuItem));
    }
}
