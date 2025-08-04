package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* loaded from: classes.dex */
public final class rg7 implements hm8, AdapterView.OnItemClickListener {
    public final int X;
    public gm8 Y;
    public qg7 Z;
    public Context a;
    public LayoutInflater b;
    public pl8 c;
    public ExpandedMenuView o;

    public rg7(Context context, int i) {
        this.X = i;
        this.a = context;
        this.b = LayoutInflater.from(context);
    }

    @Override // defpackage.hm8
    public final boolean b(w0e w0eVar) {
        if (!w0eVar.hasVisibleItems()) {
            return false;
        }
        ql8 ql8Var = new ql8();
        ql8Var.a = w0eVar;
        Context context = w0eVar.a;
        tc tcVar = new tc(context);
        rg7 rg7Var = new rg7(tcVar.getContext(), asb.abc_list_menu_item_layout);
        ql8Var.c = rg7Var;
        rg7Var.Y = ql8Var;
        w0eVar.b(rg7Var, context);
        rg7 rg7Var2 = ql8Var.c;
        if (rg7Var2.Z == null) {
            rg7Var2.Z = new qg7(rg7Var2);
        }
        qg7 qg7Var = rg7Var2.Z;
        pc pcVar = tcVar.a;
        pcVar.q = qg7Var;
        pcVar.r = ql8Var;
        View view = w0eVar.D0;
        if (view != null) {
            pcVar.e = view;
        } else {
            pcVar.c = w0eVar.C0;
            tcVar.setTitle(w0eVar.B0);
        }
        pcVar.o = ql8Var;
        uc ucVarCreate = tcVar.create();
        ql8Var.b = ucVarCreate;
        ucVarCreate.setOnDismissListener(ql8Var);
        WindowManager.LayoutParams attributes = ql8Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        ql8Var.b.show();
        gm8 gm8Var = this.Y;
        if (gm8Var == null) {
            return true;
        }
        gm8Var.x(w0eVar);
        return true;
    }

    @Override // defpackage.hm8
    public final boolean c() {
        return false;
    }

    @Override // defpackage.hm8
    public final boolean d(ul8 ul8Var) {
        return false;
    }

    @Override // defpackage.hm8
    public final void e(gm8 gm8Var) {
        this.Y = gm8Var;
    }

    @Override // defpackage.hm8
    public final void f(pl8 pl8Var, boolean z) {
        gm8 gm8Var = this.Y;
        if (gm8Var != null) {
            gm8Var.f(pl8Var, z);
        }
    }

    @Override // defpackage.hm8
    public final boolean h(ul8 ul8Var) {
        return false;
    }

    @Override // defpackage.hm8
    public final void i() {
        qg7 qg7Var = this.Z;
        if (qg7Var != null) {
            qg7Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.hm8
    public final void k(Context context, pl8 pl8Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = pl8Var;
        qg7 qg7Var = this.Z;
        if (qg7Var != null) {
            qg7Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.Z.getItem(i), this, 0);
    }
}
