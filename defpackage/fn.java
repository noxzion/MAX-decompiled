package defpackage;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class fn extends g83 implements km {
    public final en X;
    public dn o;

    public fn(Context context, int i) {
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(ylb.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        super(context, i2);
        this.X = new en(this);
        rm rmVarD = d();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(ylb.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((dn) rmVarD).i1 = i;
        rmVarD.c();
    }

    @Override // defpackage.g83, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        dn dnVar = (dn) d();
        dnVar.v();
        ((ViewGroup) dnVar.P0.findViewById(R.id.content)).addView(view, layoutParams);
        dnVar.B0.a(dnVar.A0.getCallback());
    }

    public final rm d() {
        if (this.o == null) {
            qm qmVar = rm.a;
            this.o = new dn(getContext(), getWindow(), this, this);
        }
        return this.o;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        d().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        en enVar = this.X;
        if (enVar == null) {
            return false;
        }
        return enVar.a.f(keyEvent);
    }

    public final void e() {
        xie.G(getWindow().getDecorView(), this);
        ete.X(getWindow().getDecorView(), this);
        getWindow().getDecorView().setTag(hrb.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    public final boolean f(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        dn dnVar = (dn) d();
        dnVar.v();
        return dnVar.A0.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        d().a();
    }

    @Override // defpackage.g83, android.app.Dialog
    public void onCreate(Bundle bundle) {
        dn dnVar = (dn) d();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(dnVar.z0);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(dnVar);
        } else {
            boolean z = layoutInflaterFrom.getFactory2() instanceof dn;
        }
        super.onCreate(bundle);
        d().c();
    }

    @Override // defpackage.g83, android.app.Dialog
    public final void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onStop();
        dn dnVar = (dn) d();
        dnVar.z();
        n1g n1gVar = dnVar.D0;
        if (n1gVar != null) {
            n1gVar.W(false);
        }
    }

    @Override // defpackage.g83, android.app.Dialog
    public void setContentView(int i) {
        e();
        d().h(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        d().k(charSequence);
    }

    @Override // defpackage.g83, android.app.Dialog
    public void setContentView(View view) {
        e();
        d().i(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        d().k(getContext().getString(i));
    }

    @Override // defpackage.g83, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        d().j(view, layoutParams);
    }
}
