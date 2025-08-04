package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import defpackage.e07;
import defpackage.e97;
import defpackage.gya;
import defpackage.jw1;
import defpackage.mw1;
import defpackage.mze;
import defpackage.rw3;
import defpackage.tw3;
import defpackage.x1e;
import defpackage.zpf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SubtitleView extends FrameLayout implements gya {
    public x1e A0;
    public View B0;
    public List a;
    public mw1 b;
    public int c;
    public float o;
    public float w0;
    public boolean x0;
    public boolean y0;
    public int z0;

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = Collections.emptyList();
        this.b = mw1.g;
        this.c = 0;
        this.o = 0.0533f;
        this.w0 = 0.08f;
        this.x0 = true;
        this.y0 = true;
        jw1 jw1Var = new jw1(context);
        this.A0 = jw1Var;
        this.B0 = jw1Var;
        addView(jw1Var);
        this.z0 = 1;
    }

    private List<tw3> getCuesWithStylingPreferencesApplied() {
        if (this.x0 && this.y0) {
            return this.a;
        }
        ArrayList arrayList = new ArrayList(this.a.size());
        for (int i = 0; i < this.a.size(); i++) {
            rw3 rw3VarA = ((tw3) this.a.get(i)).a();
            if (!this.x0) {
                rw3VarA.n = false;
                CharSequence charSequence = rw3VarA.a;
                if (charSequence instanceof Spanned) {
                    if (!(charSequence instanceof Spannable)) {
                        rw3VarA.a = SpannableString.valueOf(charSequence);
                    }
                    CharSequence charSequence2 = rw3VarA.a;
                    charSequence2.getClass();
                    Spannable spannable = (Spannable) charSequence2;
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        if (!(obj instanceof e97)) {
                            spannable.removeSpan(obj);
                        }
                    }
                }
                e07.J(rw3VarA);
            } else if (!this.y0) {
                e07.J(rw3VarA);
            }
            arrayList.add(rw3VarA.a());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (mze.a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private mw1 getUserCaptionStyle() {
        CaptioningManager captioningManager;
        mw1 mw1Var;
        int i = mze.a;
        mw1 mw1Var2 = mw1.g;
        if (i < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return mw1Var2;
        }
        CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
        if (i >= 21) {
            mw1Var = new mw1(userStyle.hasForegroundColor() ? userStyle.foregroundColor : -1, userStyle.hasBackgroundColor() ? userStyle.backgroundColor : -16777216, userStyle.hasWindowColor() ? userStyle.windowColor : 0, userStyle.hasEdgeType() ? userStyle.edgeType : 0, userStyle.hasEdgeColor() ? userStyle.edgeColor : -1, userStyle.getTypeface());
        } else {
            mw1Var = new mw1(userStyle.foregroundColor, userStyle.backgroundColor, 0, userStyle.edgeType, userStyle.edgeColor, userStyle.getTypeface());
        }
        return mw1Var;
    }

    private <T extends View & x1e> void setView(T t) {
        removeView(this.B0);
        View view = this.B0;
        if (view instanceof zpf) {
            ((zpf) view).b.destroy();
        }
        this.B0 = t;
        this.A0 = t;
        addView(t);
    }

    public final void a() {
        this.A0.a(getCuesWithStylingPreferencesApplied(), this.b, this.o, this.c, this.w0);
    }

    @Override // defpackage.gya
    public final void k(List list) {
        setCues(list);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.y0 = z;
        a();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.x0 = z;
        a();
    }

    public void setBottomPaddingFraction(float f) {
        this.w0 = f;
        a();
    }

    public void setCues(List<tw3> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.a = list;
        a();
    }

    public void setFractionalTextSize(float f) {
        this.c = 0;
        this.o = f;
        a();
    }

    public void setStyle(mw1 mw1Var) {
        this.b = mw1Var;
        a();
    }

    public void setViewType(int i) {
        if (this.z0 == i) {
            return;
        }
        if (i == 1) {
            setView(new jw1(getContext()));
        } else {
            if (i != 2) {
                throw new IllegalArgumentException();
            }
            setView(new zpf(getContext()));
        }
        this.z0 = i;
    }
}
