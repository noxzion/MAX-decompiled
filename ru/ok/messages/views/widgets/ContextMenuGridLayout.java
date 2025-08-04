package ru.ok.messages.views.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import defpackage.ac6;
import defpackage.cc6;
import defpackage.dc6;
import defpackage.fja;
import defpackage.r7e;
import defpackage.swb;
import defpackage.wce;
import defpackage.yqb;
import defpackage.zg4;
import defpackage.zrb;

/* loaded from: classes2.dex */
public class ContextMenuGridLayout extends dc6 {
    public final zg4 T0;

    public ContextMenuGridLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        getContext();
        this.T0 = zg4.b();
    }

    public void setupText(String str) {
        View viewInflate = View.inflate(getContext(), zrb.row_context_menu_action, null);
        ((ImageView) viewInflate.findViewById(yqb.row_options_action__iv_icon)).setVisibility(8);
        TextView textView = (TextView) viewInflate.findViewById(yqb.row_options_action__tv_title);
        textView.setText(str);
        textView.setTextSize(2, 14.0f);
        textView.setGravity(8388611);
        ac6 ac6Var = new ac6();
        cc6 cc6Var = ac6Var.a;
        ac6Var.a = new cc6(cc6Var.a, cc6Var.b, dc6.d(7, false), cc6Var.d);
        cc6 cc6Var2 = ac6Var.b;
        ac6Var.b = new cc6(cc6Var2.a, cc6Var2.b, dc6.d(7, true), cc6Var2.d);
        ((ViewGroup.MarginLayoutParams) ac6Var).width = -1;
        ((ViewGroup.MarginLayoutParams) ac6Var).height = -1;
        addView(viewInflate, ac6Var);
        Context context = getContext();
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E(context);
        int i = this.T0.q;
        int i2 = wceVarE.M;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            ImageView imageView = (ImageView) childAt.findViewById(yqb.row_options_action__iv_icon);
            imageView.setColorFilter(wceVarE.w);
            imageView.setBackground(swb.c(wceVarE.I, wceVarE.i, 0, i));
            ((TextView) childAt.findViewById(yqb.row_options_action__tv_title)).setTextColor(i2);
        }
    }
}
