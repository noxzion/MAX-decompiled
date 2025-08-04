package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w62 extends ih0 {
    public final mz9 a;
    public final TextView b;
    public final TextView c;
    public final v62 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w62(Context context) {
        super(context, null, 0);
        Continuation continuation = null;
        mz9 mz9Var = new mz9(context);
        float f = 71;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = a24.X(12 * dh4.c().getDisplayMetrics().density);
        mz9Var.setLayoutParams(layoutParams);
        this.a = mz9Var;
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.bottomMargin = a24.X(8 * dh4.c().getDisplayMetrics().density);
        textView.setLayoutParams(layoutParams2);
        textView.setTextAlignment(4);
        textView.setSingleLine(true);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        nte.j.b(textView, yq4.b);
        int i = 3;
        urd.B(new y9(i, continuation, 3), textView);
        this.b = textView;
        TextView textView2 = new TextView(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        textView2.setLayoutParams(layoutParams3);
        textView2.setGravity(17);
        nte.r.b(textView2, yq4.b);
        urd.B(new y9(i, continuation, 2), textView2);
        this.c = textView2;
        v62 v62Var = new v62(context);
        v62Var.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.o = v62Var;
        addView(mz9Var);
        addView(textView);
        addView(textView2);
        addView(v62Var);
        setGravity(1);
        setMinimumWidth(a24.X(296 * dh4.c().getDisplayMetrics().density));
        float f2 = 24;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(20 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
    }

    @Override // defpackage.ih0, defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        super.onThemeChanged(pdaVar);
        km4.d(km4.y0.n(getContext()), this);
    }

    public final void setDescriptions(List<? extends mge> list) {
        v62 v62Var = this.o;
        v62Var.getClass();
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((mge) it.next()).c(v62Var));
        }
        v62Var.x0 = arrayList;
        v62Var.requestLayout();
        v62Var.invalidate();
        this.c.setGravity(list.isEmpty() ? 17 : 8388611);
    }

    public final void setSubtitle(mge mgeVar) {
        this.c.setText(mgeVar.c(this));
    }

    public final void setTitle(mge mgeVar) {
        TextView textView = this.b;
        textView.setText(mgeVar.a(textView.getContext()));
    }
}
