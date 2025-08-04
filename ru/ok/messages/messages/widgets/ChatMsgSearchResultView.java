package ru.ok.messages.messages.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.a24;
import defpackage.d5;
import defpackage.js;
import defpackage.km4;
import defpackage.mhe;
import defpackage.nge;
import defpackage.nte;
import defpackage.pda;
import defpackage.s59;
import defpackage.yq4;
import defpackage.yqb;
import defpackage.zrb;

/* loaded from: classes2.dex */
public class ChatMsgSearchResultView extends ConstraintLayout implements mhe {
    public static final /* synthetic */ int P0 = 0;
    public final TextView K0;
    public final ImageView L0;
    public final ImageView M0;
    public final ProgressBar N0;
    public final View O0;

    public ChatMsgSearchResultView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        View.inflate(context, zrb.chat_msg_search_result_view, this);
        this.K0 = (TextView) findViewById(yqb.chat_msg_search_result_view__result);
        ImageView imageView = (ImageView) findViewById(yqb.chat_msg_search_result_view__next);
        this.L0 = imageView;
        a24.Z(imageView, 100L, new d5(17, this));
        ImageView imageView2 = (ImageView) findViewById(yqb.chat_msg_search_result_view__prev);
        this.M0 = imageView2;
        a24.Z(imageView2, 100L, new d5(17, this));
        this.N0 = (ProgressBar) findViewById(yqb.chat_msg_search_result_view__pb_loading);
        this.O0 = findViewById(yqb.chat_msg_search_result_view_next_prev_separator);
        c();
    }

    public final void c() {
        s59 s59Var = km4.y0;
        pda pdaVarR = s59Var.r(this);
        setBackgroundColor(pdaVarR.a().d().a.a);
        ImageView imageView = this.L0;
        boolean zIsEnabled = imageView.isEnabled();
        boolean z = !zIsEnabled;
        pda pdaVarR2 = s59Var.r(this);
        imageView.setColorFilter(z ? pdaVarR2.c().b.f : pdaVarR2.getIcon().f);
        imageView.setEnabled(zIsEnabled);
        imageView.setVisibility(0);
        ImageView imageView2 = this.M0;
        boolean zIsEnabled2 = imageView2.isEnabled();
        boolean z2 = !zIsEnabled2;
        pda pdaVarR3 = s59Var.r(this);
        imageView2.setColorFilter(z2 ? pdaVarR3.c().b.f : pdaVarR3.getIcon().f);
        imageView2.setEnabled(zIsEnabled2);
        imageView2.setVisibility(0);
        js.E(this.N0, -16745729);
        nge ngeVar = nte.k;
        yq4 yq4Var = yq4.b;
        TextView textView = this.K0;
        ngeVar.b(textView, yq4Var);
        textView.setTextColor(pdaVarR.getText().g);
        this.O0.setBackgroundColor(pdaVarR.getIcon().g);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        c();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
