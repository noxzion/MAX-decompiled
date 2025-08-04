package one.me.appupdate.forceupdate;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.a06;
import defpackage.a24;
import defpackage.am7;
import defpackage.bf3;
import defpackage.csb;
import defpackage.dh4;
import defpackage.eu3;
import defpackage.eu5;
import defpackage.fu5;
import defpackage.hy9;
import defpackage.i32;
import defpackage.iy9;
import defpackage.km4;
import defpackage.me4;
import defpackage.nte;
import defpackage.phc;
import defpackage.qp;
import defpackage.re3;
import defpackage.s0a;
import defpackage.s59;
import defpackage.sy6;
import defpackage.u0a;
import defpackage.up0;
import defpackage.urd;
import defpackage.v0a;
import defpackage.vp;
import defpackage.wz9;
import defpackage.x87;
import defpackage.yq4;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/appupdate/forceupdate/ForceUpdateScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "app-update_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class ForceUpdateScreen extends Widget {
    public static final /* synthetic */ int o = 0;
    public final sy6 a;
    public final vp b;
    public final wz9 c;

    public ForceUpdateScreen() {
        super(null, 0, 3, null);
        this.a = new sy6(0, new up0(3, 1, false), 1);
        qp qpVar = qp.a;
        this.b = (vp) qpVar.getAccessor().c(vp.class);
        this.c = (wz9) qpVar.getAccessor().c(wz9.class);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.a;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ImageView imageView = new ImageView(getContext());
        imageView.setId(hy9.a);
        imageView.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 32.0f));
        imageView.setBackground(am7.n((Context) this.c.a.c(Context.class), csb.ic_launcher_background));
        me4.o(17, dh4.c().getDisplayMetrics().density, imageView);
        imageView.setImageResource(phc.d);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setId(hy9.e);
        imageView2.setClipToOutline(true);
        imageView2.setOutlineProvider(new i32(imageView2, 4));
        imageView2.setBackground(x87.a(imageView2.getContext(), 1301046487, 78.0f, true));
        float f = 12;
        me4.o(f, dh4.c().getDisplayMetrics().density, imageView2);
        imageView2.setImageResource(phc.g);
        TextView textView = new TextView(getContext());
        textView.setId(hy9.c);
        textView.setGravity(1);
        nte.h.b(textView, yq4.b);
        s59 s59Var = km4.y0;
        textView.setTextColor(s59Var.r(textView).getText().e);
        textView.setText(iy9.b);
        TextView textView2 = new TextView(getContext());
        textView2.setId(hy9.b);
        textView2.setGravity(1);
        nte.E.b(textView2, yq4.b);
        textView2.setTextColor(s59Var.r(textView2).getText().e);
        textView2.setText(iy9.a);
        OneMeButton oneMeButton = new OneMeButton(getContext(), null);
        oneMeButton.setId(hy9.d);
        oneMeButton.setAppearance(s0a.c);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setText(iy9.c);
        a24.Z(oneMeButton, 300L, new eu5(0, this));
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        constraintLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        urd.B(new fu5(textView, textView2, null, 0), constraintLayout);
        float f2 = 120;
        constraintLayout.addView(imageView, a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        float f3 = 60;
        re3 re3Var = new re3(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density));
        float f4 = 84;
        re3Var.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f4));
        ((ViewGroup.MarginLayoutParams) re3Var).topMargin = a24.X(f4 * dh4.c().getDisplayMetrics().density);
        constraintLayout.addView(imageView2, re3Var);
        re3 re3Var2 = new re3(-1, -2);
        re3Var2.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
        re3Var2.setMarginEnd(a24.X(dh4.c().getDisplayMetrics().density * f));
        ((ViewGroup.MarginLayoutParams) re3Var2).bottomMargin = a24.X(20 * dh4.c().getDisplayMetrics().density);
        ((ViewGroup.MarginLayoutParams) re3Var2).topMargin = a24.X(50 * dh4.c().getDisplayMetrics().density);
        constraintLayout.addView(textView, re3Var2);
        re3 re3Var3 = new re3(-1, -2);
        re3Var3.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
        re3Var3.setMarginEnd(a24.X(dh4.c().getDisplayMetrics().density * f));
        constraintLayout.addView(textView2, re3Var3);
        re3 re3Var4 = new re3(-1, -2);
        re3Var4.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
        re3Var4.setMarginEnd(a24.X(f * dh4.c().getDisplayMetrics().density));
        ((ViewGroup.MarginLayoutParams) re3Var4).bottomMargin = a24.X(24 * dh4.c().getDisplayMetrics().density);
        constraintLayout.addView(oneMeButton, re3Var4);
        bf3 bf3VarP = a06.p(constraintLayout);
        int id = imageView.getId();
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 7, 0, 7);
        bf3VarP.d(id, 4, textView.getId(), 3);
        bf3VarP.g(id).d.W = 2;
        int id2 = imageView2.getId();
        bf3VarP.d(id2, 3, imageView.getId(), 3);
        bf3VarP.d(id2, 4, imageView.getId(), 4);
        bf3VarP.d(id2, 6, imageView.getId(), 6);
        bf3VarP.d(id2, 7, imageView.getId(), 7);
        int id3 = textView.getId();
        bf3VarP.d(id3, 3, imageView.getId(), 4);
        bf3VarP.d(id3, 6, 0, 6);
        bf3VarP.d(id3, 7, 0, 7);
        bf3VarP.d(id3, 4, textView2.getId(), 3);
        int id4 = textView2.getId();
        bf3VarP.d(id4, 3, textView.getId(), 4);
        bf3VarP.d(id4, 6, 0, 6);
        bf3VarP.d(id4, 7, 0, 7);
        bf3VarP.d(id4, 4, oneMeButton.getId(), 3);
        int id5 = oneMeButton.getId();
        bf3VarP.d(id5, 4, 0, 4);
        bf3VarP.d(id5, 6, 0, 6);
        bf3VarP.d(id5, 7, 0, 7);
        bf3VarP.a(constraintLayout);
        return constraintLayout;
    }
}
