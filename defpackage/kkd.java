package defpackage;

import android.graphics.drawable.GradientDrawable;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class kkd extends f6c {
    public static final /* synthetic */ k77[] w0;
    public final cx6 X;
    public final s16 Y;
    public final yj Z = new yj(this);
    public final int o;

    static {
        hc9 hc9Var = new hc9(kkd.class, "isSecure", "isSecure()Z");
        m7c.a.getClass();
        w0 = new k77[]{hc9Var};
    }

    public kkd(int i, cx6 cx6Var, oh2 oh2Var) {
        this.o = i;
        this.X = cx6Var;
        this.Y = oh2Var;
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.o;
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, final int i) {
        final jkd jkdVar = (jkd) b7cVar;
        k77 k77Var = w0[0];
        boolean zBooleanValue = ((Boolean) this.Z.b).booleanValue();
        bc3 bc3Var = jkdVar.L0;
        bc3Var.setSecure(zBooleanValue);
        bc3Var.addTextChangedListener(new ikd(jkdVar, i));
        bc3Var.setOnKeyListener(new View.OnKeyListener() { // from class: hkd
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                if (i2 != 67 || keyEvent.getAction() != 0) {
                    return false;
                }
                hc3 hc3Var = (hc3) jkdVar.K0;
                int i3 = i;
                int i4 = i3 - 1;
                hx6 hx6VarH0 = hc3Var.H0(i3);
                String strA = hx6VarH0 != null ? ((jkd) hx6VarH0).A() : null;
                if (!(!(strA == null || strA.length() == 0))) {
                    hx6 hx6VarH02 = hc3Var.H0(i4);
                    if (hx6VarH02 != null) {
                        jkd jkdVar2 = (jkd) hx6VarH02;
                        jkdVar2.B("");
                        jkdVar2.L0.requestFocus();
                    }
                } else if (hx6VarH0 != null) {
                    ((jkd) hx6VarH0).B("");
                }
                return true;
            }
        });
        uka ukaVar = new uka(bc3Var.getContext(), jkdVar.K0, i, jkdVar.J0);
        bc3Var.setCustomSelectionActionModeCallback(ukaVar);
        bc3Var.setCustomInsertionActionModeCallback(ukaVar);
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        bc3 bc3Var = new bc3(viewGroup.getContext(), null);
        bc3Var.setId(xpb.one_me_codeinput_edit_text_view);
        bc3Var.setMinimumWidth(a24.X(40 * dh4.c().getDisplayMetrics().density));
        bc3Var.setMinimumHeight(a24.X(52 * dh4.c().getDisplayMetrics().density));
        bc3Var.setInputType(2);
        bc3Var.setGravity(17);
        bc3Var.setFilters(new InputFilter[]{bc3.c});
        nte.b.b(bc3Var, yq4.b);
        bc3Var.setClipToOutline(true);
        bc3Var.setOutlineProvider(new eu3(a24.X(12 * dh4.c().getDisplayMetrics().density)));
        bc3Var.setSingleLine(true);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setSize(a24.X(2 * dh4.c().getDisplayMetrics().density), bc3Var.getLineHeight());
        bc3Var.setTextCursorDrawable(gradientDrawable);
        bc3Var.onThemeChanged(km4.y0.r(bc3Var));
        bc3Var.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        return new jkd(this, this.o, this.X, bc3Var);
    }
}
