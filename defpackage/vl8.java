package defpackage;

import android.content.Context;
import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public final class vl8 extends o7 implements ActionProvider.VisibilityListener {
    public lhd b;
    public final ActionProvider c;
    public final /* synthetic */ yl8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl8(yl8 yl8Var, Context context, ActionProvider actionProvider) {
        super(context);
        this.d = yl8Var;
        this.c = actionProvider;
    }

    @Override // defpackage.o7
    public final boolean a() {
        return this.c.hasSubMenu();
    }

    @Override // defpackage.o7
    public final boolean b() {
        return this.c.isVisible();
    }

    @Override // defpackage.o7
    public final View c() {
        return this.c.onCreateActionView();
    }

    @Override // defpackage.o7
    public final View d(MenuItem menuItem) {
        return this.c.onCreateActionView(menuItem);
    }

    @Override // defpackage.o7
    public final boolean e() {
        return this.c.onPerformDefaultAction();
    }

    @Override // defpackage.o7
    public final void f(SubMenu subMenu) {
        this.d.getClass();
        this.c.onPrepareSubMenu(subMenu);
    }

    @Override // defpackage.o7
    public final boolean g() {
        return this.c.overridesItemVisibility();
    }

    @Override // defpackage.o7
    public final void h(lhd lhdVar) {
        this.b = lhdVar;
        this.c.setVisibilityListener(this);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        lhd lhdVar = this.b;
        if (lhdVar != null) {
            pl8 pl8Var = ((ul8) lhdVar.b).C0;
            pl8Var.w0 = true;
            pl8Var.p(true);
        }
    }
}
