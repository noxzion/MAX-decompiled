package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class kh3 extends ConstraintLayout implements mhe {
    public static final /* synthetic */ k77[] l1 = {new hc9(kh3.class, "isSelectionEnabled", "isSelectionEnabled()Z"), c3d.g(m7c.a, kh3.class, "isContactSelected", "isContactSelected()Z"), new hc9(kh3.class, "customTheme", "getCustomTheme()Lone/me/sdk/design/OneMeTheme;"), new hc9(kh3.class, "callButtonMode", "getCallButtonMode()Lone/me/common/contact/ContactCellView$Companion$CallButtonMode;")};
    public final mz9 K0;
    public final AppCompatTextView L0;
    public final t97 M0;
    public final t97 N0;
    public final t97 O0;
    public final t97 P0;
    public final t97 Q0;
    public final t97 R0;
    public final t97 S0;
    public final t97 T0;
    public final t97 U0;
    public final jh3 V0;
    public final jh3 W0;
    public final jh3 X0;
    public final jh3 Y0;
    public final t97 Z0;
    public final t97 a1;
    public final ebc b1;
    public final t97 c1;
    public final t97 d1;
    public final ebc e1;
    public final ebc f1;
    public final t97 g1;
    public final t97 h1;
    public final t97 i1;
    public final int j1;
    public int k1;

    public kh3(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        mz9 mz9Var = new mz9(context);
        mz9Var.setId(qhc.z);
        mz9Var.setAvatarShape(dz9.a);
        this.K0 = mz9Var;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(qhc.E);
        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
        appCompatTextView.setTextColor(km4.y0.r(appCompatTextView).getText().e);
        nte.i.b(appCompatTextView, yq4.b);
        appCompatTextView.setSingleLine();
        this.L0 = appCompatTextView;
        final int i = 0;
        this.M0 = ez3.O(3, new s16() { // from class: hh3
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                        appCompatTextView2.setId(qhc.D);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setSingleLine();
                        appCompatTextView2.setTextColor(km4.y0.r(appCompatTextView2).getText().f);
                        nte.l.b(appCompatTextView2, yq4.b);
                        this.addView(appCompatTextView2, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return appCompatTextView2;
                    case 1:
                        TextView textView = new TextView(context);
                        textView.setId(qhc.x);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        textView.setSingleLine();
                        textView.setTextColor(km4.y0.r(textView).getText().f);
                        nte.p.b(textView, yq4.b);
                        this.addView(textView, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return textView;
                    case 2:
                        ImageView imageView = new ImageView(context);
                        imageView.setId(qhc.C);
                        km4.y0.r(imageView);
                        imageView.setImageTintList(ColorStateList.valueOf(-1));
                        float f = 40;
                        this.addView(imageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        return imageView;
                    case 3:
                        OneMeButton oneMeButton = new OneMeButton(context, null);
                        oneMeButton.setId(qhc.A);
                        oneMeButton.setSize(v0a.b);
                        oneMeButton.setMode(u0a.o);
                        oneMeButton.setAppearance(s0a.a);
                        this.addView(oneMeButton, new re3(-2, -2));
                        return oneMeButton;
                    case 4:
                        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
                        appCompatImageView.setId(qhc.L);
                        appCompatImageView.setImageResource(snb.videocam_outline_24);
                        kh3 kh3Var = this;
                        pda customTheme = kh3Var.getCustomTheme();
                        if (customTheme == null) {
                            customTheme = km4.y0.r(appCompatImageView);
                        }
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(customTheme.getIcon().f));
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        int i2 = customTheme.c().a.b;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i2), null, shapeDrawable));
                        float f2 = 40;
                        kh3Var.addView(appCompatImageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView;
                    case 5:
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, null);
                        appCompatImageView2.setId(qhc.y);
                        appCompatImageView2.setImageResource(snb.ic_audio_call_type_24);
                        kh3 kh3Var2 = this;
                        pda customTheme2 = kh3Var2.getCustomTheme();
                        if (customTheme2 == null) {
                            customTheme2 = km4.y0.r(appCompatImageView2);
                        }
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(customTheme2.getIcon().f));
                        int iX2 = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX2, iX2, iX2, iX2);
                        int i3 = customTheme2.c().a.b;
                        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                        shapeDrawable2.getPaint().setColor(-1);
                        appCompatImageView2.setBackground(new RippleDrawable(ColorStateList.valueOf(i3), null, shapeDrawable2));
                        float f3 = 40;
                        kh3Var2.addView(appCompatImageView2, new re3(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView2;
                    default:
                        return kh3.w(context, this);
                }
            }
        });
        final int i2 = 1;
        this.N0 = ez3.O(3, new s16() { // from class: hh3
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                        appCompatTextView2.setId(qhc.D);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setSingleLine();
                        appCompatTextView2.setTextColor(km4.y0.r(appCompatTextView2).getText().f);
                        nte.l.b(appCompatTextView2, yq4.b);
                        this.addView(appCompatTextView2, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return appCompatTextView2;
                    case 1:
                        TextView textView = new TextView(context);
                        textView.setId(qhc.x);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        textView.setSingleLine();
                        textView.setTextColor(km4.y0.r(textView).getText().f);
                        nte.p.b(textView, yq4.b);
                        this.addView(textView, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return textView;
                    case 2:
                        ImageView imageView = new ImageView(context);
                        imageView.setId(qhc.C);
                        km4.y0.r(imageView);
                        imageView.setImageTintList(ColorStateList.valueOf(-1));
                        float f = 40;
                        this.addView(imageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        return imageView;
                    case 3:
                        OneMeButton oneMeButton = new OneMeButton(context, null);
                        oneMeButton.setId(qhc.A);
                        oneMeButton.setSize(v0a.b);
                        oneMeButton.setMode(u0a.o);
                        oneMeButton.setAppearance(s0a.a);
                        this.addView(oneMeButton, new re3(-2, -2));
                        return oneMeButton;
                    case 4:
                        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
                        appCompatImageView.setId(qhc.L);
                        appCompatImageView.setImageResource(snb.videocam_outline_24);
                        kh3 kh3Var = this;
                        pda customTheme = kh3Var.getCustomTheme();
                        if (customTheme == null) {
                            customTheme = km4.y0.r(appCompatImageView);
                        }
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(customTheme.getIcon().f));
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        int i22 = customTheme.c().a.b;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i22), null, shapeDrawable));
                        float f2 = 40;
                        kh3Var.addView(appCompatImageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView;
                    case 5:
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, null);
                        appCompatImageView2.setId(qhc.y);
                        appCompatImageView2.setImageResource(snb.ic_audio_call_type_24);
                        kh3 kh3Var2 = this;
                        pda customTheme2 = kh3Var2.getCustomTheme();
                        if (customTheme2 == null) {
                            customTheme2 = km4.y0.r(appCompatImageView2);
                        }
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(customTheme2.getIcon().f));
                        int iX2 = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX2, iX2, iX2, iX2);
                        int i3 = customTheme2.c().a.b;
                        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                        shapeDrawable2.getPaint().setColor(-1);
                        appCompatImageView2.setBackground(new RippleDrawable(ColorStateList.valueOf(i3), null, shapeDrawable2));
                        float f3 = 40;
                        kh3Var2.addView(appCompatImageView2, new re3(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView2;
                    default:
                        return kh3.w(context, this);
                }
            }
        });
        final int i3 = 2;
        this.O0 = ez3.O(3, new s16() { // from class: hh3
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                        appCompatTextView2.setId(qhc.D);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setSingleLine();
                        appCompatTextView2.setTextColor(km4.y0.r(appCompatTextView2).getText().f);
                        nte.l.b(appCompatTextView2, yq4.b);
                        this.addView(appCompatTextView2, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return appCompatTextView2;
                    case 1:
                        TextView textView = new TextView(context);
                        textView.setId(qhc.x);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        textView.setSingleLine();
                        textView.setTextColor(km4.y0.r(textView).getText().f);
                        nte.p.b(textView, yq4.b);
                        this.addView(textView, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return textView;
                    case 2:
                        ImageView imageView = new ImageView(context);
                        imageView.setId(qhc.C);
                        km4.y0.r(imageView);
                        imageView.setImageTintList(ColorStateList.valueOf(-1));
                        float f = 40;
                        this.addView(imageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        return imageView;
                    case 3:
                        OneMeButton oneMeButton = new OneMeButton(context, null);
                        oneMeButton.setId(qhc.A);
                        oneMeButton.setSize(v0a.b);
                        oneMeButton.setMode(u0a.o);
                        oneMeButton.setAppearance(s0a.a);
                        this.addView(oneMeButton, new re3(-2, -2));
                        return oneMeButton;
                    case 4:
                        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
                        appCompatImageView.setId(qhc.L);
                        appCompatImageView.setImageResource(snb.videocam_outline_24);
                        kh3 kh3Var = this;
                        pda customTheme = kh3Var.getCustomTheme();
                        if (customTheme == null) {
                            customTheme = km4.y0.r(appCompatImageView);
                        }
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(customTheme.getIcon().f));
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        int i22 = customTheme.c().a.b;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i22), null, shapeDrawable));
                        float f2 = 40;
                        kh3Var.addView(appCompatImageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView;
                    case 5:
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, null);
                        appCompatImageView2.setId(qhc.y);
                        appCompatImageView2.setImageResource(snb.ic_audio_call_type_24);
                        kh3 kh3Var2 = this;
                        pda customTheme2 = kh3Var2.getCustomTheme();
                        if (customTheme2 == null) {
                            customTheme2 = km4.y0.r(appCompatImageView2);
                        }
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(customTheme2.getIcon().f));
                        int iX2 = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX2, iX2, iX2, iX2);
                        int i32 = customTheme2.c().a.b;
                        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                        shapeDrawable2.getPaint().setColor(-1);
                        appCompatImageView2.setBackground(new RippleDrawable(ColorStateList.valueOf(i32), null, shapeDrawable2));
                        float f3 = 40;
                        kh3Var2.addView(appCompatImageView2, new re3(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView2;
                    default:
                        return kh3.w(context, this);
                }
            }
        });
        final int i4 = 3;
        this.P0 = ez3.O(3, new s16() { // from class: hh3
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                        appCompatTextView2.setId(qhc.D);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setSingleLine();
                        appCompatTextView2.setTextColor(km4.y0.r(appCompatTextView2).getText().f);
                        nte.l.b(appCompatTextView2, yq4.b);
                        this.addView(appCompatTextView2, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return appCompatTextView2;
                    case 1:
                        TextView textView = new TextView(context);
                        textView.setId(qhc.x);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        textView.setSingleLine();
                        textView.setTextColor(km4.y0.r(textView).getText().f);
                        nte.p.b(textView, yq4.b);
                        this.addView(textView, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return textView;
                    case 2:
                        ImageView imageView = new ImageView(context);
                        imageView.setId(qhc.C);
                        km4.y0.r(imageView);
                        imageView.setImageTintList(ColorStateList.valueOf(-1));
                        float f = 40;
                        this.addView(imageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        return imageView;
                    case 3:
                        OneMeButton oneMeButton = new OneMeButton(context, null);
                        oneMeButton.setId(qhc.A);
                        oneMeButton.setSize(v0a.b);
                        oneMeButton.setMode(u0a.o);
                        oneMeButton.setAppearance(s0a.a);
                        this.addView(oneMeButton, new re3(-2, -2));
                        return oneMeButton;
                    case 4:
                        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
                        appCompatImageView.setId(qhc.L);
                        appCompatImageView.setImageResource(snb.videocam_outline_24);
                        kh3 kh3Var = this;
                        pda customTheme = kh3Var.getCustomTheme();
                        if (customTheme == null) {
                            customTheme = km4.y0.r(appCompatImageView);
                        }
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(customTheme.getIcon().f));
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        int i22 = customTheme.c().a.b;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i22), null, shapeDrawable));
                        float f2 = 40;
                        kh3Var.addView(appCompatImageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView;
                    case 5:
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, null);
                        appCompatImageView2.setId(qhc.y);
                        appCompatImageView2.setImageResource(snb.ic_audio_call_type_24);
                        kh3 kh3Var2 = this;
                        pda customTheme2 = kh3Var2.getCustomTheme();
                        if (customTheme2 == null) {
                            customTheme2 = km4.y0.r(appCompatImageView2);
                        }
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(customTheme2.getIcon().f));
                        int iX2 = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX2, iX2, iX2, iX2);
                        int i32 = customTheme2.c().a.b;
                        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                        shapeDrawable2.getPaint().setColor(-1);
                        appCompatImageView2.setBackground(new RippleDrawable(ColorStateList.valueOf(i32), null, shapeDrawable2));
                        float f3 = 40;
                        kh3Var2.addView(appCompatImageView2, new re3(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView2;
                    default:
                        return kh3.w(context, this);
                }
            }
        });
        final int i5 = 4;
        this.Q0 = ez3.O(3, new s16() { // from class: hh3
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                        appCompatTextView2.setId(qhc.D);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setSingleLine();
                        appCompatTextView2.setTextColor(km4.y0.r(appCompatTextView2).getText().f);
                        nte.l.b(appCompatTextView2, yq4.b);
                        this.addView(appCompatTextView2, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return appCompatTextView2;
                    case 1:
                        TextView textView = new TextView(context);
                        textView.setId(qhc.x);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        textView.setSingleLine();
                        textView.setTextColor(km4.y0.r(textView).getText().f);
                        nte.p.b(textView, yq4.b);
                        this.addView(textView, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return textView;
                    case 2:
                        ImageView imageView = new ImageView(context);
                        imageView.setId(qhc.C);
                        km4.y0.r(imageView);
                        imageView.setImageTintList(ColorStateList.valueOf(-1));
                        float f = 40;
                        this.addView(imageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        return imageView;
                    case 3:
                        OneMeButton oneMeButton = new OneMeButton(context, null);
                        oneMeButton.setId(qhc.A);
                        oneMeButton.setSize(v0a.b);
                        oneMeButton.setMode(u0a.o);
                        oneMeButton.setAppearance(s0a.a);
                        this.addView(oneMeButton, new re3(-2, -2));
                        return oneMeButton;
                    case 4:
                        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
                        appCompatImageView.setId(qhc.L);
                        appCompatImageView.setImageResource(snb.videocam_outline_24);
                        kh3 kh3Var = this;
                        pda customTheme = kh3Var.getCustomTheme();
                        if (customTheme == null) {
                            customTheme = km4.y0.r(appCompatImageView);
                        }
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(customTheme.getIcon().f));
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        int i22 = customTheme.c().a.b;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i22), null, shapeDrawable));
                        float f2 = 40;
                        kh3Var.addView(appCompatImageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView;
                    case 5:
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, null);
                        appCompatImageView2.setId(qhc.y);
                        appCompatImageView2.setImageResource(snb.ic_audio_call_type_24);
                        kh3 kh3Var2 = this;
                        pda customTheme2 = kh3Var2.getCustomTheme();
                        if (customTheme2 == null) {
                            customTheme2 = km4.y0.r(appCompatImageView2);
                        }
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(customTheme2.getIcon().f));
                        int iX2 = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX2, iX2, iX2, iX2);
                        int i32 = customTheme2.c().a.b;
                        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                        shapeDrawable2.getPaint().setColor(-1);
                        appCompatImageView2.setBackground(new RippleDrawable(ColorStateList.valueOf(i32), null, shapeDrawable2));
                        float f3 = 40;
                        kh3Var2.addView(appCompatImageView2, new re3(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView2;
                    default:
                        return kh3.w(context, this);
                }
            }
        });
        final int i6 = 5;
        this.R0 = ez3.O(3, new s16() { // from class: hh3
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                        appCompatTextView2.setId(qhc.D);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setSingleLine();
                        appCompatTextView2.setTextColor(km4.y0.r(appCompatTextView2).getText().f);
                        nte.l.b(appCompatTextView2, yq4.b);
                        this.addView(appCompatTextView2, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return appCompatTextView2;
                    case 1:
                        TextView textView = new TextView(context);
                        textView.setId(qhc.x);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        textView.setSingleLine();
                        textView.setTextColor(km4.y0.r(textView).getText().f);
                        nte.p.b(textView, yq4.b);
                        this.addView(textView, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return textView;
                    case 2:
                        ImageView imageView = new ImageView(context);
                        imageView.setId(qhc.C);
                        km4.y0.r(imageView);
                        imageView.setImageTintList(ColorStateList.valueOf(-1));
                        float f = 40;
                        this.addView(imageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        return imageView;
                    case 3:
                        OneMeButton oneMeButton = new OneMeButton(context, null);
                        oneMeButton.setId(qhc.A);
                        oneMeButton.setSize(v0a.b);
                        oneMeButton.setMode(u0a.o);
                        oneMeButton.setAppearance(s0a.a);
                        this.addView(oneMeButton, new re3(-2, -2));
                        return oneMeButton;
                    case 4:
                        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
                        appCompatImageView.setId(qhc.L);
                        appCompatImageView.setImageResource(snb.videocam_outline_24);
                        kh3 kh3Var = this;
                        pda customTheme = kh3Var.getCustomTheme();
                        if (customTheme == null) {
                            customTheme = km4.y0.r(appCompatImageView);
                        }
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(customTheme.getIcon().f));
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        int i22 = customTheme.c().a.b;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i22), null, shapeDrawable));
                        float f2 = 40;
                        kh3Var.addView(appCompatImageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView;
                    case 5:
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, null);
                        appCompatImageView2.setId(qhc.y);
                        appCompatImageView2.setImageResource(snb.ic_audio_call_type_24);
                        kh3 kh3Var2 = this;
                        pda customTheme2 = kh3Var2.getCustomTheme();
                        if (customTheme2 == null) {
                            customTheme2 = km4.y0.r(appCompatImageView2);
                        }
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(customTheme2.getIcon().f));
                        int iX2 = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX2, iX2, iX2, iX2);
                        int i32 = customTheme2.c().a.b;
                        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                        shapeDrawable2.getPaint().setColor(-1);
                        appCompatImageView2.setBackground(new RippleDrawable(ColorStateList.valueOf(i32), null, shapeDrawable2));
                        float f3 = 40;
                        kh3Var2.addView(appCompatImageView2, new re3(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView2;
                    default:
                        return kh3.w(context, this);
                }
            }
        });
        this.S0 = ez3.O(3, new cc3(context, 1));
        final int i7 = 6;
        this.T0 = ez3.O(3, new s16() { // from class: hh3
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                        appCompatTextView2.setId(qhc.D);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setSingleLine();
                        appCompatTextView2.setTextColor(km4.y0.r(appCompatTextView2).getText().f);
                        nte.l.b(appCompatTextView2, yq4.b);
                        this.addView(appCompatTextView2, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return appCompatTextView2;
                    case 1:
                        TextView textView = new TextView(context);
                        textView.setId(qhc.x);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        textView.setSingleLine();
                        textView.setTextColor(km4.y0.r(textView).getText().f);
                        nte.p.b(textView, yq4.b);
                        this.addView(textView, new re3(0, a24.X(20 * dh4.c().getDisplayMetrics().density)));
                        return textView;
                    case 2:
                        ImageView imageView = new ImageView(context);
                        imageView.setId(qhc.C);
                        km4.y0.r(imageView);
                        imageView.setImageTintList(ColorStateList.valueOf(-1));
                        float f = 40;
                        this.addView(imageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        return imageView;
                    case 3:
                        OneMeButton oneMeButton = new OneMeButton(context, null);
                        oneMeButton.setId(qhc.A);
                        oneMeButton.setSize(v0a.b);
                        oneMeButton.setMode(u0a.o);
                        oneMeButton.setAppearance(s0a.a);
                        this.addView(oneMeButton, new re3(-2, -2));
                        return oneMeButton;
                    case 4:
                        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
                        appCompatImageView.setId(qhc.L);
                        appCompatImageView.setImageResource(snb.videocam_outline_24);
                        kh3 kh3Var = this;
                        pda customTheme = kh3Var.getCustomTheme();
                        if (customTheme == null) {
                            customTheme = km4.y0.r(appCompatImageView);
                        }
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(customTheme.getIcon().f));
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        int i22 = customTheme.c().a.b;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i22), null, shapeDrawable));
                        float f2 = 40;
                        kh3Var.addView(appCompatImageView, new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView;
                    case 5:
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, null);
                        appCompatImageView2.setId(qhc.y);
                        appCompatImageView2.setImageResource(snb.ic_audio_call_type_24);
                        kh3 kh3Var2 = this;
                        pda customTheme2 = kh3Var2.getCustomTheme();
                        if (customTheme2 == null) {
                            customTheme2 = km4.y0.r(appCompatImageView2);
                        }
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(customTheme2.getIcon().f));
                        int iX2 = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX2, iX2, iX2, iX2);
                        int i32 = customTheme2.c().a.b;
                        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                        shapeDrawable2.getPaint().setColor(-1);
                        appCompatImageView2.setBackground(new RippleDrawable(ColorStateList.valueOf(i32), null, shapeDrawable2));
                        float f3 = 40;
                        kh3Var2.addView(appCompatImageView2, new re3(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)));
                        return appCompatImageView2;
                    default:
                        return kh3.w(context, this);
                }
            }
        });
        this.U0 = ez3.O(3, new nl1(19, this));
        this.V0 = new jh3(this, 0);
        this.W0 = new jh3(this, 1);
        this.X0 = new jh3(this, 2);
        this.Y0 = new jh3(this, 3);
        this.Z0 = ez3.O(3, new vz0(0, this, kh3.class, "linesWithCallButtons", "linesWithCallButtons()Landroidx/constraintlayout/widget/ConstraintSet;", 0, 15));
        this.a1 = ez3.O(3, new vz0(0, this, kh3.class, "lineWithCallButtons", "lineWithCallButtons()Landroidx/constraintlayout/widget/ConstraintSet;", 0, 11));
        this.b1 = bm3.C(new vz0(0, this, kh3.class, "singleLineWithoutButton", "singleLineWithoutButton()Landroidx/constraintlayout/widget/ConstraintSet;", 0, 13));
        this.c1 = ez3.O(3, new vz0(0, this, kh3.class, "singleLineWithButton", "singleLineWithButton()Landroidx/constraintlayout/widget/ConstraintSet;", 0, 10));
        this.d1 = ez3.O(3, new vz0(0, this, kh3.class, "singleLineWithoutAvatar", "singleLineWithoutAvatar()Landroidx/constraintlayout/widget/ConstraintSet;", 0, 12));
        this.e1 = bm3.C(new vz0(0, this, kh3.class, "twoLineWithoutButton", "twoLineWithoutButton()Landroidx/constraintlayout/widget/ConstraintSet;", 0, 17));
        this.f1 = bm3.C(new vz0(0, this, kh3.class, "twoLineWithoutButtonWithBigAvatar", "twoLineWithoutButtonWithBigAvatar()Landroidx/constraintlayout/widget/ConstraintSet;", 0, 18));
        this.g1 = ez3.O(3, new vz0(0, this, kh3.class, "twoLineWithButton", "twoLineWithButton()Landroidx/constraintlayout/widget/ConstraintSet;", 0, 14));
        this.h1 = ez3.O(3, new vz0(0, this, kh3.class, "twoLineWithoutAvatar", "twoLineWithoutAvatar()Landroidx/constraintlayout/widget/ConstraintSet;", 0, 16));
        this.i1 = ez3.O(3, new vz0(0, this, kh3.class, "allWithRadioButton", "allWithRadioButton()Landroidx/constraintlayout/widget/ConstraintSet;", 0, 19));
        int iX = a24.X(40 * dh4.c().getDisplayMetrics().density);
        this.j1 = iX;
        int iX2 = a24.X(60 * dh4.c().getDisplayMetrics().density);
        this.k1 = iX;
        float f = 12;
        float f2 = 6;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        addView(mz9Var, new re3(iX, iX));
        re3 re3Var = new re3(-2, a24.X(20 * dh4.c().getDisplayMetrics().density));
        re3Var.E = 0.0f;
        addView(appCompatTextView, re3Var);
        setLayoutParams(new re3(-1, iX2));
        K();
    }

    public static final bf3 A(kh3 kh3Var) {
        kh3Var.getClass();
        bf3 bf3Var = new bf3();
        bf3Var.c(kh3Var);
        mz9 mz9Var = kh3Var.K0;
        int id = mz9Var.getId();
        bf3Var.d(id, 3, 0, 3);
        bf3Var.d(id, 4, 0, 4);
        bf3Var.d(id, 6, 0, 6);
        AppCompatTextView appCompatTextView = kh3Var.L0;
        int id2 = appCompatTextView.getId();
        bf3Var.d(id2, 3, 0, 3);
        bf3Var.d(id2, 4, kh3Var.getMessageView().getId(), 3);
        bf3Var.d(id2, 6, mz9Var.getId(), 7);
        float f = 12;
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 6, id2, 4));
        bf3Var.d(id2, 7, kh3Var.getButtonAudioCallView().getId(), 6);
        new hw9(bf3Var, 7, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        bf3Var.g(id2).d.l0 = true;
        int id3 = kh3Var.getMessageView().getId();
        bf3Var.d(id3, 3, appCompatTextView.getId(), 4);
        hr1.q(2, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 3, id3, 4));
        bf3Var.d(id3, 4, 0, 4);
        bf3Var.d(id3, 6, mz9Var.getId(), 7);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 6, id3, 4));
        bf3Var.d(id3, 7, kh3Var.getButtonAudioCallView().getId(), 6);
        new hw9(bf3Var, 7, id3, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        bf3Var.g(id3).d.l0 = true;
        int id4 = kh3Var.getButtonAudioCallView().getId();
        bf3Var.d(id4, 3, 0, 3);
        bf3Var.d(id4, 4, 0, 4);
        bf3Var.d(id4, 7, kh3Var.getButtonVideoCallView().getId(), 6);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 7, id4, 4));
        int id5 = kh3Var.getButtonVideoCallView().getId();
        bf3Var.d(id5, 3, 0, 3);
        bf3Var.d(id5, 4, 0, 4);
        bf3Var.d(id5, 7, 0, 7);
        return bf3Var;
    }

    public static final bf3 B(kh3 kh3Var) {
        kh3Var.getClass();
        bf3 bf3Var = new bf3();
        bf3Var.c(kh3Var);
        mz9 mz9Var = kh3Var.K0;
        int id = mz9Var.getId();
        bf3Var.d(id, 3, 0, 3);
        bf3Var.d(id, 4, 0, 4);
        bf3Var.d(id, 6, 0, 6);
        int id2 = kh3Var.L0.getId();
        bf3Var.d(id2, 3, 0, 3);
        bf3Var.d(id2, 4, 0, 4);
        bf3Var.d(id2, 6, mz9Var.getId(), 7);
        float f = 12;
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 6, id2, 4));
        bf3Var.d(id2, 7, kh3Var.getIconInfoView().getId(), 6);
        new hw9(bf3Var, 7, id2, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
        bf3Var.g(id2).d.l0 = true;
        int id3 = kh3Var.getIconInfoView().getId();
        bf3Var.d(id3, 3, 0, 3);
        bf3Var.d(id3, 4, 0, 4);
        bf3Var.d(id3, 7, kh3Var.getButtonView().getId(), 6);
        int id4 = kh3Var.getButtonView().getId();
        bf3Var.d(id4, 3, 0, 3);
        bf3Var.d(id4, 4, 0, 4);
        bf3Var.d(id4, 7, 0, 7);
        return bf3Var;
    }

    public static final bf3 C(kh3 kh3Var) {
        kh3Var.getClass();
        bf3 bf3Var = new bf3();
        bf3Var.c(kh3Var);
        mz9 mz9Var = kh3Var.K0;
        int id = mz9Var.getId();
        bf3Var.d(id, 3, 0, 3);
        bf3Var.d(id, 4, 0, 4);
        bf3Var.d(id, 6, 0, 6);
        AppCompatTextView appCompatTextView = kh3Var.L0;
        int id2 = appCompatTextView.getId();
        bf3Var.d(id2, 3, 0, 3);
        bf3Var.d(id2, 4, 0, 4);
        bf3Var.d(id2, 6, mz9Var.getId(), 7);
        float f = 12;
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 6, id2, 4));
        t97 t97Var = kh3Var.N0;
        if (ek8.L(t97Var)) {
            bf3Var.d(id2, 7, kh3Var.getAliasView().getId(), 6);
            hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 7, id2, 4));
        } else {
            bf3Var.d(id2, 7, 0, 7);
            new hw9(bf3Var, 7, id2, 4).e(0);
        }
        bf3Var.g(id2).d.l0 = true;
        if (ek8.L(t97Var)) {
            int id3 = kh3Var.getAliasView().getId();
            bf3Var.d(id3, 3, appCompatTextView.getId(), 3);
            bf3Var.d(id3, 4, appCompatTextView.getId(), 4);
            bf3Var.d(id3, 7, 0, 7);
            new hw9(bf3Var, 7, id3, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
            bf3Var.g(id3).d.l0 = true;
        }
        return bf3Var;
    }

    public static final bf3 F(kh3 kh3Var) {
        kh3Var.getClass();
        bf3 bf3Var = new bf3();
        bf3Var.c(kh3Var);
        mz9 mz9Var = kh3Var.K0;
        int id = mz9Var.getId();
        bf3Var.d(id, 3, 0, 3);
        bf3Var.d(id, 4, 0, 4);
        bf3Var.d(id, 6, 0, 6);
        AppCompatTextView appCompatTextView = kh3Var.L0;
        int id2 = appCompatTextView.getId();
        bf3Var.d(id2, 3, 0, 3);
        bf3Var.d(id2, 4, kh3Var.getMessageView().getId(), 3);
        bf3Var.d(id2, 6, mz9Var.getId(), 7);
        float f = 12;
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 6, id2, 4));
        bf3Var.d(id2, 7, kh3Var.getIconInfoView().getId(), 6);
        new hw9(bf3Var, 7, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        bf3Var.g(id2).d.l0 = true;
        int id3 = kh3Var.getMessageView().getId();
        bf3Var.d(id3, 3, appCompatTextView.getId(), 4);
        hr1.q(2, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 3, id3, 4));
        bf3Var.d(id3, 4, 0, 4);
        bf3Var.d(id3, 6, mz9Var.getId(), 7);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 6, id3, 4));
        bf3Var.d(id3, 7, kh3Var.getIconInfoView().getId(), 6);
        new hw9(bf3Var, 7, id3, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
        bf3Var.g(id3).d.l0 = true;
        int id4 = kh3Var.getIconInfoView().getId();
        bf3Var.d(id4, 3, 0, 3);
        bf3Var.d(id4, 4, 0, 4);
        bf3Var.d(id4, 7, kh3Var.getButtonView().getId(), 6);
        int id5 = kh3Var.getButtonView().getId();
        bf3Var.d(id5, 3, 0, 3);
        bf3Var.d(id5, 4, 0, 4);
        bf3Var.d(id5, 7, 0, 7);
        return bf3Var;
    }

    public static final bf3 G(kh3 kh3Var) {
        kh3Var.getClass();
        bf3 bf3Var = new bf3();
        bf3Var.c(kh3Var);
        AppCompatTextView appCompatTextView = kh3Var.L0;
        int id = appCompatTextView.getId();
        bf3Var.d(id, 3, 0, 3);
        bf3Var.d(id, 4, kh3Var.getMessageView().getId(), 3);
        bf3Var.d(id, 6, 0, 6);
        new hw9(bf3Var, 6, id, 4).e(0);
        bf3Var.d(id, 7, 0, 7);
        new hw9(bf3Var, 7, id, 4).e(0);
        bf3Var.g(id).d.l0 = true;
        int id2 = kh3Var.getMessageView().getId();
        bf3Var.d(id2, 3, appCompatTextView.getId(), 4);
        hr1.q(2, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 3, id2, 4));
        bf3Var.d(id2, 4, 0, 4);
        bf3Var.d(id2, 6, 0, 6);
        new hw9(bf3Var, 6, id2, 4).e(0);
        bf3Var.d(id2, 7, 0, 7);
        new hw9(bf3Var, 7, id2, 4).e(0);
        bf3Var.g(id2).d.l0 = true;
        return bf3Var;
    }

    public static final bf3 I(kh3 kh3Var) {
        kh3Var.getClass();
        bf3 bf3Var = new bf3();
        bf3Var.c(kh3Var);
        mz9 mz9Var = kh3Var.K0;
        int id = mz9Var.getId();
        bf3Var.d(id, 3, 0, 3);
        bf3Var.d(id, 4, 0, 4);
        bf3Var.d(id, 6, 0, 6);
        AppCompatTextView appCompatTextView = kh3Var.L0;
        int id2 = appCompatTextView.getId();
        bf3Var.d(id2, 3, 0, 3);
        bf3Var.d(id2, 4, kh3Var.getMessageView().getId(), 3);
        bf3Var.d(id2, 6, mz9Var.getId(), 7);
        float f = 12;
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 6, id2, 4));
        t97 t97Var = kh3Var.N0;
        if (ek8.L(t97Var)) {
            bf3Var.d(id2, 7, kh3Var.getAliasView().getId(), 6);
            hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 7, id2, 4));
        } else {
            bf3Var.d(id2, 7, 0, 7);
            new hw9(bf3Var, 7, id2, 4).e(0);
        }
        bf3Var.g(id2).d.l0 = true;
        int id3 = kh3Var.getMessageView().getId();
        bf3Var.d(id3, 3, appCompatTextView.getId(), 4);
        hr1.q(2, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 3, id3, 4));
        bf3Var.d(id3, 4, 0, 4);
        bf3Var.d(id3, 6, mz9Var.getId(), 7);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 6, id3, 4));
        bf3Var.d(id3, 7, 0, 7);
        new hw9(bf3Var, 7, id3, 4).e(0);
        bf3Var.g(id3).d.l0 = true;
        if (ek8.L(t97Var)) {
            int id4 = kh3Var.getAliasView().getId();
            bf3Var.d(id4, 3, appCompatTextView.getId(), 3);
            bf3Var.d(id4, 4, kh3Var.getMessageView().getId(), 4);
            bf3Var.d(id4, 7, 0, 7);
            new hw9(bf3Var, 7, id4, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
            bf3Var.g(id4).d.l0 = true;
        }
        return bf3Var;
    }

    public static final bf3 J(kh3 kh3Var) {
        kh3Var.getClass();
        bf3 bf3Var = new bf3();
        bf3Var.c(kh3Var);
        mz9 mz9Var = kh3Var.K0;
        int id = mz9Var.getId();
        bf3Var.d(id, 3, 0, 3);
        bf3Var.d(id, 4, 0, 4);
        bf3Var.d(id, 6, 0, 6);
        bf3Var.g(id).d.b = kh3Var.k1;
        bf3Var.g(id).d.c = kh3Var.k1;
        AppCompatTextView appCompatTextView = kh3Var.L0;
        og0 og0Var = new og0(appCompatTextView.getId(), 4, bf3Var);
        og0Var.G(0);
        og0Var.f(kh3Var.getMessageView().getId());
        float f = 12;
        hr1.q(f, dh4.c().getDisplayMetrics().density, og0Var.C(mz9Var.getId()));
        t97 t97Var = kh3Var.N0;
        if (ek8.L(t97Var)) {
            hr1.q(f, dh4.c().getDisplayMetrics().density, og0Var.q(kh3Var.getAliasView().getId()));
        } else {
            og0Var.p(0).e(0);
        }
        og0Var.h();
        og0Var.I();
        int id2 = kh3Var.getMessageView().getId();
        bf3Var.d(id2, 3, appCompatTextView.getId(), 4);
        hr1.q(2, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 3, id2, 4));
        bf3Var.d(id2, 4, 0, 4);
        bf3Var.d(id2, 6, mz9Var.getId(), 7);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 6, id2, 4));
        bf3Var.d(id2, 7, 0, 7);
        new hw9(bf3Var, 7, id2, 4).e(0);
        bf3Var.g(id2).d.l0 = true;
        if (ek8.L(t97Var)) {
            int id3 = kh3Var.getAliasView().getId();
            bf3Var.d(id3, 3, appCompatTextView.getId(), 3);
            bf3Var.d(id3, 4, kh3Var.getMessageView().getId(), 4);
            bf3Var.d(id3, 7, 0, 7);
            new hw9(bf3Var, 7, id3, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
            bf3Var.g(id3).d.l0 = true;
        }
        return bf3Var;
    }

    public static /* synthetic */ void S(kh3 kh3Var, Integer num, u0a u0aVar, s16 s16Var, int i) {
        if ((i & 2) != 0) {
            u0aVar = u0a.b;
        }
        kh3Var.R(num, u0aVar, s0a.c, s16Var);
    }

    private final TextView getAliasView() {
        return (TextView) this.N0.getValue();
    }

    private final AppCompatImageView getButtonAudioCallView() {
        return (AppCompatImageView) this.R0.getValue();
    }

    private final AppCompatImageView getButtonVideoCallView() {
        return (AppCompatImageView) this.Q0.getValue();
    }

    private final OneMeButton getButtonView() {
        return (OneMeButton) this.P0.getValue();
    }

    private final StateListDrawable getCheckboxDrawable() {
        return (StateListDrawable) this.S0.getValue();
    }

    private final ImageView getIconInfoView() {
        return (ImageView) this.O0.getValue();
    }

    private final TextView getMessageView() {
        return (TextView) this.M0.getValue();
    }

    private final RippleDrawable getRippleDrawable() {
        return (RippleDrawable) this.U0.getValue();
    }

    private final bf3 getSingleLineWithButtonConstraint() {
        return (bf3) this.c1.getValue();
    }

    private final bf3 getSingleLineWithCallButtonConstraint() {
        return (bf3) this.a1.getValue();
    }

    private final bf3 getSingleLineWithoutAvatarConstraint() {
        return (bf3) this.d1.getValue();
    }

    private final bf3 getTwoLineWithButtonConstraint() {
        return (bf3) this.g1.getValue();
    }

    private final bf3 getTwoLineWithCallButtonConstraint() {
        return (bf3) this.Z0.getValue();
    }

    private final bf3 getTwoLineWithoutAvatarConstraint() {
        return (bf3) this.h1.getValue();
    }

    private final bf3 getWithRadioButtonConstraint() {
        return (bf3) this.i1.getValue();
    }

    public static AppCompatCheckBox w(Context context, kh3 kh3Var) {
        AppCompatCheckBox appCompatCheckBox = new AppCompatCheckBox(context, null);
        appCompatCheckBox.setId(qhc.B);
        appCompatCheckBox.setPadding(0, 0, 0, 0);
        appCompatCheckBox.setButtonDrawable((Drawable) null);
        appCompatCheckBox.setBackground(kh3Var.getCheckboxDrawable());
        appCompatCheckBox.setClickable(false);
        float f = 24;
        kh3Var.addView(appCompatCheckBox, new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        return appCompatCheckBox;
    }

    public static final void x(kh3 kh3Var) {
        if (ek8.L(kh3Var.T0)) {
            kh3Var.getWithRadioButtonConstraint().a(kh3Var);
        } else {
            kh3Var.K();
        }
    }

    public static final bf3 y(kh3 kh3Var) {
        kh3Var.getClass();
        bf3 bf3Var = new bf3();
        bf3Var.c(kh3Var);
        mz9 mz9Var = kh3Var.K0;
        int id = mz9Var.getId();
        bf3Var.d(id, 3, 0, 3);
        bf3Var.d(id, 4, 0, 4);
        bf3Var.d(id, 6, 0, 6);
        int id2 = kh3Var.L0.getId();
        bf3Var.d(id2, 3, 0, 3);
        bf3Var.d(id2, 4, 0, 4);
        bf3Var.d(id2, 6, mz9Var.getId(), 7);
        float f = 12;
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 6, id2, 4));
        bf3Var.d(id2, 7, kh3Var.getButtonAudioCallView().getId(), 6);
        new hw9(bf3Var, 7, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        bf3Var.g(id2).d.l0 = true;
        int id3 = kh3Var.getButtonAudioCallView().getId();
        bf3Var.d(id3, 3, 0, 3);
        bf3Var.d(id3, 4, 0, 4);
        bf3Var.d(id3, 7, kh3Var.getButtonVideoCallView().getId(), 6);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3Var, 7, id3, 4));
        int id4 = kh3Var.getButtonVideoCallView().getId();
        bf3Var.d(id4, 3, 0, 3);
        bf3Var.d(id4, 4, 0, 4);
        bf3Var.d(id4, 7, 0, 7);
        return bf3Var;
    }

    public final void K() {
        CharSequence text;
        boolean z = this.K0.getVisibility() == 0;
        boolean z2 = (!ek8.L(this.M0) || (text = getMessageView().getText()) == null || h0e.c0(text)) ? false : true;
        boolean zL = ek8.L(this.P0);
        boolean z3 = ek8.L(this.Q0) || ek8.L(this.R0);
        ((z2 || !z3) ? z3 ? getTwoLineWithCallButtonConstraint() : (z || z2) ? !z ? getTwoLineWithoutAvatarConstraint() : (z2 || zL) ? (z2 || !zL) ? (!z2 || zL || this.k1 == this.j1) ? (!z2 || zL) ? getTwoLineWithButtonConstraint() : (bf3) this.e1.getValue() : (bf3) this.f1.getValue() : getSingleLineWithButtonConstraint() : (bf3) this.b1.getValue() : getSingleLineWithoutAvatarConstraint() : getSingleLineWithCallButtonConstraint()).a(this);
    }

    public final boolean L(String str) {
        return (str == null || str.length() == 0 || getMessageView().getPaint().measureText(str) <= ((float) getMessageView().getMeasuredWidth())) ? false : true;
    }

    public final boolean M(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        AppCompatTextView appCompatTextView = this.L0;
        return appCompatTextView.getPaint().measureText(str) > ((float) appCompatTextView.getMeasuredWidth());
    }

    public final void N() {
        if (ek8.L(this.P0)) {
            getButtonView().setOnClickListener(null);
            getButtonView().setVisibility(8);
        }
        if (ek8.L(this.R0)) {
            getButtonAudioCallView().setOnClickListener(null);
            getButtonAudioCallView().setVisibility(8);
        }
        if (ek8.L(this.Q0)) {
            getButtonVideoCallView().setOnClickListener(null);
            getButtonVideoCallView().setVisibility(8);
        }
        K();
    }

    public final void O(long j, CharSequence charSequence, String str) {
        ub0 ub0Var = new ub0(charSequence, j);
        mz9 mz9Var = this.K0;
        mz9Var.g(ub0Var, true);
        mz9Var.setAvatarUrl(str);
    }

    public final void P(CharSequence charSequence, s16 s16Var) {
        OneMeButton buttonView = getButtonView();
        buttonView.setText(charSequence);
        a24.Z(buttonView, 300L, new q6(6, s16Var));
        buttonView.setVisibility(0);
        buttonView.setMode(u0a.o);
        buttonView.setAppearance(s0a.a);
        buttonView.setSize(v0a.b);
        K();
    }

    public final void Q(LayerDrawable layerDrawable, LayerDrawable layerDrawable2, ka kaVar) {
        AppCompatImageView buttonAudioCallView = getButtonAudioCallView();
        a24.Z(buttonAudioCallView, 300L, new gh3(1, kaVar));
        buttonAudioCallView.setImageDrawable(layerDrawable);
        float f = 0;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f);
        buttonAudioCallView.setPadding(iX, iX, iX, iX);
        buttonAudioCallView.setVisibility(0);
        AppCompatImageView buttonVideoCallView = getButtonVideoCallView();
        a24.Z(buttonVideoCallView, 300L, new gh3(2, kaVar));
        buttonVideoCallView.setImageDrawable(layerDrawable2);
        int iX2 = a24.X(f * dh4.c().getDisplayMetrics().density);
        buttonVideoCallView.setPadding(iX2, iX2, iX2, iX2);
        buttonVideoCallView.setVisibility(0);
        T();
        K();
    }

    public final void R(Integer num, u0a u0aVar, s0a s0aVar, s16 s16Var) {
        if (num == null) {
            t97 t97Var = this.P0;
            if (t97Var.a()) {
                ((OneMeButton) t97Var.getValue()).setVisibility(8);
                return;
            }
            return;
        }
        OneMeButton buttonView = getButtonView();
        k77[] k77VarArr = OneMeButton.F0;
        buttonView.d(num, true);
        a24.Z(buttonView, 300L, new q6(5, s16Var));
        buttonView.setVisibility(0);
        buttonView.setMode(u0aVar);
        buttonView.setAppearance(s0aVar);
        buttonView.setSize(v0a.b);
        K();
    }

    public final void T() {
        int i;
        int i2;
        pda customTheme = getCustomTheme();
        if (customTheme == null) {
            customTheme = km4.y0.r(this);
        }
        t97 t97Var = this.R0;
        if (t97Var.a()) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) t97Var.getValue();
            int iOrdinal = getCallButtonMode().ordinal();
            if (iOrdinal == 0) {
                i2 = customTheme.getIcon().f;
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = customTheme.getIcon().e;
            }
            appCompatImageView.setImageTintList(ColorStateList.valueOf(i2));
        }
        t97 t97Var2 = this.Q0;
        if (t97Var2.a()) {
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) t97Var2.getValue();
            int iOrdinal2 = getCallButtonMode().ordinal();
            if (iOrdinal2 == 0) {
                i = customTheme.getIcon().f;
            } else {
                if (iOrdinal2 != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                i = customTheme.getIcon().c;
            }
            appCompatImageView2.setImageTintList(ColorStateList.valueOf(i));
        }
    }

    public final View getAnchorButton() {
        return getButtonView();
    }

    public final ih3 getCallButtonMode() {
        k77 k77Var = l1[3];
        return (ih3) this.Y0.b;
    }

    public final pda getCustomTheme() {
        k77 k77Var = l1[2];
        return (pda) this.X0.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        onThemeChanged(km4.y0.r(this));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        if (tge.c(this.L0)) {
            setVerified(true);
        }
        super.onMeasure(i, i2);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        pda customTheme = getCustomTheme();
        if (customTheme == null) {
            customTheme = pdaVar;
        }
        this.K0.onThemeChanged(customTheme);
        getIconInfoView().setImageTintList(ColorStateList.valueOf(-1));
        this.L0.setTextColor(customTheme.getText().e);
        t97 t97Var = this.M0;
        if (t97Var.a()) {
            ((TextView) t97Var.getValue()).setTextColor(customTheme.getText().f);
        }
        t97 t97Var2 = this.N0;
        if (t97Var2.a()) {
            ((TextView) t97Var2.getValue()).setTextColor(customTheme.getText().f);
        }
        getRippleDrawable().setColor(ColorStateList.valueOf(customTheme.c().a.f));
        T();
        t97 t97Var3 = this.T0;
        if (t97Var3.a()) {
            xy6.g(getCheckboxDrawable(), pdaVar);
        }
    }

    public final void setAlias(CharSequence charSequence) {
        CharSequence text;
        if ((charSequence == null || h0e.c0(charSequence)) && getAliasView().getVisibility() != 0) {
            return;
        }
        boolean zL = ek8.L(this.M0);
        smc smcVar = smc.Y;
        if (!zL || (text = getMessageView().getText()) == null || h0e.c0(text)) {
            this.b1.b = smcVar;
        } else {
            this.e1.b = smcVar;
        }
        getAliasView().setText(charSequence);
        getAliasView().setVisibility((charSequence == null || h0e.c0(charSequence)) ^ true ? 0 : 8);
        K();
    }

    public final void setCallButtonMode(ih3 ih3Var) {
        this.Y0.o1(this, l1[3], ih3Var);
    }

    public final void setCallButtons(u16 u16Var) {
        a24.Z(getButtonAudioCallView(), 300L, new gh3(0, u16Var));
        a24.Z(getButtonVideoCallView(), 300L, new gh3(3, u16Var));
        getButtonAudioCallView().setVisibility(0);
        getButtonAudioCallView().setVisibility(0);
        K();
    }

    public final void setContactSelected(boolean z) {
        this.W0.o1(this, l1[1], Boolean.valueOf(z));
    }

    public final void setCustomTheme(pda pdaVar) {
        this.X0.o1(this, l1[2], pdaVar);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setAlpha(z ? 1.0f : 0.4f);
    }

    public final void setIconInfo(Integer num) {
        if (num == null) {
            t97 t97Var = this.O0;
            if (t97Var.a()) {
                ((ImageView) t97Var.getValue()).setVisibility(8);
                return;
            }
            return;
        }
        ImageView iconInfoView = getIconInfoView();
        iconInfoView.setImageResource(num.intValue());
        iconInfoView.setVisibility(0);
        K();
    }

    public final void setMessage(CharSequence charSequence) {
        if ((charSequence == null || h0e.c0(charSequence)) && !ek8.L(this.M0)) {
            return;
        }
        getMessageView().setText(charSequence);
        getMessageView().setVisibility((charSequence == null || h0e.c0(charSequence)) ^ true ? 0 : 8);
        K();
    }

    public final void setName(CharSequence charSequence) {
        this.L0.setText(charSequence);
        K();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        setBackground(onClickListener != null ? getRippleDrawable() : null);
    }

    public final void setOnline(boolean z) {
        this.K0.setOnlineBadgeVisibility(z);
    }

    public final void setSelectionEnabled(boolean z) {
        this.V0.o1(this, l1[0], Boolean.valueOf(z));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setVerified(boolean r5) {
        /*
            r4 = this;
            androidx.appcompat.widget.AppCompatTextView r0 = r4.L0
            float r1 = defpackage.tge.e(r0)
            int r1 = defpackage.xy6.C(r1)
            r2 = 0
            if (r5 == 0) goto L1a
            b1f r3 = defpackage.tge.a(r0)
            if (r3 == 0) goto L16
            int r3 = r3.a
            goto L17
        L16:
            r3 = r2
        L17:
            if (r3 != r1) goto L1a
            return
        L1a:
            if (r5 == 0) goto L36
            b1f r5 = defpackage.tge.a(r0)
            if (r5 == 0) goto L24
            int r2 = r5.a
        L24:
            if (r2 == r1) goto L36
            b1f r5 = new b1f
            android.content.Context r4 = r4.getContext()
            t13 r2 = new t13
            r3 = 5
            r2.<init>(r3)
            r5.<init>(r4, r1, r2)
            goto L37
        L36:
            r5 = 0
        L37:
            defpackage.tge.d(r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh3.setVerified(boolean):void");
    }

    public final void setName(int i) {
        this.L0.setText(i);
        K();
    }
}
