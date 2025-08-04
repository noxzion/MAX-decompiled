package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class n87 extends FrameLayout implements mhe {
    public static final /* synthetic */ k77[] c;
    public final TextView a;
    public final yj b;

    static {
        hc9 hc9Var = new hc9(n87.class, "tabItem", "getTabItem()Lone/me/common/tablayout/model/OneMeBaseTabItemModel;");
        m7c.a.getClass();
        c = new k77[]{hc9Var};
    }

    public n87(Context context) {
        super(context, null);
        TextView textView = new TextView(context);
        textView.setId(qhc.A0);
        nte.p.b(textView, yq4.b);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLetterSpacing(0.0f);
        textView.setSingleLine(true);
        this.a = textView;
        this.b = new yj(10, this, (sz9) sz9.g.getValue());
        b(getTabItem().c, km4.y0.r(this));
        setLayoutParams(new ViewGroup.LayoutParams(a24.X(72 * dh4.c().getDisplayMetrics().density), -2));
        setClipToPadding(false);
        addView(textView);
    }

    public static final void a(n87 n87Var) {
        n87Var.setText(n87Var.getTabItem().b);
        m87 m87VarB = b(n87Var.getTabItem().c, km4.y0.r(n87Var));
        n87Var.getClass();
        n87Var.a.setTextColor(m87VarB.a);
        n87Var.requestLayout();
        n87Var.invalidate();
    }

    public static m87 b(int i, pda pdaVar) {
        int iT = hr1.t(i);
        if (iT == 0) {
            return new m87(pdaVar.getText().e);
        }
        if (iT == 1) {
            return new m87(pdaVar.getText().f);
        }
        if (iT == 2) {
            return new m87(pdaVar.c().c.h);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public final sz9 getTabItem() {
        k77 k77Var = c[0];
        return (sz9) this.b.b;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.a.setTextColor(b(getTabItem().c, pdaVar).a);
        km4.d(km4.y0.n(getContext()), this);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (z != isSelected()) {
            setTabItem(sz9.a(getTabItem(), null, z ? 1 : 2, null, 59));
        }
        super.setSelected(z);
    }

    public final void setTabItem(sz9 sz9Var) {
        this.b.o1(this, c[0], sz9Var);
    }
}
