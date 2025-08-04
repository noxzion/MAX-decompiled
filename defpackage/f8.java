package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.List;

/* loaded from: classes.dex */
public final class f8 extends sgc {
    public fc7 j;
    public final ii5 k = new ii5(11);

    public f8() {
        this.e = 1;
    }

    @Override // defpackage.sgc
    public final void J(int i, String str) {
        this.j.B(i, str);
    }

    @Override // defpackage.sgc
    public final void M(String str, String[] strArr, int i) {
        this.j.F(str, strArr, i);
    }

    @Override // defpackage.sgc
    public final void N(Bundle bundle) throws SecurityException {
        super.N(bundle);
        ii5 ii5Var = this.k;
        ii5Var.getClass();
        ii5Var.b = bundle.getInt("TransactionIndexer.currentIndex");
    }

    @Override // defpackage.sgc
    public final void O(Bundle bundle) {
        super.O(bundle);
        bundle.putInt("TransactionIndexer.currentIndex", this.k.b);
    }

    @Override // defpackage.sgc
    public final void T(Intent intent) {
        this.j.startActivity(intent);
    }

    @Override // defpackage.sgc
    public final void U(String str, Intent intent, int i) {
        this.j.A(str, intent, i, null);
    }

    @Override // defpackage.sgc
    public final void V(String str, Intent intent, int i, Bundle bundle) {
        this.j.A(str, intent, i, bundle);
    }

    @Override // defpackage.sgc
    public final void W(String str, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        this.j.k(str, intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // defpackage.sgc
    public final void Y(String str) {
        this.j.f(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z(fc7 fc7Var, ViewGroup viewGroup) {
        if (this.j == fc7Var && this.i == viewGroup) {
            return;
        }
        ViewParent viewParent = this.i;
        if (viewParent != null && (viewParent instanceof vr3)) {
            K((vr3) viewParent);
        }
        if (viewGroup instanceof vr3) {
            a((vr3) viewGroup);
        }
        this.j = fc7Var;
        this.i = viewGroup;
        viewGroup.post(new vp6(24, this));
    }

    @Override // defpackage.sgc
    public final Activity d() {
        fc7 fc7Var = this.j;
        if (fc7Var != null) {
            return fc7Var.a();
        }
        return null;
    }

    @Override // defpackage.sgc
    public final sgc i() {
        return this;
    }

    @Override // defpackage.sgc
    public final List j() {
        return this.j.V();
    }

    @Override // defpackage.sgc
    public final ii5 k() {
        return this.k;
    }

    @Override // defpackage.sgc
    public final void o() {
        if (this.j == null || d() == null) {
            return;
        }
        d().invalidateOptionsMenu();
    }

    @Override // defpackage.sgc
    public final void p(Activity activity, boolean z) {
        super.p(activity, z);
        if (z) {
            return;
        }
        this.j = null;
    }
}
