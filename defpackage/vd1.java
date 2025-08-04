package defpackage;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class vd1 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CallOpponentsListWidget b;

    public /* synthetic */ vd1(CallOpponentsListWidget callOpponentsListWidget, int i) {
        this.a = i;
        this.b = callOpponentsListWidget;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        CallOpponentsListWidget callOpponentsListWidget = this.b;
        switch (this.a) {
            case 0:
                fm fmVar = (fm) obj;
                k77[] k77VarArr = CallOpponentsListWidget.L0;
                n23 n23Var = new n23(fmVar.getContext());
                dm dmVar = new dm(-1, -2);
                dmVar.a = 19;
                n23Var.setLayoutParams(dmVar);
                n23Var.setTitleEnabled(false);
                Toolbar toolbar = new Toolbar(n23Var.getContext(), null);
                k23 k23Var = new k23(-1, -2);
                k23Var.a = 1;
                toolbar.setLayoutParams(k23Var);
                toolbar.setNavigationIcon((Drawable) null);
                toolbar.u(0, 0);
                toolbar.addView(callOpponentsListWidget.o0());
                n23Var.addView(toolbar);
                vd1 vd1Var = new vd1(callOpponentsListWidget, 3);
                View viewM0 = callOpponentsListWidget.m0();
                vd1Var.invoke(viewM0);
                n23Var.addView(viewM0);
                fmVar.addView(n23Var);
                fmVar.addView(callOpponentsListWidget.n0());
                break;
            case 1:
                k77[] k77VarArr2 = CallOpponentsListWidget.L0;
                callOpponentsListWidget.getRouter().B(callOpponentsListWidget);
                break;
            case 2:
                k77[] k77VarArr3 = CallOpponentsListWidget.L0;
                td1 td1VarP0 = callOpponentsListWidget.p0();
                td1VarP0.getClass();
                oc1.c.getClass();
                taf.o(td1VarP0.G0, new a34(":call-admin-settings"));
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj;
                k77[] k77VarArr4 = CallOpponentsListWidget.L0;
                callOpponentsListWidget.getClass();
                k77[] k77VarArr5 = CallOpponentsListWidget.L0;
                k77 k77Var = k77VarArr5[4];
                linearLayout.addView((TextView) callOpponentsListWidget.A0.getValue());
                k77 k77Var2 = k77VarArr5[5];
                linearLayout.addView((TextView) callOpponentsListWidget.B0.getValue());
                k77 k77Var3 = k77VarArr5[2];
                linearLayout.addView((f1a) callOpponentsListWidget.y0.getValue());
                TextView textView = new TextView(linearLayout.getContext());
                textView.setId(o1a.J0);
                nte.t.b(textView, yq4.b);
                textView.setTextColor(1895825407);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setText(r1a.A);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                float f = 12;
                layoutParams.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
                layoutParams.setMarginEnd(a24.X(f * dh4.c().getDisplayMetrics().density));
                layoutParams.topMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
                layoutParams.bottomMargin = a24.X(8 * dh4.c().getDisplayMetrics().density);
                textView.setLayoutParams(layoutParams);
                textView.setVisibility(8);
                linearLayout.addView(textView);
                RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
                recyclerView.setId(o1a.G0);
                recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                recyclerView.getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager());
                recyclerView.setAdapter(callOpponentsListWidget.I0);
                recyclerView.setItemAnimator(null);
                linearLayout.addView(recyclerView);
                k77 k77Var4 = k77VarArr5[6];
                linearLayout.addView((TextView) callOpponentsListWidget.C0.getValue());
                break;
        }
        return jueVar;
    }
}
