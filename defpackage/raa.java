package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class raa extends FrameLayout implements mhe {
    public static final /* synthetic */ int M0 = 0;
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public paa E0;
    public final t97 F0;
    public final t97 G0;
    public final t97 H0;
    public final t97 I0;
    public final t97 J0;
    public final ValueAnimator K0;
    public final ValueAnimator L0;
    public final int a;
    public final int b;
    public final int c;
    public CharSequence o;
    public String w0;
    public naa x0;
    public oaa y0;
    public boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public raa(final Context context) {
        super(context, null);
        final AttributeSet attributeSet = null;
        this.a = getResources().getDimensionPixelSize(xmb.spacing_size_s);
        this.b = getResources().getDimensionPixelSize(xmb.spacing_size_l);
        this.c = getResources().getDimensionPixelSize(xmb.spacing_size_xl);
        this.w0 = getResources().getString(xub.oneme_search_view_default_hint);
        this.x0 = naa.a;
        this.z0 = true;
        this.A0 = true;
        this.B0 = true;
        this.C0 = true;
        this.D0 = true;
        this.E0 = paa.a;
        final int i = 0;
        this.F0 = ez3.O(3, new s16() { // from class: jaa
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        AppCompatImageView appCompatImageView = new AppCompatImageView(context, attributeSet);
                        appCompatImageView.setId(qhc.t0);
                        int iX = a24.X(30 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iX, iX);
                        layoutParams.gravity = 8388627;
                        final raa raaVar = this;
                        layoutParams.leftMargin = raaVar.c;
                        appCompatImageView.setLayoutParams(layoutParams);
                        int iX2 = a24.X(1 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX2, iX2, iX2, iX2);
                        appCompatImageView.setImageResource(phc.d0);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView).getIcon().f));
                        final int i2 = 1;
                        a24.Z(appCompatImageView, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i2) {
                                    case 0:
                                        raaVar.d();
                                        break;
                                    case 1:
                                        raa raaVar2 = raaVar;
                                        raaVar2.b();
                                        oaa oaaVar = raaVar2.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar.addView(appCompatImageView);
                        return appCompatImageView;
                    case 1:
                        final AppCompatEditText appCompatEditText = new AppCompatEditText(context, attributeSet);
                        appCompatEditText.setId(qhc.u0);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(0, -2);
                        layoutParams2.gravity = 8388629;
                        int iX3 = a24.X(30 * dh4.c().getDisplayMetrics().density);
                        raa raaVar2 = this;
                        int i3 = raaVar2.c;
                        layoutParams2.leftMargin = iX3 + i3 + i3;
                        int i4 = raaVar2.a;
                        layoutParams2.topMargin = i4;
                        layoutParams2.bottomMargin = i4;
                        appCompatEditText.setLayoutParams(layoutParams2);
                        appCompatEditText.setClipToOutline(true);
                        appCompatEditText.setOutlineProvider(new eu3(a24.X(10 * dh4.c().getDisplayMetrics().density)));
                        appCompatEditText.setImeOptions(3);
                        appCompatEditText.setText(raaVar2.o);
                        int iX4 = a24.X(40 * dh4.c().getDisplayMetrics().density);
                        int i5 = raaVar2.b;
                        appCompatEditText.setPadding(i3, i5, iX4, i5);
                        s59 s59Var = km4.y0;
                        appCompatEditText.setBackgroundColor(s59Var.r(appCompatEditText).b().a.g);
                        nte.k.b(appCompatEditText, yq4.b);
                        Drawable textCursorDrawable = appCompatEditText.getTextCursorDrawable();
                        if (textCursorDrawable != null) {
                            s59Var.r(appCompatEditText);
                            js.D(textCursorDrawable, -16745729);
                        }
                        appCompatEditText.setHintTextColor(s59Var.r(appCompatEditText).getText().f);
                        appCompatEditText.setTextColor(s59Var.r(appCompatEditText).getText().e);
                        appCompatEditText.setSingleLine();
                        appCompatEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: maa
                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                                if (i6 != 3) {
                                    return false;
                                }
                                bm3.r(appCompatEditText);
                                return true;
                            }
                        });
                        afa.a(appCompatEditText, new vp6(19, appCompatEditText, appCompatEditText));
                        appCompatEditText.addTextChangedListener(new z2(6, raaVar2));
                        raaVar2.addView(appCompatEditText);
                        return appCompatEditText;
                    case 2:
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, attributeSet);
                        appCompatImageView2.setId(qhc.w0);
                        int iX5 = a24.X(24 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iX5, iX5);
                        layoutParams3.gravity = 8388629;
                        appCompatImageView2.setLayoutParams(layoutParams3);
                        int iX6 = a24.X(2 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX6, iX6, iX6, iX6);
                        appCompatImageView2.setImageResource(phc.O0);
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView2).getIcon().f));
                        final raa raaVar3 = this;
                        final int i6 = 0;
                        a24.Z(appCompatImageView2, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i6) {
                                    case 0:
                                        raaVar3.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar3;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar3.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar3.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar3.addView(appCompatImageView2);
                        return appCompatImageView2;
                    case 3:
                        ImageView imageView = new ImageView(context, attributeSet);
                        imageView.setId(qhc.x0);
                        float f = 32;
                        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        layoutParams4.gravity = 8388629;
                        imageView.setLayoutParams(layoutParams4);
                        int iX7 = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        imageView.setPadding(iX7, iX7, iX7, iX7);
                        imageView.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 12.0f));
                        imageView.setImageResource(phc.O0);
                        final raa raaVar4 = this;
                        final int i7 = 2;
                        a24.Z(imageView, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i7) {
                                    case 0:
                                        raaVar4.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar4;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar4.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar4.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        urd.B(new pf0(3, (Continuation) null, 10), imageView);
                        raaVar4.addView(imageView);
                        return imageView;
                    default:
                        AppCompatImageView appCompatImageView3 = new AppCompatImageView(context, attributeSet);
                        appCompatImageView3.setId(qhc.v0);
                        int iX8 = a24.X(40 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iX8, iX8);
                        layoutParams5.gravity = 8388629;
                        appCompatImageView3.setLayoutParams(layoutParams5);
                        final raa raaVar5 = this;
                        Editable text = ((AppCompatEditText) raaVar5.G0.getValue()).getText();
                        appCompatImageView3.setVisibility((text == null || text.length() == 0) ^ true ? 0 : 8);
                        int iX9 = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView3.setPadding(iX9, iX9, iX9, iX9);
                        appCompatImageView3.setImageResource(phc.n0);
                        appCompatImageView3.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView3).getIcon().i));
                        final int i8 = 3;
                        a24.Z(appCompatImageView3, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i8) {
                                    case 0:
                                        raaVar5.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar5;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar5.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar5.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar5.addView(appCompatImageView3);
                        return appCompatImageView3;
                }
            }
        });
        final int i2 = 1;
        this.G0 = ez3.O(3, new s16() { // from class: jaa
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        AppCompatImageView appCompatImageView = new AppCompatImageView(context, attributeSet);
                        appCompatImageView.setId(qhc.t0);
                        int iX = a24.X(30 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iX, iX);
                        layoutParams.gravity = 8388627;
                        final raa raaVar = this;
                        layoutParams.leftMargin = raaVar.c;
                        appCompatImageView.setLayoutParams(layoutParams);
                        int iX2 = a24.X(1 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX2, iX2, iX2, iX2);
                        appCompatImageView.setImageResource(phc.d0);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView).getIcon().f));
                        final int i22 = 1;
                        a24.Z(appCompatImageView, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i22) {
                                    case 0:
                                        raaVar.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar.addView(appCompatImageView);
                        return appCompatImageView;
                    case 1:
                        final AppCompatEditText appCompatEditText = new AppCompatEditText(context, attributeSet);
                        appCompatEditText.setId(qhc.u0);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(0, -2);
                        layoutParams2.gravity = 8388629;
                        int iX3 = a24.X(30 * dh4.c().getDisplayMetrics().density);
                        raa raaVar2 = this;
                        int i3 = raaVar2.c;
                        layoutParams2.leftMargin = iX3 + i3 + i3;
                        int i4 = raaVar2.a;
                        layoutParams2.topMargin = i4;
                        layoutParams2.bottomMargin = i4;
                        appCompatEditText.setLayoutParams(layoutParams2);
                        appCompatEditText.setClipToOutline(true);
                        appCompatEditText.setOutlineProvider(new eu3(a24.X(10 * dh4.c().getDisplayMetrics().density)));
                        appCompatEditText.setImeOptions(3);
                        appCompatEditText.setText(raaVar2.o);
                        int iX4 = a24.X(40 * dh4.c().getDisplayMetrics().density);
                        int i5 = raaVar2.b;
                        appCompatEditText.setPadding(i3, i5, iX4, i5);
                        s59 s59Var = km4.y0;
                        appCompatEditText.setBackgroundColor(s59Var.r(appCompatEditText).b().a.g);
                        nte.k.b(appCompatEditText, yq4.b);
                        Drawable textCursorDrawable = appCompatEditText.getTextCursorDrawable();
                        if (textCursorDrawable != null) {
                            s59Var.r(appCompatEditText);
                            js.D(textCursorDrawable, -16745729);
                        }
                        appCompatEditText.setHintTextColor(s59Var.r(appCompatEditText).getText().f);
                        appCompatEditText.setTextColor(s59Var.r(appCompatEditText).getText().e);
                        appCompatEditText.setSingleLine();
                        appCompatEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: maa
                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                                if (i6 != 3) {
                                    return false;
                                }
                                bm3.r(appCompatEditText);
                                return true;
                            }
                        });
                        afa.a(appCompatEditText, new vp6(19, appCompatEditText, appCompatEditText));
                        appCompatEditText.addTextChangedListener(new z2(6, raaVar2));
                        raaVar2.addView(appCompatEditText);
                        return appCompatEditText;
                    case 2:
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, attributeSet);
                        appCompatImageView2.setId(qhc.w0);
                        int iX5 = a24.X(24 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iX5, iX5);
                        layoutParams3.gravity = 8388629;
                        appCompatImageView2.setLayoutParams(layoutParams3);
                        int iX6 = a24.X(2 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX6, iX6, iX6, iX6);
                        appCompatImageView2.setImageResource(phc.O0);
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView2).getIcon().f));
                        final raa raaVar3 = this;
                        final int i6 = 0;
                        a24.Z(appCompatImageView2, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i6) {
                                    case 0:
                                        raaVar3.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar3;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar3.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar3.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar3.addView(appCompatImageView2);
                        return appCompatImageView2;
                    case 3:
                        ImageView imageView = new ImageView(context, attributeSet);
                        imageView.setId(qhc.x0);
                        float f = 32;
                        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        layoutParams4.gravity = 8388629;
                        imageView.setLayoutParams(layoutParams4);
                        int iX7 = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        imageView.setPadding(iX7, iX7, iX7, iX7);
                        imageView.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 12.0f));
                        imageView.setImageResource(phc.O0);
                        final raa raaVar4 = this;
                        final int i7 = 2;
                        a24.Z(imageView, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i7) {
                                    case 0:
                                        raaVar4.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar4;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar4.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar4.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        urd.B(new pf0(3, (Continuation) null, 10), imageView);
                        raaVar4.addView(imageView);
                        return imageView;
                    default:
                        AppCompatImageView appCompatImageView3 = new AppCompatImageView(context, attributeSet);
                        appCompatImageView3.setId(qhc.v0);
                        int iX8 = a24.X(40 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iX8, iX8);
                        layoutParams5.gravity = 8388629;
                        appCompatImageView3.setLayoutParams(layoutParams5);
                        final raa raaVar5 = this;
                        Editable text = ((AppCompatEditText) raaVar5.G0.getValue()).getText();
                        appCompatImageView3.setVisibility((text == null || text.length() == 0) ^ true ? 0 : 8);
                        int iX9 = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView3.setPadding(iX9, iX9, iX9, iX9);
                        appCompatImageView3.setImageResource(phc.n0);
                        appCompatImageView3.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView3).getIcon().i));
                        final int i8 = 3;
                        a24.Z(appCompatImageView3, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i8) {
                                    case 0:
                                        raaVar5.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar5;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar5.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar5.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar5.addView(appCompatImageView3);
                        return appCompatImageView3;
                }
            }
        });
        final int i3 = 2;
        this.H0 = ez3.O(3, new s16() { // from class: jaa
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        AppCompatImageView appCompatImageView = new AppCompatImageView(context, attributeSet);
                        appCompatImageView.setId(qhc.t0);
                        int iX = a24.X(30 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iX, iX);
                        layoutParams.gravity = 8388627;
                        final raa raaVar = this;
                        layoutParams.leftMargin = raaVar.c;
                        appCompatImageView.setLayoutParams(layoutParams);
                        int iX2 = a24.X(1 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX2, iX2, iX2, iX2);
                        appCompatImageView.setImageResource(phc.d0);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView).getIcon().f));
                        final int i22 = 1;
                        a24.Z(appCompatImageView, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i22) {
                                    case 0:
                                        raaVar.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar.addView(appCompatImageView);
                        return appCompatImageView;
                    case 1:
                        final AppCompatEditText appCompatEditText = new AppCompatEditText(context, attributeSet);
                        appCompatEditText.setId(qhc.u0);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(0, -2);
                        layoutParams2.gravity = 8388629;
                        int iX3 = a24.X(30 * dh4.c().getDisplayMetrics().density);
                        raa raaVar2 = this;
                        int i32 = raaVar2.c;
                        layoutParams2.leftMargin = iX3 + i32 + i32;
                        int i4 = raaVar2.a;
                        layoutParams2.topMargin = i4;
                        layoutParams2.bottomMargin = i4;
                        appCompatEditText.setLayoutParams(layoutParams2);
                        appCompatEditText.setClipToOutline(true);
                        appCompatEditText.setOutlineProvider(new eu3(a24.X(10 * dh4.c().getDisplayMetrics().density)));
                        appCompatEditText.setImeOptions(3);
                        appCompatEditText.setText(raaVar2.o);
                        int iX4 = a24.X(40 * dh4.c().getDisplayMetrics().density);
                        int i5 = raaVar2.b;
                        appCompatEditText.setPadding(i32, i5, iX4, i5);
                        s59 s59Var = km4.y0;
                        appCompatEditText.setBackgroundColor(s59Var.r(appCompatEditText).b().a.g);
                        nte.k.b(appCompatEditText, yq4.b);
                        Drawable textCursorDrawable = appCompatEditText.getTextCursorDrawable();
                        if (textCursorDrawable != null) {
                            s59Var.r(appCompatEditText);
                            js.D(textCursorDrawable, -16745729);
                        }
                        appCompatEditText.setHintTextColor(s59Var.r(appCompatEditText).getText().f);
                        appCompatEditText.setTextColor(s59Var.r(appCompatEditText).getText().e);
                        appCompatEditText.setSingleLine();
                        appCompatEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: maa
                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                                if (i6 != 3) {
                                    return false;
                                }
                                bm3.r(appCompatEditText);
                                return true;
                            }
                        });
                        afa.a(appCompatEditText, new vp6(19, appCompatEditText, appCompatEditText));
                        appCompatEditText.addTextChangedListener(new z2(6, raaVar2));
                        raaVar2.addView(appCompatEditText);
                        return appCompatEditText;
                    case 2:
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, attributeSet);
                        appCompatImageView2.setId(qhc.w0);
                        int iX5 = a24.X(24 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iX5, iX5);
                        layoutParams3.gravity = 8388629;
                        appCompatImageView2.setLayoutParams(layoutParams3);
                        int iX6 = a24.X(2 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX6, iX6, iX6, iX6);
                        appCompatImageView2.setImageResource(phc.O0);
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView2).getIcon().f));
                        final raa raaVar3 = this;
                        final int i6 = 0;
                        a24.Z(appCompatImageView2, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i6) {
                                    case 0:
                                        raaVar3.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar3;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar3.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar3.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar3.addView(appCompatImageView2);
                        return appCompatImageView2;
                    case 3:
                        ImageView imageView = new ImageView(context, attributeSet);
                        imageView.setId(qhc.x0);
                        float f = 32;
                        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        layoutParams4.gravity = 8388629;
                        imageView.setLayoutParams(layoutParams4);
                        int iX7 = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        imageView.setPadding(iX7, iX7, iX7, iX7);
                        imageView.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 12.0f));
                        imageView.setImageResource(phc.O0);
                        final raa raaVar4 = this;
                        final int i7 = 2;
                        a24.Z(imageView, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i7) {
                                    case 0:
                                        raaVar4.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar4;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar4.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar4.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        urd.B(new pf0(3, (Continuation) null, 10), imageView);
                        raaVar4.addView(imageView);
                        return imageView;
                    default:
                        AppCompatImageView appCompatImageView3 = new AppCompatImageView(context, attributeSet);
                        appCompatImageView3.setId(qhc.v0);
                        int iX8 = a24.X(40 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iX8, iX8);
                        layoutParams5.gravity = 8388629;
                        appCompatImageView3.setLayoutParams(layoutParams5);
                        final raa raaVar5 = this;
                        Editable text = ((AppCompatEditText) raaVar5.G0.getValue()).getText();
                        appCompatImageView3.setVisibility((text == null || text.length() == 0) ^ true ? 0 : 8);
                        int iX9 = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView3.setPadding(iX9, iX9, iX9, iX9);
                        appCompatImageView3.setImageResource(phc.n0);
                        appCompatImageView3.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView3).getIcon().i));
                        final int i8 = 3;
                        a24.Z(appCompatImageView3, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i8) {
                                    case 0:
                                        raaVar5.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar5;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar5.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar5.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar5.addView(appCompatImageView3);
                        return appCompatImageView3;
                }
            }
        });
        final int i4 = 3;
        this.I0 = ez3.O(3, new s16() { // from class: jaa
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        AppCompatImageView appCompatImageView = new AppCompatImageView(context, attributeSet);
                        appCompatImageView.setId(qhc.t0);
                        int iX = a24.X(30 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iX, iX);
                        layoutParams.gravity = 8388627;
                        final raa raaVar = this;
                        layoutParams.leftMargin = raaVar.c;
                        appCompatImageView.setLayoutParams(layoutParams);
                        int iX2 = a24.X(1 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX2, iX2, iX2, iX2);
                        appCompatImageView.setImageResource(phc.d0);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView).getIcon().f));
                        final int i22 = 1;
                        a24.Z(appCompatImageView, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i22) {
                                    case 0:
                                        raaVar.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar.addView(appCompatImageView);
                        return appCompatImageView;
                    case 1:
                        final AppCompatEditText appCompatEditText = new AppCompatEditText(context, attributeSet);
                        appCompatEditText.setId(qhc.u0);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(0, -2);
                        layoutParams2.gravity = 8388629;
                        int iX3 = a24.X(30 * dh4.c().getDisplayMetrics().density);
                        raa raaVar2 = this;
                        int i32 = raaVar2.c;
                        layoutParams2.leftMargin = iX3 + i32 + i32;
                        int i42 = raaVar2.a;
                        layoutParams2.topMargin = i42;
                        layoutParams2.bottomMargin = i42;
                        appCompatEditText.setLayoutParams(layoutParams2);
                        appCompatEditText.setClipToOutline(true);
                        appCompatEditText.setOutlineProvider(new eu3(a24.X(10 * dh4.c().getDisplayMetrics().density)));
                        appCompatEditText.setImeOptions(3);
                        appCompatEditText.setText(raaVar2.o);
                        int iX4 = a24.X(40 * dh4.c().getDisplayMetrics().density);
                        int i5 = raaVar2.b;
                        appCompatEditText.setPadding(i32, i5, iX4, i5);
                        s59 s59Var = km4.y0;
                        appCompatEditText.setBackgroundColor(s59Var.r(appCompatEditText).b().a.g);
                        nte.k.b(appCompatEditText, yq4.b);
                        Drawable textCursorDrawable = appCompatEditText.getTextCursorDrawable();
                        if (textCursorDrawable != null) {
                            s59Var.r(appCompatEditText);
                            js.D(textCursorDrawable, -16745729);
                        }
                        appCompatEditText.setHintTextColor(s59Var.r(appCompatEditText).getText().f);
                        appCompatEditText.setTextColor(s59Var.r(appCompatEditText).getText().e);
                        appCompatEditText.setSingleLine();
                        appCompatEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: maa
                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                                if (i6 != 3) {
                                    return false;
                                }
                                bm3.r(appCompatEditText);
                                return true;
                            }
                        });
                        afa.a(appCompatEditText, new vp6(19, appCompatEditText, appCompatEditText));
                        appCompatEditText.addTextChangedListener(new z2(6, raaVar2));
                        raaVar2.addView(appCompatEditText);
                        return appCompatEditText;
                    case 2:
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, attributeSet);
                        appCompatImageView2.setId(qhc.w0);
                        int iX5 = a24.X(24 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iX5, iX5);
                        layoutParams3.gravity = 8388629;
                        appCompatImageView2.setLayoutParams(layoutParams3);
                        int iX6 = a24.X(2 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX6, iX6, iX6, iX6);
                        appCompatImageView2.setImageResource(phc.O0);
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView2).getIcon().f));
                        final raa raaVar3 = this;
                        final int i6 = 0;
                        a24.Z(appCompatImageView2, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i6) {
                                    case 0:
                                        raaVar3.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar3;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar3.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar3.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar3.addView(appCompatImageView2);
                        return appCompatImageView2;
                    case 3:
                        ImageView imageView = new ImageView(context, attributeSet);
                        imageView.setId(qhc.x0);
                        float f = 32;
                        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        layoutParams4.gravity = 8388629;
                        imageView.setLayoutParams(layoutParams4);
                        int iX7 = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        imageView.setPadding(iX7, iX7, iX7, iX7);
                        imageView.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 12.0f));
                        imageView.setImageResource(phc.O0);
                        final raa raaVar4 = this;
                        final int i7 = 2;
                        a24.Z(imageView, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i7) {
                                    case 0:
                                        raaVar4.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar4;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar4.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar4.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        urd.B(new pf0(3, (Continuation) null, 10), imageView);
                        raaVar4.addView(imageView);
                        return imageView;
                    default:
                        AppCompatImageView appCompatImageView3 = new AppCompatImageView(context, attributeSet);
                        appCompatImageView3.setId(qhc.v0);
                        int iX8 = a24.X(40 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iX8, iX8);
                        layoutParams5.gravity = 8388629;
                        appCompatImageView3.setLayoutParams(layoutParams5);
                        final raa raaVar5 = this;
                        Editable text = ((AppCompatEditText) raaVar5.G0.getValue()).getText();
                        appCompatImageView3.setVisibility((text == null || text.length() == 0) ^ true ? 0 : 8);
                        int iX9 = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView3.setPadding(iX9, iX9, iX9, iX9);
                        appCompatImageView3.setImageResource(phc.n0);
                        appCompatImageView3.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView3).getIcon().i));
                        final int i8 = 3;
                        a24.Z(appCompatImageView3, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i8) {
                                    case 0:
                                        raaVar5.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar5;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar5.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar5.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar5.addView(appCompatImageView3);
                        return appCompatImageView3;
                }
            }
        });
        final int i5 = 4;
        this.J0 = ez3.O(3, new s16() { // from class: jaa
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        AppCompatImageView appCompatImageView = new AppCompatImageView(context, attributeSet);
                        appCompatImageView.setId(qhc.t0);
                        int iX = a24.X(30 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iX, iX);
                        layoutParams.gravity = 8388627;
                        final raa raaVar = this;
                        layoutParams.leftMargin = raaVar.c;
                        appCompatImageView.setLayoutParams(layoutParams);
                        int iX2 = a24.X(1 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX2, iX2, iX2, iX2);
                        appCompatImageView.setImageResource(phc.d0);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView).getIcon().f));
                        final int i22 = 1;
                        a24.Z(appCompatImageView, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i22) {
                                    case 0:
                                        raaVar.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar.addView(appCompatImageView);
                        return appCompatImageView;
                    case 1:
                        final AppCompatEditText appCompatEditText = new AppCompatEditText(context, attributeSet);
                        appCompatEditText.setId(qhc.u0);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(0, -2);
                        layoutParams2.gravity = 8388629;
                        int iX3 = a24.X(30 * dh4.c().getDisplayMetrics().density);
                        raa raaVar2 = this;
                        int i32 = raaVar2.c;
                        layoutParams2.leftMargin = iX3 + i32 + i32;
                        int i42 = raaVar2.a;
                        layoutParams2.topMargin = i42;
                        layoutParams2.bottomMargin = i42;
                        appCompatEditText.setLayoutParams(layoutParams2);
                        appCompatEditText.setClipToOutline(true);
                        appCompatEditText.setOutlineProvider(new eu3(a24.X(10 * dh4.c().getDisplayMetrics().density)));
                        appCompatEditText.setImeOptions(3);
                        appCompatEditText.setText(raaVar2.o);
                        int iX4 = a24.X(40 * dh4.c().getDisplayMetrics().density);
                        int i52 = raaVar2.b;
                        appCompatEditText.setPadding(i32, i52, iX4, i52);
                        s59 s59Var = km4.y0;
                        appCompatEditText.setBackgroundColor(s59Var.r(appCompatEditText).b().a.g);
                        nte.k.b(appCompatEditText, yq4.b);
                        Drawable textCursorDrawable = appCompatEditText.getTextCursorDrawable();
                        if (textCursorDrawable != null) {
                            s59Var.r(appCompatEditText);
                            js.D(textCursorDrawable, -16745729);
                        }
                        appCompatEditText.setHintTextColor(s59Var.r(appCompatEditText).getText().f);
                        appCompatEditText.setTextColor(s59Var.r(appCompatEditText).getText().e);
                        appCompatEditText.setSingleLine();
                        appCompatEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: maa
                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                                if (i6 != 3) {
                                    return false;
                                }
                                bm3.r(appCompatEditText);
                                return true;
                            }
                        });
                        afa.a(appCompatEditText, new vp6(19, appCompatEditText, appCompatEditText));
                        appCompatEditText.addTextChangedListener(new z2(6, raaVar2));
                        raaVar2.addView(appCompatEditText);
                        return appCompatEditText;
                    case 2:
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, attributeSet);
                        appCompatImageView2.setId(qhc.w0);
                        int iX5 = a24.X(24 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iX5, iX5);
                        layoutParams3.gravity = 8388629;
                        appCompatImageView2.setLayoutParams(layoutParams3);
                        int iX6 = a24.X(2 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX6, iX6, iX6, iX6);
                        appCompatImageView2.setImageResource(phc.O0);
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView2).getIcon().f));
                        final raa raaVar3 = this;
                        final int i6 = 0;
                        a24.Z(appCompatImageView2, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i6) {
                                    case 0:
                                        raaVar3.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar3;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar3.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar3.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar3.addView(appCompatImageView2);
                        return appCompatImageView2;
                    case 3:
                        ImageView imageView = new ImageView(context, attributeSet);
                        imageView.setId(qhc.x0);
                        float f = 32;
                        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        layoutParams4.gravity = 8388629;
                        imageView.setLayoutParams(layoutParams4);
                        int iX7 = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        imageView.setPadding(iX7, iX7, iX7, iX7);
                        imageView.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 12.0f));
                        imageView.setImageResource(phc.O0);
                        final raa raaVar4 = this;
                        final int i7 = 2;
                        a24.Z(imageView, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i7) {
                                    case 0:
                                        raaVar4.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar4;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar4.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar4.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        urd.B(new pf0(3, (Continuation) null, 10), imageView);
                        raaVar4.addView(imageView);
                        return imageView;
                    default:
                        AppCompatImageView appCompatImageView3 = new AppCompatImageView(context, attributeSet);
                        appCompatImageView3.setId(qhc.v0);
                        int iX8 = a24.X(40 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iX8, iX8);
                        layoutParams5.gravity = 8388629;
                        appCompatImageView3.setLayoutParams(layoutParams5);
                        final raa raaVar5 = this;
                        Editable text = ((AppCompatEditText) raaVar5.G0.getValue()).getText();
                        appCompatImageView3.setVisibility((text == null || text.length() == 0) ^ true ? 0 : 8);
                        int iX9 = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView3.setPadding(iX9, iX9, iX9, iX9);
                        appCompatImageView3.setImageResource(phc.n0);
                        appCompatImageView3.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView3).getIcon().i));
                        final int i8 = 3;
                        a24.Z(appCompatImageView3, 300L, new View.OnClickListener() { // from class: kaa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i8) {
                                    case 0:
                                        raaVar5.d();
                                        break;
                                    case 1:
                                        raa raaVar22 = raaVar5;
                                        raaVar22.b();
                                        oaa oaaVar = raaVar22.y0;
                                        if (oaaVar != null) {
                                            oaaVar.p();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        raaVar5.d();
                                        break;
                                    default:
                                        ((AppCompatEditText) raaVar5.G0.getValue()).setText((CharSequence) null);
                                        break;
                                }
                            }
                        });
                        raaVar5.addView(appCompatImageView3);
                        return appCompatImageView3;
                }
            }
        });
        ValueAnimator duration = ValueAnimator.ofInt(120).setDuration(120L);
        duration.addListener(new qaa(this, 1));
        final int i6 = 0;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: laa
            public final /* synthetic */ raa b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i6) {
                    case 0:
                        raa raaVar = this.b;
                        int width = raaVar.getWidth();
                        float animatedFraction = valueAnimator.getAnimatedFraction();
                        ((AppCompatImageView) raaVar.F0.getValue()).setAlpha(animatedFraction);
                        ((AppCompatImageView) raaVar.J0.getValue()).setAlpha(animatedFraction);
                        t97 t97Var = raaVar.G0;
                        View view = (View) t97Var.getValue();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        ViewGroup.LayoutParams layoutParams2 = ((View) t97Var.getValue()).getLayoutParams();
                        layoutParams.width = (int) ((width - ((layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null) != null ? r4.leftMargin : 0)) * animatedFraction);
                        view.setLayoutParams(layoutParams);
                        return;
                    default:
                        float animatedFraction2 = 1 - valueAnimator.getAnimatedFraction();
                        raa raaVar2 = this.b;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) raaVar2.F0.getValue();
                        appCompatImageView.setAlpha(appCompatImageView.getAlpha() * animatedFraction2);
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) raaVar2.J0.getValue();
                        appCompatImageView2.setAlpha(appCompatImageView2.getAlpha() * animatedFraction2);
                        View view2 = (View) raaVar2.G0.getValue();
                        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                        if (layoutParams3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        layoutParams3.width = (int) (((AppCompatEditText) r4.getValue()).getWidth() * animatedFraction2);
                        view2.setLayoutParams(layoutParams3);
                        return;
                }
            }
        });
        this.K0 = duration;
        ValueAnimator duration2 = ValueAnimator.ofInt(120).setDuration(120L);
        duration2.addListener(new lf(this, 4, context));
        final int i7 = 1;
        duration2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: laa
            public final /* synthetic */ raa b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i7) {
                    case 0:
                        raa raaVar = this.b;
                        int width = raaVar.getWidth();
                        float animatedFraction = valueAnimator.getAnimatedFraction();
                        ((AppCompatImageView) raaVar.F0.getValue()).setAlpha(animatedFraction);
                        ((AppCompatImageView) raaVar.J0.getValue()).setAlpha(animatedFraction);
                        t97 t97Var = raaVar.G0;
                        View view = (View) t97Var.getValue();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        ViewGroup.LayoutParams layoutParams2 = ((View) t97Var.getValue()).getLayoutParams();
                        layoutParams.width = (int) ((width - ((layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null) != null ? r4.leftMargin : 0)) * animatedFraction);
                        view.setLayoutParams(layoutParams);
                        return;
                    default:
                        float animatedFraction2 = 1 - valueAnimator.getAnimatedFraction();
                        raa raaVar2 = this.b;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) raaVar2.F0.getValue();
                        appCompatImageView.setAlpha(appCompatImageView.getAlpha() * animatedFraction2);
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) raaVar2.J0.getValue();
                        appCompatImageView2.setAlpha(appCompatImageView2.getAlpha() * animatedFraction2);
                        View view2 = (View) raaVar2.G0.getValue();
                        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                        if (layoutParams3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        layoutParams3.width = (int) (((AppCompatEditText) r4.getValue()).getWidth() * animatedFraction2);
                        view2.setLayoutParams(layoutParams3);
                        return;
                }
            }
        });
        this.L0 = duration2;
    }

    public static void a(Animator animator) {
        ArrayList arrayList = new ArrayList(animator.getListeners());
        animator.removeAllListeners();
        animator.cancel();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            animator.addListener((Animator.AnimatorListener) it.next());
        }
    }

    public final void b() {
        if (this.B0) {
            a(this.K0);
            float f = this.D0 ? 0.0f : 1.0f;
            ValueAnimator valueAnimator = this.L0;
            valueAnimator.setCurrentFraction(f);
            valueAnimator.start();
        }
    }

    public final void c(boolean z) {
        if (this.A0) {
            a(this.L0);
            float f = this.C0 ? 0.0f : 1.0f;
            ValueAnimator valueAnimator = this.K0;
            valueAnimator.setCurrentFraction(f);
            if (z) {
                valueAnimator.addListener(new qaa(this, 0));
            }
            addOnLayoutChangeListener(new mp0(8, this));
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = -1;
            layoutParams.height = -2;
            setMinimumHeight(a24.X(52 * dh4.c().getDisplayMetrics().density));
            setLayoutParams(layoutParams);
        }
    }

    public final void d() {
        c(true);
        oaa oaaVar = this.y0;
        if (oaaVar != null) {
            oaaVar.f();
        }
    }

    public final boolean getCollapseWithAnimation() {
        return this.D0;
    }

    public final boolean getExpandWithAnimation() {
        return this.C0;
    }

    public final boolean getShouldShowSearchIcon() {
        return this.z0;
    }

    public final paa getState() {
        return this.E0;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        t97 t97Var = this.H0;
        if (t97Var.a()) {
            ((AppCompatImageView) t97Var.getValue()).setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().f));
        }
        t97 t97Var2 = this.F0;
        if (t97Var2.a()) {
            ((AppCompatImageView) t97Var2.getValue()).setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().f));
        }
        t97 t97Var3 = this.J0;
        if (t97Var3.a()) {
            ((AppCompatImageView) t97Var3.getValue()).setImageTintList(ColorStateList.valueOf(pdaVar.getIcon().i));
        }
        t97 t97Var4 = this.G0;
        if (t97Var4.a()) {
            AppCompatEditText appCompatEditText = (AppCompatEditText) t97Var4.getValue();
            Drawable textCursorDrawable = appCompatEditText.getTextCursorDrawable();
            if (textCursorDrawable != null) {
                pdaVar.getText();
                js.D(textCursorDrawable, -16745729);
            }
            appCompatEditText.setBackgroundColor(pdaVar.b().a.g);
            appCompatEditText.setHintTextColor(pdaVar.getText().f);
            appCompatEditText.setTextColor(pdaVar.getText().e);
        }
    }

    public final void setCollapseWithAnimation(boolean z) {
        this.D0 = z;
    }

    public final void setCollapsedStyle(naa naaVar) {
        this.x0 = naaVar;
        int iOrdinal = naaVar.ordinal();
        t97 t97Var = this.H0;
        paa paaVar = paa.a;
        t97 t97Var2 = this.I0;
        if (iOrdinal == 0) {
            if (t97Var.a()) {
                ((AppCompatImageView) t97Var.getValue()).setVisibility(8);
            }
            if (this.E0 == paaVar) {
                ((View) t97Var2.getValue()).setVisibility(this.z0 ? 0 : 8);
                return;
            }
            return;
        }
        if (iOrdinal != 1) {
            throw new NoWhenBranchMatchedException();
        }
        if (t97Var2.a()) {
            ((ImageView) t97Var2.getValue()).setVisibility(8);
        }
        if (this.E0 == paaVar) {
            ((View) t97Var.getValue()).setVisibility(this.z0 ? 0 : 8);
        }
    }

    public final void setCollapsible(boolean z) {
        this.B0 = z;
    }

    public final void setExpandWithAnimation(boolean z) {
        this.C0 = z;
    }

    public final void setExpandable(boolean z) {
        this.A0 = z;
    }

    public final void setListener(oaa oaaVar) {
        this.y0 = oaaVar;
    }

    public final void setSearchHint(String str) {
        this.w0 = str;
        t97 t97Var = this.G0;
        if (t97Var.a()) {
            ((AppCompatEditText) t97Var.getValue()).setHint(str);
        }
    }

    public final void setSearchText(CharSequence charSequence) {
        this.o = charSequence;
        t97 t97Var = this.G0;
        if (t97Var.a()) {
            AppCompatEditText appCompatEditText = (AppCompatEditText) t97Var.getValue();
            appCompatEditText.setText(charSequence);
            appCompatEditText.setSelection(appCompatEditText.length());
        }
    }

    public final void setShouldShowSearchIcon(boolean z) {
        this.z0 = z;
    }
}
