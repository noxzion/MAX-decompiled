package defpackage;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class wle extends n1g {
    public final cme f;
    public final Window.Callback g;
    public final mv4 h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final ArrayList l;
    public final lde m;

    public wle(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        super(3);
        this.l = new ArrayList();
        this.m = new lde(4, this);
        vle vleVar = new vle(this);
        toolbar.getClass();
        cme cmeVar = new cme(toolbar, false);
        this.f = cmeVar;
        callback.getClass();
        this.g = callback;
        cmeVar.k = callback;
        toolbar.setOnMenuItemClickListener(vleVar);
        if (!cmeVar.g) {
            cmeVar.h = charSequence;
            if ((cmeVar.b & 8) != 0) {
                Toolbar toolbar2 = cmeVar.a;
                toolbar2.setTitle(charSequence);
                if (cmeVar.g) {
                    eaf.k(toolbar2.getRootView(), charSequence);
                }
            }
        }
        this.h = new mv4(26, this);
    }

    @Override // defpackage.n1g
    public final void H() {
    }

    @Override // defpackage.n1g
    public final void I() {
        this.f.a.removeCallbacks(this.m);
    }

    @Override // defpackage.n1g
    public final boolean J(int i, KeyEvent keyEvent) {
        Menu menuG0 = g0();
        if (menuG0 == null) {
            return false;
        }
        menuG0.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuG0.performShortcut(i, keyEvent, 0);
    }

    @Override // defpackage.n1g
    public final boolean K(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            L();
        }
        return true;
    }

    @Override // defpackage.n1g
    public final boolean L() {
        return this.f.a.w();
    }

    @Override // defpackage.n1g
    public final void V(boolean z) {
    }

    @Override // defpackage.n1g
    public final void W(boolean z) {
    }

    @Override // defpackage.n1g
    public final void X(CharSequence charSequence) {
        cme cmeVar = this.f;
        if (cmeVar.g) {
            return;
        }
        cmeVar.h = charSequence;
        if ((cmeVar.b & 8) != 0) {
            Toolbar toolbar = cmeVar.a;
            toolbar.setTitle(charSequence);
            if (cmeVar.g) {
                eaf.k(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // defpackage.n1g
    public final boolean d() {
        i7 i7Var;
        ActionMenuView actionMenuView = this.f.a.a;
        return (actionMenuView == null || (i7Var = actionMenuView.w0) == null || !i7Var.g()) ? false : true;
    }

    @Override // defpackage.n1g
    public final boolean e() {
        ul8 ul8Var;
        rle rleVar = this.f.a.e1;
        if (rleVar == null || (ul8Var = rleVar.b) == null) {
            return false;
        }
        if (rleVar == null) {
            ul8Var = null;
        }
        if (ul8Var == null) {
            return true;
        }
        ul8Var.collapseActionView();
        return true;
    }

    public final Menu g0() {
        boolean z = this.j;
        cme cmeVar = this.f;
        if (!z) {
            xp0 xp0Var = new xp0(this);
            ygd ygdVar = new ygd(this);
            Toolbar toolbar = cmeVar.a;
            toolbar.f1 = xp0Var;
            toolbar.g1 = ygdVar;
            ActionMenuView actionMenuView = toolbar.a;
            if (actionMenuView != null) {
                actionMenuView.x0 = xp0Var;
                actionMenuView.y0 = ygdVar;
            }
            this.j = true;
        }
        return cmeVar.a.getMenu();
    }

    @Override // defpackage.n1g
    public final void j(boolean z) {
        if (z == this.k) {
            return;
        }
        this.k = z;
        ArrayList arrayList = this.l;
        if (arrayList.size() <= 0) {
            return;
        }
        hr1.r(arrayList.get(0));
        throw null;
    }

    @Override // defpackage.n1g
    public final int q() {
        return this.f.b;
    }

    @Override // defpackage.n1g
    public final Context w() {
        return this.f.a.getContext();
    }

    @Override // defpackage.n1g
    public final boolean z() {
        cme cmeVar = this.f;
        Toolbar toolbar = cmeVar.a;
        lde ldeVar = this.m;
        toolbar.removeCallbacks(ldeVar);
        Toolbar toolbar2 = cmeVar.a;
        WeakHashMap weakHashMap = eaf.a;
        toolbar2.postOnAnimation(ldeVar);
        return true;
    }
}
