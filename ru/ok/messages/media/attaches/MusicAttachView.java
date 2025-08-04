package ru.ok.messages.media.attaches;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.a20;
import defpackage.at7;
import defpackage.eaf;
import defpackage.eq6;
import defpackage.fja;
import defpackage.fn4;
import defpackage.jlc;
import defpackage.js;
import defpackage.n1g;
import defpackage.pa9;
import defpackage.pgc;
import defpackage.qa9;
import defpackage.r7e;
import defpackage.swb;
import defpackage.u10;
import defpackage.wce;
import defpackage.y66;
import defpackage.yqb;
import defpackage.zg4;
import defpackage.zhc;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public class MusicAttachView extends RelativeLayout implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, pa9 {
    public final zg4 a;
    public final AppCompatTextView b;
    public final AppCompatTextView c;
    public final AppCompatTextView o;
    public final SimpleDraweeView w0;
    public final FrameLayout x0;
    public final wce y0;
    public final qa9 z0;

    public MusicAttachView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        getContext();
        zg4 zg4VarB = zg4.b();
        this.a = zg4VarB;
        int i = zg4VarB.i;
        WeakHashMap weakHashMap = eaf.a;
        setPaddingRelative(i, 0, i, 0);
        this.z0 = new qa9(this);
        Context context2 = getContext();
        r7e r7eVar = wce.a0;
        this.y0 = fja.E(context2);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.x0 = frameLayout;
        frameLayout.setOnClickListener(this);
        this.x0.setId(yqb.view_music_attach__ll_play);
        int i2 = this.a.w;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        zg4 zg4Var = this.a;
        layoutParams.topMargin = zg4Var.b;
        layoutParams.setMarginEnd(zg4Var.h);
        addView(this.x0, layoutParams);
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
        this.w0 = simpleDraweeView;
        ((y66) simpleDraweeView.getHierarchy()).h(jlc.g);
        y66 y66Var = (y66) this.w0.getHierarchy();
        pgc pgcVar = new pgc();
        pgcVar.b = true;
        y66Var.n(pgcVar);
        this.x0.addView(this.w0, new FrameLayout.LayoutParams(-1, -1));
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.o = appCompatTextView;
        appCompatTextView.setId(yqb.view_music_attach__tv_name);
        this.o.setTypeface(Typeface.create("sans-serif", 0));
        this.o.setMaxLines(1);
        this.o.setTextSize(0, this.a.I);
        AppCompatTextView appCompatTextView2 = this.o;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        appCompatTextView2.setEllipsize(truncateAt);
        this.o.setTextColor(this.y0.F);
        this.o.setGravity(8388611);
        this.o.setIncludeFontPadding(false);
        this.o.setTextAlignment(5);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(1, yqb.view_music_attach__ll_play);
        layoutParams2.addRule(17, yqb.view_music_attach__ll_play);
        layoutParams2.addRule(10, -1);
        this.o.setPaddingRelative(0, 0, this.a.e, 0);
        addView(this.o, layoutParams2);
        AppCompatTextView appCompatTextView3 = new AppCompatTextView(getContext(), null);
        this.c = appCompatTextView3;
        appCompatTextView3.setId(yqb.view_music_attach__tv_artist);
        this.c.setTypeface(Typeface.create("sans-serif", 0));
        this.c.setMaxLines(1);
        this.c.setTextSize(0, this.a.I);
        this.c.setEllipsize(truncateAt);
        this.c.setTextColor(this.y0.v);
        this.c.setIncludeFontPadding(false);
        at7.h(this.c, this.a.b);
        this.c.setTextAlignment(5);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(1, yqb.view_music_attach__ll_play);
        layoutParams3.addRule(17, yqb.view_music_attach__ll_play);
        layoutParams3.addRule(3, yqb.view_music_attach__tv_name);
        addView(this.c, layoutParams3);
        AppCompatTextView appCompatTextView4 = new AppCompatTextView(getContext(), null);
        this.b = appCompatTextView4;
        appCompatTextView4.setTextSize(0, this.a.H);
        this.b.setTextColor(this.y0.v);
        this.b.setGravity(17);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, this.a.m);
        layoutParams4.addRule(1, yqb.view_music_attach__ll_play);
        layoutParams4.addRule(17, yqb.view_music_attach__ll_play);
        layoutParams4.addRule(3, yqb.view_music_attach__tv_artist);
        addView(this.b, layoutParams4);
    }

    private Drawable getPlayPauseSelector() {
        return swb.Q(swb.H(Integer.valueOf(this.y0.q), null, null), swb.H(Integer.valueOf(n1g.c0(this.y0.q, 0.8f)), null, null), null);
    }

    @Override // defpackage.pa9
    public final void g() {
        if (!(this.x0.getForeground() instanceof u10)) {
            this.x0.setForeground(new u10(getContext()));
        }
        this.x0.getForeground().setLevel(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qa9 qa9Var = this.z0;
        getContext();
        qa9Var.a();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == yqb.view_music_attach__ll_play) {
            this.z0.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.z0.g = true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        this.z0.getClass();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        this.z0.e = true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        qa9 qa9Var = this.z0;
        seekBar.getProgress();
        qa9Var.getClass();
        at7.Q(new eq6(15, qa9Var), 500L);
    }

    public void setArtistName(CharSequence charSequence) {
        this.c.setVisibility(0);
        this.c.setText(charSequence);
    }

    public void setDurationText(String str) {
        this.b.setText(str);
    }

    public void setListener(a20 a20Var) {
        this.z0.getClass();
    }

    public void setPlayButtonPauseSelector(boolean z) {
        Drawable playPauseSelector = getPlayPauseSelector();
        this.x0.setForeground(new fn4(playPauseSelector, js.q(zhc.R, this.y0.s, getContext())));
    }

    public void setPlayButtonPlaySelector(boolean z) {
        Drawable playPauseSelector = getPlayPauseSelector();
        this.x0.setForeground(new fn4(playPauseSelector, js.q(zhc.U, this.y0.s, getContext())));
    }

    public void setPlayButtonPreview(String str) {
        if (TextUtils.isEmpty(str)) {
            this.w0.setController(null);
        } else {
            this.w0.setImageURI(str);
        }
    }

    public void setTrackName(CharSequence charSequence) {
        this.o.setText(charSequence);
    }
}
