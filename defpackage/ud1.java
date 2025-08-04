package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class ud1 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CallOpponentsListWidget b;

    public /* synthetic */ ud1(CallOpponentsListWidget callOpponentsListWidget, int i) {
        this.a = i;
        this.b = callOpponentsListWidget;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        qda qdaVar = qda.a;
        int i = 0;
        int i2 = 1;
        CallOpponentsListWidget callOpponentsListWidget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = CallOpponentsListWidget.L0;
                fm fmVar = new fm(callOpponentsListWidget.getContext());
                fmVar.setFocusable(true);
                fmVar.setFocusableInTouchMode(true);
                fmVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                fmVar.setBackground(null);
                fmVar.setStateListAnimator(null);
                return fmVar;
            case 1:
                k77[] k77VarArr2 = CallOpponentsListWidget.L0;
                return udd.C(callOpponentsListWidget.getContext());
            case 2:
                k77[] k77VarArr3 = CallOpponentsListWidget.L0;
                Drawable drawableB = gq3.b(callOpponentsListWidget.getContext(), cnb.ic_clear_16);
                drawableB.setTint(1895825407);
                return drawableB;
            case 3:
                k77[] k77VarArr4 = CallOpponentsListWidget.L0;
                bh1 bh1Var = bh1.a;
                r7e r7eVarD = bh1Var.getAccessor().d(iq1.class);
                t97 t97Var = mqc.a;
                aka akaVar = (aka) z11.a.getAccessor().c(aka.class);
                nqc nqcVar = nqc.a;
                pae paeVarS = nqcVar.s();
                po1 po1VarB = bh1Var.b();
                r7e r7eVarD2 = bh1Var.getAccessor().d(xk1.class);
                r7e r7eVarD3 = bh1Var.getAccessor().d(vx0.class);
                r7e r7eVarD4 = bh1Var.getAccessor().d(jb5.class);
                return new td1(r7eVarD, bh1Var.getAccessor().d(so1.class), r7eVarD2, r7eVarD3, r7eVarD4, new yl1(new ud1(callOpponentsListWidget, 9), bh1Var.b(), bh1Var.getAccessor().d(iq1.class), bh1Var.getAccessor().d(vx0.class), nqcVar.getAccessor().d(jb5.class)), akaVar, paeVarS, po1VarB, new m54());
            case 4:
                k77[] k77VarArr5 = CallOpponentsListWidget.L0;
                LinearLayout linearLayout = new LinearLayout(callOpponentsListWidget.getContext());
                k23 k23Var = new k23(-1, -2);
                k23Var.a = 2;
                linearLayout.setLayoutParams(k23Var);
                linearLayout.setOrientation(1);
                return linearLayout;
            case 5:
                k77[] k77VarArr6 = CallOpponentsListWidget.L0;
                return new aea(null, new hea(n1a.B, 0, new vd1(callOpponentsListWidget, 2), 14));
            case 6:
                k77[] k77VarArr7 = CallOpponentsListWidget.L0;
                nea neaVar = new nea(callOpponentsListWidget.getContext(), 6);
                neaVar.setForm(fea.a);
                neaVar.setTextShimmerEnabled(false);
                neaVar.setLeftActions(new vda(new vd1(callOpponentsListWidget, i2)));
                float f = 6;
                neaVar.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), neaVar.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), neaVar.getPaddingBottom());
                neaVar.setCustomTheme(qdaVar);
                return neaVar;
            case 7:
                k77[] k77VarArr8 = CallOpponentsListWidget.L0;
                f1a f1aVar = new f1a(callOpponentsListWidget.getContext());
                f1aVar.setId(o1a.n0);
                nt3 nt3Var = new nt3(-1, -2);
                float f2 = 12;
                nt3Var.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f2));
                nt3Var.setMarginEnd(a24.X(f2 * dh4.c().getDisplayMetrics().density));
                f1aVar.setLayoutParams(nt3Var);
                f1aVar.setCustomTheme(qdaVar);
                f1aVar.setAppearance(x0a.b);
                f1aVar.setListener(new rgc(17, callOpponentsListWidget));
                return f1aVar;
            case 8:
                k77[] k77VarArr9 = CallOpponentsListWidget.L0;
                RecyclerView recyclerView = new RecyclerView(callOpponentsListWidget.getContext(), null);
                recyclerView.setId(uob.call_user_list_in_call_list);
                recyclerView.getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager());
                recyclerView.setAdapter((gd1) callOpponentsListWidget.H0.getValue());
                recyclerView.setClipToPadding(true);
                recyclerView.setBackgroundColor(-15263716);
                nt3 nt3Var2 = new nt3(-1, -1);
                nt3Var2.b(new AppBarLayout$ScrollingViewBehavior());
                recyclerView.setLayoutParams(nt3Var2);
                return recyclerView;
            case 9:
                k77[] k77VarArr10 = CallOpponentsListWidget.L0;
                return callOpponentsListWidget.getViewLifecycleScope();
            case 10:
                k77[] k77VarArr11 = CallOpponentsListWidget.L0;
                TextView textView = new TextView(callOpponentsListWidget.getContext());
                nte.z.b(textView, yq4.b);
                textView.setTextColor(-855638017);
                textView.setMaxLines(3);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity(17);
                float f3 = 20;
                textView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(12 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density), a24.X(4 * dh4.c().getDisplayMetrics().density));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                float f4 = 28;
                layoutParams.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f4));
                layoutParams.setMarginEnd(a24.X(f4 * dh4.c().getDisplayMetrics().density));
                textView.setLayoutParams(layoutParams);
                return textView;
            case 11:
                k77[] k77VarArr12 = CallOpponentsListWidget.L0;
                TextView textView2 = new TextView(callOpponentsListWidget.getContext());
                nte.o.b(textView2, yq4.b);
                textView2.setTextColor(1895825407);
                textView2.setMaxLines(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(17);
                float f5 = 12;
                textView2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f5), a24.X(4 * dh4.c().getDisplayMetrics().density), a24.X(f5 * dh4.c().getDisplayMetrics().density), a24.X(18 * dh4.c().getDisplayMetrics().density));
                textView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                return textView2;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k77[] k77VarArr13 = CallOpponentsListWidget.L0;
                TextView textView3 = new TextView(callOpponentsListWidget.getContext());
                nte.t.b(textView3, yq4.b);
                textView3.setTextColor(1895825407);
                textView3.setMaxLines(1);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                textView3.setText(r1a.f1);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
                float f6 = 12;
                layoutParams2.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f6));
                layoutParams2.setMarginEnd(a24.X(f6 * dh4.c().getDisplayMetrics().density));
                layoutParams2.topMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
                layoutParams2.bottomMargin = a24.X(8 * dh4.c().getDisplayMetrics().density);
                textView3.setLayoutParams(layoutParams2);
                return textView3;
            case 13:
                k77[] k77VarArr14 = CallOpponentsListWidget.L0;
                EditText editText = new EditText(callOpponentsListWidget.getContext());
                editText.setId(uob.call_user_list_in_call_bottom_search);
                nte.a.b(editText, yq4.b);
                editText.setHintTextColor(1895825407);
                editText.setTextColor(-855638017);
                float f7 = 12;
                int iX = a24.X(dh4.c().getDisplayMetrics().density * f7);
                editText.setPadding(iX, iX, iX, iX);
                editText.setMaxLines(1);
                editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(250)});
                k23 k23Var2 = new k23(-1, -2);
                k23Var2.a = 1;
                ((FrameLayout.LayoutParams) k23Var2).bottomMargin = a24.X(4 * dh4.c().getDisplayMetrics().density);
                k23Var2.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f7));
                k23Var2.setMarginEnd(a24.X(f7 * dh4.c().getDisplayMetrics().density));
                editText.setLayoutParams(k23Var2);
                xk1 xk1Var = (xk1) callOpponentsListWidget.b.getValue();
                int i3 = r1a.R1;
                xk1Var.getClass();
                Context context = xk1Var.a;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf0.h("  ", context.getString(i3)));
                Drawable drawableC = kjd.C(cnb.ic_search_outline_16, 1207959551, context);
                float f8 = 16;
                drawableC.setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f8), a24.X(f8 * dh4.c().getDisplayMetrics().density));
                spannableStringBuilder.setSpan(new bi5(drawableC, (vh5) null, 6), 0, 1, 17);
                editText.setHint(spannableStringBuilder);
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape((float[]) callOpponentsListWidget.a.getValue(), null, null));
                shapeDrawable.getPaint().setColor(qda.c.a.g);
                editText.setBackground(shapeDrawable);
                editText.addTextChangedListener(new ae1(editText, i, callOpponentsListWidget));
                editText.setOnTouchListener(new wd1(new hd1(1), i, editText));
                return editText;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr15 = CallOpponentsListWidget.L0;
                ViewStub viewStub = new ViewStub(callOpponentsListWidget.getContext());
                viewStub.setId(uob.call_screen_opponent_empty_list);
                return viewStub;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                k77[] k77VarArr16 = CallOpponentsListWidget.L0;
                p4a p4aVar = new p4a(callOpponentsListWidget.getContext(), null);
                p4aVar.setId(uob.call_screen_opponent_empty_list);
                nt3 nt3Var3 = new nt3(-1, -1);
                nt3Var3.b(new AppBarLayout$ScrollingViewBehavior());
                p4aVar.setLayoutParams(nt3Var3);
                p4aVar.setPadding(0, 0, 0, me4.c(40, dh4.c().getDisplayMetrics().density, ((ync) callOpponentsListWidget.c.getValue()).d));
                p4aVar.setIcon(n1a.l0);
                p4aVar.setTitle(new hge(r1a.d1));
                p4aVar.setSubtitle(new hge(r1a.c1));
                p4aVar.setVisibility(8);
                p4aVar.setCustomTheme(qdaVar);
                return p4aVar;
            default:
                k77[] k77VarArr17 = CallOpponentsListWidget.L0;
                return new gd1(new nfc(6, callOpponentsListWidget));
        }
    }
}
