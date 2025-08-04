package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* loaded from: classes.dex */
public final class vn implements bo, DialogInterface.OnClickListener {
    public uc a;
    public ListAdapter b;
    public CharSequence c;
    public final /* synthetic */ co o;

    public vn(co coVar) {
        this.o = coVar;
    }

    @Override // defpackage.bo
    public final boolean a() {
        uc ucVar = this.a;
        if (ucVar != null) {
            return ucVar.isShowing();
        }
        return false;
    }

    @Override // defpackage.bo
    public final Drawable b() {
        return null;
    }

    @Override // defpackage.bo
    public final int c() {
        return 0;
    }

    @Override // defpackage.bo
    public final void d(int i) {
    }

    @Override // defpackage.bo
    public final void dismiss() {
        uc ucVar = this.a;
        if (ucVar != null) {
            ucVar.dismiss();
            this.a = null;
        }
    }

    @Override // defpackage.bo
    public final CharSequence f() {
        return this.c;
    }

    @Override // defpackage.bo
    public final void h(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // defpackage.bo
    public final void i(Drawable drawable) {
    }

    @Override // defpackage.bo
    public final void k(int i) {
    }

    @Override // defpackage.bo
    public final void l(int i) {
    }

    @Override // defpackage.bo
    public final void m(int i, int i2) {
        if (this.b == null) {
            return;
        }
        co coVar = this.o;
        tc tcVar = new tc(coVar.getPopupContext());
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            tcVar.setTitle(charSequence);
        }
        ListAdapter listAdapter = this.b;
        int selectedItemPosition = coVar.getSelectedItemPosition();
        pc pcVar = tcVar.a;
        pcVar.q = listAdapter;
        pcVar.r = this;
        pcVar.u = selectedItemPosition;
        pcVar.t = true;
        uc ucVarCreate = tcVar.create();
        this.a = ucVarCreate;
        AlertController$RecycleListView alertController$RecycleListView = ucVarCreate.Y.g;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.a.show();
    }

    @Override // defpackage.bo
    public final int n() {
        return 0;
    }

    @Override // defpackage.bo
    public final void o(ListAdapter listAdapter) {
        this.b = listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        co coVar = this.o;
        coVar.setSelection(i);
        if (coVar.getOnItemClickListener() != null) {
            coVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }
}
