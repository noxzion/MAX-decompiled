package ru.ok.messages.media.audio;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.at7;
import defpackage.avf;
import defpackage.f5;
import defpackage.js;
import defpackage.km4;
import defpackage.mhe;
import defpackage.mmb;
import defpackage.n1g;
import defpackage.nge;
import defpackage.nte;
import defpackage.o2a;
import defpackage.o50;
import defpackage.pda;
import defpackage.r7e;
import defpackage.swb;
import defpackage.vl;
import defpackage.wce;
import defpackage.xy6;
import defpackage.yq4;
import defpackage.yqb;
import defpackage.zrb;

/* loaded from: classes2.dex */
public class AudioRecordView extends ConstraintLayout implements mhe {
    public static final /* synthetic */ int S0 = 0;
    public final TextView K0;
    public final TextView L0;
    public final TextView M0;
    public final ImageView N0;
    public final View O0;
    public final View P0;
    public final ImageView Q0;
    public final View R0;

    public AudioRecordView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xy6.c(this);
        xy6.w(this);
        getContext();
        ((o2a) vl.b()).c();
        LayoutInflater.from(getContext()).inflate(zrb.view_audio_record, (ViewGroup) this, true);
        this.K0 = (TextView) findViewById(yqb.view_audio_record__tv_duration);
        this.L0 = (TextView) findViewById(yqb.view_audio_record__tv_swipe_cancel);
        this.N0 = (ImageView) findViewById(yqb.frg_chat__iv_icon);
        TextView textView = (TextView) findViewById(yqb.view_audio_record__tv_click_cancel);
        this.M0 = textView;
        findViewById(yqb.view_audio_record__duration_panel);
        View viewFindViewById = findViewById(yqb.view_audio_record__static_circle);
        this.O0 = viewFindViewById;
        this.P0 = findViewById(yqb.view_audio_record__audio_circle);
        View viewFindViewById2 = findViewById(yqb.view_audio_record__slide_panel);
        ImageView imageView = (ImageView) findViewById(yqb.view_audio_record__im_arrow);
        this.Q0 = imageView;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setAutoMirrored(true);
        }
        this.R0 = findViewById(yqb.view_audio_record__root_panel);
        at7.i(viewFindViewById2, new f5(1, this));
        at7.i(viewFindViewById, new f5(1, this));
        at7.i(textView, new f5(1, this));
        onThemeChanged(km4.y0.r(this));
    }

    private int getStaticCircleSize() {
        int width = this.O0.getWidth();
        return width == 0 ? getResources().getDimensionPixelSize(mmb.audio_record_static_circle_size) : width;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        avf avfVarD = km4.y0.r(this).a().d();
        nge ngeVar = nte.k;
        TextView textView = this.K0;
        ngeVar.b(textView, yq4.b);
        textView.setTextColor(pdaVar.getText().e);
        this.N0.setColorFilter(pdaVar.getIcon().b);
        this.O0.setBackground(swb.H(-16745729, null, null));
        r7e r7eVar = wce.a0;
        this.P0.setBackground(swb.H(Integer.valueOf(n1g.c0(-16745729, 0.2f)), null, null));
        js.D(this.Q0.getDrawable(), pdaVar.getText().f);
        nge ngeVar2 = nte.o;
        TextView textView2 = this.L0;
        ngeVar2.b(textView2, yq4.b);
        textView2.setTextColor(pdaVar.getText().f);
        TextView textView3 = this.M0;
        ngeVar2.b(textView3, yq4.b);
        textView3.setTextColor(pdaVar.getText().b);
        this.R0.setBackgroundColor(avfVarD.a.a);
    }

    public void setListener(o50 o50Var) {
    }
}
