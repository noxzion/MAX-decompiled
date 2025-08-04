package defpackage;

import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xp5 extends chd {
    public final mda J0;
    public np5 K0;

    public xp5(View view) {
        FrameLayout frameLayout = new FrameLayout(view.getContext());
        super(frameLayout);
        mda mdaVar = new mda(frameLayout.getContext());
        this.J0 = mdaVar;
        frameLayout.setId(fpb.oneme_folders_edit_folder_name_field);
        frameLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        mdaVar.setHint(d8.u(mdaVar.getContext(), f5a.j));
        mdaVar.b(new gw2(12, this));
        mdaVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(20)});
        frameLayout.addView(mdaVar, new FrameLayout.LayoutParams(-1, -2, 17));
        urd.B(new z9(this, (Continuation) null, 13), frameLayout);
    }

    @Override // defpackage.chd
    public final void D() {
        this.K0 = null;
    }

    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(wp5 wp5Var) {
        boolean z = wp5Var.b;
        mda mdaVar = this.J0;
        mdaVar.setEnabled(z);
        mdaVar.setTextColorAttr(z ? j9a.L : j9a.I);
        if (mdaVar.getText().length() == 0) {
            mge mgeVar = wp5Var.a;
            CharSequence charSequenceB = mgeVar != null ? mgeVar.b(this.a.getContext().getResources()) : null;
            if (charSequenceB == null) {
                charSequenceB = "";
            }
            mdaVar.setText(charSequenceB);
        }
        mdaVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(wp5Var.c)});
        this.K0 = null;
    }
}
