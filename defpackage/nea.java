package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class nea extends FrameLayout implements cxc, mhe {
    public static final /* synthetic */ k77[] L0 = {new hc9(nea.class, "customTheme", "getCustomTheme()Lone/me/sdk/design/OneMeTheme;"), c3d.g(m7c.a, nea.class, "form", "getForm()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar$Form;"), new hc9(nea.class, "rightActions", "getRightActions()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar$Action$Right;"), new hc9(nea.class, "leftActions", "getLeftActions()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar$Action$Left;"), new hc9(nea.class, "actionsHorizontalPadding", "getActionsHorizontalPadding()Lkotlin/Pair;"), new hc9(nea.class, "isTextShimmerEnabled", "isTextShimmerEnabled()Z")};
    public final t97 A0;
    public final t97 B0;
    public final t97 C0;
    public final t97 D0;
    public OneMeButton E0;
    public View F0;
    public View G0;
    public final Rect H0;
    public boolean I0;
    public boolean J0;
    public s16 K0;
    public final mea a;
    public final mea b;
    public final mea c;
    public final mea o;
    public final mea w0;
    public final mea x0;
    public final TextView y0;
    public final t97 z0;

    public nea(final Context context, int i) {
        super(context, null, 0);
        this.a = new mea(this, 0, false);
        this.b = new mea(this, 1);
        this.c = new mea(this, 2);
        this.o = new mea(this, 3);
        this.w0 = new mea(this, 4, 0 == true ? 1 : 0);
        this.x0 = new mea(this, 5);
        TextView textView = new TextView(context);
        textView.setId(qhc.M0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(km4.y0.r(textView).getText().e);
        textView.setTextAlignment(5);
        textView.setSingleLine();
        this.y0 = textView;
        final byte b = 0 == true ? 1 : 0;
        this.z0 = ez3.O(3, new s16() { // from class: uda
            @Override // defpackage.s16
            public final Object invoke() {
                ViewGroup.LayoutParams layoutParams;
                switch (b) {
                    case 0:
                        ddd dddVar = new ddd(context);
                        dddVar.setId(qhc.L0);
                        dddVar.setEllipsize(TextUtils.TruncateAt.END);
                        s59 s59Var = km4.y0;
                        dddVar.setTextColor(s59Var.r(dddVar).getText().e);
                        dddVar.setSingleLine();
                        c9 c9Var = new c9(21);
                        wcd wcdVar = (wcd) c9Var.b;
                        wcdVar.k = false;
                        wcdVar.d = s59Var.r(dddVar).getText().a;
                        c9Var.s(s59Var.r(dddVar).getText().g);
                        wcdVar.i = 0.0f;
                        c9Var.u(900L);
                        c9Var.r();
                        c9Var.v(a24.X(360 * dh4.c().getDisplayMetrics().density));
                        wcdVar.q = new LinearInterpolator();
                        wcd wcdVarI = c9Var.i();
                        dddVar.b.b(wcdVarI);
                        if (wcdVarI.j) {
                            dddVar.setLayerType(2, dddVar.a);
                        } else {
                            dddVar.setLayerType(0, null);
                        }
                        fja.d(dddVar);
                        nte.o.b(dddVar, yq4.b);
                        nea neaVar = this;
                        neaVar.getClass();
                        k77 k77Var = nea.L0[5];
                        dddVar.a(((Boolean) neaVar.x0.b).booleanValue());
                        neaVar.addView(dddVar);
                        return dddVar;
                    case 1:
                        mz9 mz9Var = new mz9(context);
                        mz9Var.setId(qhc.N0);
                        nea neaVar2 = this;
                        if (neaVar2.getForm() == fea.c) {
                            float f = 40;
                            layoutParams = new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        } else {
                            float f2 = 24;
                            layoutParams = new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
                        }
                        mz9Var.setLayoutParams(layoutParams);
                        mz9Var.setAvatarShape(dz9.a);
                        neaVar2.addView(mz9Var);
                        return mz9Var;
                    case 2:
                        ImageView imageView = new ImageView(context);
                        imageView.setId(qhc.O0);
                        float f3 = 16;
                        imageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)));
                        imageView.setImageDrawable(gq3.b(imageView.getContext(), phc.Y));
                        imageView.setImageTintList(ColorStateList.valueOf(km4.y0.r(imageView).getIcon().f));
                        this.addView(imageView);
                        return imageView;
                    default:
                        pea peaVar = new pea(context);
                        peaVar.setId(qhc.K0);
                        peaVar.setVisibility(8);
                        peaVar.setAlpha(0.0f);
                        peaVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        this.addView(peaVar);
                        return peaVar;
                }
            }
        });
        final int i2 = 1;
        this.A0 = ez3.O(3, new s16() { // from class: uda
            @Override // defpackage.s16
            public final Object invoke() {
                ViewGroup.LayoutParams layoutParams;
                switch (i2) {
                    case 0:
                        ddd dddVar = new ddd(context);
                        dddVar.setId(qhc.L0);
                        dddVar.setEllipsize(TextUtils.TruncateAt.END);
                        s59 s59Var = km4.y0;
                        dddVar.setTextColor(s59Var.r(dddVar).getText().e);
                        dddVar.setSingleLine();
                        c9 c9Var = new c9(21);
                        wcd wcdVar = (wcd) c9Var.b;
                        wcdVar.k = false;
                        wcdVar.d = s59Var.r(dddVar).getText().a;
                        c9Var.s(s59Var.r(dddVar).getText().g);
                        wcdVar.i = 0.0f;
                        c9Var.u(900L);
                        c9Var.r();
                        c9Var.v(a24.X(360 * dh4.c().getDisplayMetrics().density));
                        wcdVar.q = new LinearInterpolator();
                        wcd wcdVarI = c9Var.i();
                        dddVar.b.b(wcdVarI);
                        if (wcdVarI.j) {
                            dddVar.setLayerType(2, dddVar.a);
                        } else {
                            dddVar.setLayerType(0, null);
                        }
                        fja.d(dddVar);
                        nte.o.b(dddVar, yq4.b);
                        nea neaVar = this;
                        neaVar.getClass();
                        k77 k77Var = nea.L0[5];
                        dddVar.a(((Boolean) neaVar.x0.b).booleanValue());
                        neaVar.addView(dddVar);
                        return dddVar;
                    case 1:
                        mz9 mz9Var = new mz9(context);
                        mz9Var.setId(qhc.N0);
                        nea neaVar2 = this;
                        if (neaVar2.getForm() == fea.c) {
                            float f = 40;
                            layoutParams = new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        } else {
                            float f2 = 24;
                            layoutParams = new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
                        }
                        mz9Var.setLayoutParams(layoutParams);
                        mz9Var.setAvatarShape(dz9.a);
                        neaVar2.addView(mz9Var);
                        return mz9Var;
                    case 2:
                        ImageView imageView = new ImageView(context);
                        imageView.setId(qhc.O0);
                        float f3 = 16;
                        imageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)));
                        imageView.setImageDrawable(gq3.b(imageView.getContext(), phc.Y));
                        imageView.setImageTintList(ColorStateList.valueOf(km4.y0.r(imageView).getIcon().f));
                        this.addView(imageView);
                        return imageView;
                    default:
                        pea peaVar = new pea(context);
                        peaVar.setId(qhc.K0);
                        peaVar.setVisibility(8);
                        peaVar.setAlpha(0.0f);
                        peaVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        this.addView(peaVar);
                        return peaVar;
                }
            }
        });
        final int i3 = 2;
        this.B0 = ez3.O(3, new s16() { // from class: uda
            @Override // defpackage.s16
            public final Object invoke() {
                ViewGroup.LayoutParams layoutParams;
                switch (i3) {
                    case 0:
                        ddd dddVar = new ddd(context);
                        dddVar.setId(qhc.L0);
                        dddVar.setEllipsize(TextUtils.TruncateAt.END);
                        s59 s59Var = km4.y0;
                        dddVar.setTextColor(s59Var.r(dddVar).getText().e);
                        dddVar.setSingleLine();
                        c9 c9Var = new c9(21);
                        wcd wcdVar = (wcd) c9Var.b;
                        wcdVar.k = false;
                        wcdVar.d = s59Var.r(dddVar).getText().a;
                        c9Var.s(s59Var.r(dddVar).getText().g);
                        wcdVar.i = 0.0f;
                        c9Var.u(900L);
                        c9Var.r();
                        c9Var.v(a24.X(360 * dh4.c().getDisplayMetrics().density));
                        wcdVar.q = new LinearInterpolator();
                        wcd wcdVarI = c9Var.i();
                        dddVar.b.b(wcdVarI);
                        if (wcdVarI.j) {
                            dddVar.setLayerType(2, dddVar.a);
                        } else {
                            dddVar.setLayerType(0, null);
                        }
                        fja.d(dddVar);
                        nte.o.b(dddVar, yq4.b);
                        nea neaVar = this;
                        neaVar.getClass();
                        k77 k77Var = nea.L0[5];
                        dddVar.a(((Boolean) neaVar.x0.b).booleanValue());
                        neaVar.addView(dddVar);
                        return dddVar;
                    case 1:
                        mz9 mz9Var = new mz9(context);
                        mz9Var.setId(qhc.N0);
                        nea neaVar2 = this;
                        if (neaVar2.getForm() == fea.c) {
                            float f = 40;
                            layoutParams = new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        } else {
                            float f2 = 24;
                            layoutParams = new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
                        }
                        mz9Var.setLayoutParams(layoutParams);
                        mz9Var.setAvatarShape(dz9.a);
                        neaVar2.addView(mz9Var);
                        return mz9Var;
                    case 2:
                        ImageView imageView = new ImageView(context);
                        imageView.setId(qhc.O0);
                        float f3 = 16;
                        imageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)));
                        imageView.setImageDrawable(gq3.b(imageView.getContext(), phc.Y));
                        imageView.setImageTintList(ColorStateList.valueOf(km4.y0.r(imageView).getIcon().f));
                        this.addView(imageView);
                        return imageView;
                    default:
                        pea peaVar = new pea(context);
                        peaVar.setId(qhc.K0);
                        peaVar.setVisibility(8);
                        peaVar.setAlpha(0.0f);
                        peaVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        this.addView(peaVar);
                        return peaVar;
                }
            }
        });
        this.C0 = ez3.O(3, new qk8(18, this));
        final int i4 = 3;
        this.D0 = ez3.O(3, new s16() { // from class: uda
            @Override // defpackage.s16
            public final Object invoke() {
                ViewGroup.LayoutParams layoutParams;
                switch (i4) {
                    case 0:
                        ddd dddVar = new ddd(context);
                        dddVar.setId(qhc.L0);
                        dddVar.setEllipsize(TextUtils.TruncateAt.END);
                        s59 s59Var = km4.y0;
                        dddVar.setTextColor(s59Var.r(dddVar).getText().e);
                        dddVar.setSingleLine();
                        c9 c9Var = new c9(21);
                        wcd wcdVar = (wcd) c9Var.b;
                        wcdVar.k = false;
                        wcdVar.d = s59Var.r(dddVar).getText().a;
                        c9Var.s(s59Var.r(dddVar).getText().g);
                        wcdVar.i = 0.0f;
                        c9Var.u(900L);
                        c9Var.r();
                        c9Var.v(a24.X(360 * dh4.c().getDisplayMetrics().density));
                        wcdVar.q = new LinearInterpolator();
                        wcd wcdVarI = c9Var.i();
                        dddVar.b.b(wcdVarI);
                        if (wcdVarI.j) {
                            dddVar.setLayerType(2, dddVar.a);
                        } else {
                            dddVar.setLayerType(0, null);
                        }
                        fja.d(dddVar);
                        nte.o.b(dddVar, yq4.b);
                        nea neaVar = this;
                        neaVar.getClass();
                        k77 k77Var = nea.L0[5];
                        dddVar.a(((Boolean) neaVar.x0.b).booleanValue());
                        neaVar.addView(dddVar);
                        return dddVar;
                    case 1:
                        mz9 mz9Var = new mz9(context);
                        mz9Var.setId(qhc.N0);
                        nea neaVar2 = this;
                        if (neaVar2.getForm() == fea.c) {
                            float f = 40;
                            layoutParams = new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        } else {
                            float f2 = 24;
                            layoutParams = new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
                        }
                        mz9Var.setLayoutParams(layoutParams);
                        mz9Var.setAvatarShape(dz9.a);
                        neaVar2.addView(mz9Var);
                        return mz9Var;
                    case 2:
                        ImageView imageView = new ImageView(context);
                        imageView.setId(qhc.O0);
                        float f3 = 16;
                        imageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)));
                        imageView.setImageDrawable(gq3.b(imageView.getContext(), phc.Y));
                        imageView.setImageTintList(ColorStateList.valueOf(km4.y0.r(imageView).getIcon().f));
                        this.addView(imageView);
                        return imageView;
                    default:
                        pea peaVar = new pea(context);
                        peaVar.setId(qhc.K0);
                        peaVar.setVisibility(8);
                        peaVar.setAlpha(0.0f);
                        peaVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        this.addView(peaVar);
                        return peaVar;
                }
            }
        });
        this.H0 = new Rect();
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        addView(textView, new FrameLayout.LayoutParams(-2, -2));
        k();
        l();
        addOnLayoutChangeListener(new mp0(9, this));
        if (isLaidOut()) {
            e(this);
        }
    }

    public static final void d(nea neaVar, final dea deaVar) {
        View viewB;
        OneMeButton oneMeButton;
        neaVar.removeView(neaVar.F0);
        neaVar.removeView(neaVar.G0);
        Context context = neaVar.getContext();
        lea searchViewInteraction = neaVar.getSearchViewInteraction();
        boolean z = deaVar instanceof aea;
        View view = null;
        aea aeaVar = z ? (aea) deaVar : null;
        View viewB2 = xy6.B(context, aeaVar != null ? aeaVar.a : null, searchViewInteraction);
        if (viewB2 != null) {
            viewB2.setId(qhc.s0);
        } else {
            viewB2 = null;
        }
        neaVar.G0 = viewB2;
        Context context2 = neaVar.getContext();
        lea searchViewInteraction2 = neaVar.getSearchViewInteraction();
        pda customTheme = neaVar.getCustomTheme();
        if (z) {
            viewB = xy6.B(context2, ((aea) deaVar).b, searchViewInteraction2);
        } else {
            if (deaVar instanceof cea) {
                oneMeButton = new OneMeButton(context2, null);
                oneMeButton.setCustomTheme(customTheme);
                oneMeButton.d(Integer.valueOf(mnb.ic_more_vertical_filled_16), true);
                final int i = 0;
                a24.Z(oneMeButton, 300L, new View.OnClickListener() { // from class: ame
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i) {
                            case 0:
                                ((cea) deaVar).a.invoke(view2);
                                break;
                            case 1:
                                ((xda) deaVar).a.invoke(view2);
                                break;
                            default:
                                ((wda) deaVar).a.invoke(view2);
                                break;
                        }
                    }
                });
            } else if (deaVar instanceof xda) {
                oneMeButton = new OneMeButton(context2, null);
                oneMeButton.d(Integer.valueOf(mnb.ic_done_28), true);
                final int i2 = 1;
                a24.Z(oneMeButton, 300L, new View.OnClickListener() { // from class: ame
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i2) {
                            case 0:
                                ((cea) deaVar).a.invoke(view2);
                                break;
                            case 1:
                                ((xda) deaVar).a.invoke(view2);
                                break;
                            default:
                                ((wda) deaVar).a.invoke(view2);
                                break;
                        }
                    }
                });
            } else if (deaVar instanceof wda) {
                oneMeButton = new OneMeButton(context2, null);
                oneMeButton.d(Integer.valueOf(mnb.ic_cancel_outline_28), true);
                final int i3 = 2;
                a24.Z(oneMeButton, 300L, new View.OnClickListener() { // from class: ame
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i3) {
                            case 0:
                                ((cea) deaVar).a.invoke(view2);
                                break;
                            case 1:
                                ((xda) deaVar).a.invoke(view2);
                                break;
                            default:
                                ((wda) deaVar).a.invoke(view2);
                                break;
                        }
                    }
                });
            } else {
                if (!(deaVar instanceof yda)) {
                    throw new NoWhenBranchMatchedException();
                }
                viewB = null;
            }
            viewB = oneMeButton;
        }
        if (viewB != null) {
            viewB.setId(qhc.r0);
            view = viewB;
        }
        neaVar.F0 = view;
        if (view != null) {
            neaVar.addView(view);
            x87.H(view, a24.X(40 * dh4.c().getDisplayMetrics().density), a24.X(52 * dh4.c().getDisplayMetrics().density));
        }
        View view2 = neaVar.G0;
        if (view2 != null) {
            neaVar.addView(view2);
            x87.H(view2, a24.X(40 * dh4.c().getDisplayMetrics().density), a24.X(52 * dh4.c().getDisplayMetrics().density));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void e(defpackage.nea r7) {
        /*
            android.widget.TextView r0 = r7.y0
            int r1 = r0.getLeft()
            int r0 = r0.getRight()
            int r2 = r7.getHeight()
            android.graphics.Rect r3 = r7.H0
            r4 = 0
            r3.set(r1, r4, r0, r2)
            t97 r0 = r7.A0
            boolean r1 = r0.a()
            if (r1 == 0) goto L2e
            java.lang.Object r0 = r0.getValue()
            mz9 r0 = (defpackage.mz9) r0
            int r0 = r0.getLeft()
            int r1 = r3.left
            int r0 = java.lang.Math.min(r0, r1)
            r3.left = r0
        L2e:
            t97 r0 = r7.z0
            boolean r1 = r0.a()
            if (r1 == 0) goto L54
            java.lang.Object r0 = r0.getValue()
            ddd r0 = (defpackage.ddd) r0
            int r1 = r0.getLeft()
            int r2 = r3.left
            int r1 = java.lang.Math.min(r1, r2)
            r3.left = r1
            int r0 = r0.getRight()
            int r1 = r3.right
            int r0 = java.lang.Math.max(r0, r1)
            r3.right = r0
        L54:
            one.me.sdk.uikit.common.button.OneMeButton r0 = r7.E0
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L88
            android.view.TouchDelegate r5 = r0.getTouchDelegate()
            if (r5 == 0) goto L7d
            android.view.accessibility.AccessibilityNodeInfo$TouchDelegateInfo r5 = r5.getTouchDelegateInfo()
            if (r5 == 0) goto L7d
            int r6 = r5.getRegionCount()
            if (r6 > 0) goto L6e
            r5 = r2
            goto L72
        L6e:
            android.graphics.Region r5 = r5.getRegionAt(r4)
        L72:
            if (r5 == 0) goto L7d
            android.graphics.Rect r5 = r5.getBounds()
            if (r5 == 0) goto L7d
            int r5 = r5.right
            goto L7e
        L7d:
            r5 = r1
        L7e:
            int r0 = r0.getRight()
            int r0 = java.lang.Math.max(r5, r0)
            r3.left = r0
        L88:
            t97 r0 = r7.B0
            boolean r5 = r0.a()
            if (r5 == 0) goto La2
            java.lang.Object r0 = r0.getValue()
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            int r0 = r0.getRight()
            int r5 = r3.right
            int r0 = java.lang.Math.max(r0, r5)
            r3.right = r0
        La2:
            android.view.View r0 = r7.F0
            if (r0 == 0) goto Ld4
            android.view.TouchDelegate r5 = r0.getTouchDelegate()
            if (r5 == 0) goto Lc9
            android.view.accessibility.AccessibilityNodeInfo$TouchDelegateInfo r5 = r5.getTouchDelegateInfo()
            if (r5 == 0) goto Lc9
            int r6 = r5.getRegionCount()
            if (r6 > 0) goto Lba
            r5 = r2
            goto Lbe
        Lba:
            android.graphics.Region r5 = r5.getRegionAt(r4)
        Lbe:
            if (r5 == 0) goto Lc9
            android.graphics.Rect r5 = r5.getBounds()
            if (r5 == 0) goto Lc9
            int r5 = r5.left
            goto Lca
        Lc9:
            r5 = r1
        Lca:
            int r0 = r0.getLeft()
            int r0 = java.lang.Math.min(r5, r0)
            r3.right = r0
        Ld4:
            android.view.View r7 = r7.G0
            if (r7 == 0) goto L103
            android.view.TouchDelegate r0 = r7.getTouchDelegate()
            if (r0 == 0) goto Lf9
            android.view.accessibility.AccessibilityNodeInfo$TouchDelegateInfo r0 = r0.getTouchDelegateInfo()
            if (r0 == 0) goto Lf9
            int r5 = r0.getRegionCount()
            if (r5 > 0) goto Leb
            goto Lef
        Leb:
            android.graphics.Region r2 = r0.getRegionAt(r4)
        Lef:
            if (r2 == 0) goto Lf9
            android.graphics.Rect r0 = r2.getBounds()
            if (r0 == 0) goto Lf9
            int r1 = r0.left
        Lf9:
            int r7 = r7.getLeft()
            int r7 = java.lang.Math.min(r1, r7)
            r3.right = r7
        L103:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nea.e(nea):void");
    }

    private final pda getCurrentTheme() {
        pda customTheme = getCustomTheme();
        return customTheme == null ? km4.y0.r(this) : customTheme;
    }

    private final lea getSearchViewInteraction() {
        return (lea) this.C0.getValue();
    }

    private final int getVerticalPaddingOffset() {
        return (getPaddingTop() / 2) - (getPaddingBottom() / 2);
    }

    public static void h(View view, int i, int i2) {
        view.layout(i, i2, view.getMeasuredWidth() + i, view.getMeasuredHeight() + i2);
    }

    public static void i(View view, int i, int i2) {
        view.layout(i, i2 - (view.getMeasuredHeight() / 2), view.getMeasuredWidth() + i, view.getMeasuredHeight() + (i2 - (view.getMeasuredHeight() / 2)));
    }

    @Override // defpackage.cxc
    public final void a() {
        ((pea) this.D0.getValue()).a();
    }

    @Override // defpackage.cxc
    public final boolean b() {
        t97 t97Var = this.D0;
        return t97Var.a() && ((pea) t97Var.getValue()).b();
    }

    @Override // defpackage.cxc
    public final void c(String str, List list, s16 s16Var, u16 u16Var) {
        ((pea) this.D0.getValue()).c(str, list, s16Var, u16Var);
    }

    public final void f(boolean z) {
        this.J0 = !z;
        this.y0.setVisibility(z ? 0 : 8);
        t97 t97Var = this.z0;
        if (t97Var.a()) {
            ((ddd) t97Var.getValue()).setVisibility(z ? 0 : 8);
        }
        t97 t97Var2 = this.A0;
        if (t97Var2.a()) {
            ((mz9) t97Var2.getValue()).setVisibility(z ? 0 : 8);
        }
        t97 t97Var3 = this.B0;
        if (t97Var3.a()) {
            ((ImageView) t97Var3.getValue()).setVisibility(z ? 0 : 8);
        }
        OneMeButton oneMeButton = this.E0;
        if (oneMeButton != null) {
            oneMeButton.setVisibility(z ? 0 : 8);
        }
        View view = this.F0;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
        View view2 = this.G0;
        if (view2 != null) {
            view2.setVisibility(z ? 0 : 8);
        }
    }

    public final boolean g() {
        raa searchView = getSearchView();
        paa state = searchView != null ? searchView.getState() : null;
        return state == paa.c || state == paa.o || state == paa.b;
    }

    public final wia getActionsHorizontalPadding() {
        k77 k77Var = L0[4];
        return (wia) this.w0.b;
    }

    public final pda getCustomTheme() {
        k77 k77Var = L0[0];
        return (pda) this.a.b;
    }

    public final fea getForm() {
        k77 k77Var = L0[1];
        return (fea) this.b.b;
    }

    public final bea getLeftActions() {
        k77 k77Var = L0[3];
        return (bea) this.o.b;
    }

    public final dea getRightActions() {
        k77 k77Var = L0[2];
        return (dea) this.c.b;
    }

    public final raa getSearchView() {
        View view = this.F0;
        raa raaVar = view instanceof raa ? (raa) view : null;
        if (raaVar != null) {
            return raaVar;
        }
        View view2 = this.G0;
        if (view2 instanceof raa) {
            return (raa) view2;
        }
        return null;
    }

    public final TextView getTitle() {
        return this.y0;
    }

    public final int j(int i, int i2, int i3, int i4, View view, View view2) {
        int measuredWidth;
        if (view != null && view2 != null) {
            measureChild(view, i, i2);
            measureChild(view2, i, i2);
            return view2.getMeasuredWidth() + view.getMeasuredWidth() + i4 + i3;
        }
        if (view != null) {
            measureChild(view, i, i2);
            measuredWidth = view.getMeasuredWidth();
        } else {
            if (view2 == null) {
                return 0;
            }
            measureChild(view2, i, i2);
            measuredWidth = view2.getMeasuredWidth();
        }
        return measuredWidth + i3;
    }

    public final void k() {
        int iOrdinal = getForm().ordinal();
        TextView textView = this.y0;
        if (iOrdinal == 0) {
            nte.z.b(textView, yq4.b);
            textView.setTextColor(getCurrentTheme().getText().e);
            OneMeButton oneMeButton = this.E0;
            if (oneMeButton != null) {
                n06.c(oneMeButton, getLeftActions(), getCustomTheme());
            }
            View view = this.G0;
            if (view != null) {
                n06.d(view, getRightActions(), false);
            }
            View view2 = this.F0;
            if (view2 != null) {
                n06.d(view2, getRightActions(), true);
            }
        } else if (iOrdinal == 1) {
            nte.y.b(textView, yq4.b);
            textView.setTextColor(getCurrentTheme().getText().e);
            View view3 = this.G0;
            if (view3 != null) {
                n06.e(view3, getRightActions(), false);
            }
            View view4 = this.F0;
            if (view4 != null) {
                n06.e(view4, getRightActions(), true);
            }
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            nte.z.b(textView, yq4.b);
            textView.setTextColor(getCurrentTheme().getText().e);
            OneMeButton oneMeButton2 = this.E0;
            if (oneMeButton2 != null) {
                n06.c(oneMeButton2, getLeftActions(), getCustomTheme());
            }
            View view5 = this.G0;
            if (view5 != null) {
                n06.d(view5, getRightActions(), false);
            }
            View view6 = this.F0;
            if (view6 != null) {
                n06.d(view6, getRightActions(), true);
            }
        }
        t97 t97Var = this.z0;
        if (t97Var.a()) {
            ddd dddVar = (ddd) t97Var.getValue();
            k77 k77Var = L0[5];
            if (((Boolean) this.x0.b).booleanValue()) {
                nte.i.b(dddVar, yq4.b);
                dddVar.setTextColor(getCurrentTheme().getText().g);
            } else {
                nte.o.b(dddVar, yq4.b);
                dddVar.setTextColor(getCurrentTheme().getText().f);
            }
        }
    }

    public final void l() {
        int iOrdinal = getForm().ordinal();
        t97 t97Var = this.A0;
        TextView textView = this.y0;
        if (iOrdinal == 0) {
            textView.setGravity(17);
            if (t97Var.a()) {
                mz9 mz9Var = (mz9) t97Var.getValue();
                ViewGroup.LayoutParams layoutParams = mz9Var.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                float f = 24;
                layoutParams.width = a24.X(dh4.c().getDisplayMetrics().density * f);
                layoutParams.height = a24.X(f * dh4.c().getDisplayMetrics().density);
                mz9Var.setLayoutParams(layoutParams);
            }
            wia actionsHorizontalPadding = getActionsHorizontalPadding();
            int iIntValue = actionsHorizontalPadding != null ? ((Number) actionsHorizontalPadding.a).intValue() : a24.X(12 * dh4.c().getDisplayMetrics().density);
            wia actionsHorizontalPadding2 = getActionsHorizontalPadding();
            setPadding(iIntValue, 0, actionsHorizontalPadding2 != null ? ((Number) actionsHorizontalPadding2.b).intValue() : a24.X(12 * dh4.c().getDisplayMetrics().density), 0);
            return;
        }
        if (iOrdinal == 1) {
            textView.setGravity(8388611);
            if (t97Var.a()) {
                mz9 mz9Var2 = (mz9) t97Var.getValue();
                ViewGroup.LayoutParams layoutParams2 = mz9Var2.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                float f2 = 24;
                layoutParams2.width = a24.X(dh4.c().getDisplayMetrics().density * f2);
                layoutParams2.height = a24.X(f2 * dh4.c().getDisplayMetrics().density);
                mz9Var2.setLayoutParams(layoutParams2);
            }
            wia actionsHorizontalPadding3 = getActionsHorizontalPadding();
            int iIntValue2 = actionsHorizontalPadding3 != null ? ((Number) actionsHorizontalPadding3.a).intValue() : a24.X(16 * dh4.c().getDisplayMetrics().density);
            wia actionsHorizontalPadding4 = getActionsHorizontalPadding();
            setPadding(iIntValue2, 0, actionsHorizontalPadding4 != null ? ((Number) actionsHorizontalPadding4.b).intValue() : a24.X(12 * dh4.c().getDisplayMetrics().density), 0);
            return;
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        textView.setGravity(8388611);
        if (t97Var.a()) {
            mz9 mz9Var3 = (mz9) t97Var.getValue();
            ViewGroup.LayoutParams layoutParams3 = mz9Var3.getLayoutParams();
            if (layoutParams3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            float f3 = 40;
            layoutParams3.width = a24.X(dh4.c().getDisplayMetrics().density * f3);
            layoutParams3.height = a24.X(f3 * dh4.c().getDisplayMetrics().density);
            mz9Var3.setLayoutParams(layoutParams3);
        }
        wia actionsHorizontalPadding5 = getActionsHorizontalPadding();
        int iIntValue3 = actionsHorizontalPadding5 != null ? ((Number) actionsHorizontalPadding5.a).intValue() : a24.X(4 * dh4.c().getDisplayMetrics().density);
        wia actionsHorizontalPadding6 = getActionsHorizontalPadding();
        setPadding(iIntValue3, 0, actionsHorizontalPadding6 != null ? ((Number) actionsHorizontalPadding6.b).intValue() : a24.X(4 * dh4.c().getDisplayMetrics().density), 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        int verticalPaddingOffset;
        int measuredHeight2;
        int verticalPaddingOffset2;
        int measuredHeight3;
        int verticalPaddingOffset3;
        int iOrdinal = getForm().ordinal();
        t97 t97Var = this.A0;
        t97 t97Var2 = this.B0;
        TextView textView = this.y0;
        t97 t97Var3 = this.z0;
        t97 t97Var4 = this.D0;
        if (iOrdinal == 0) {
            View viewB = ek8.B(t97Var4);
            if (viewB != null) {
                i(viewB, getPaddingStart(), (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
                return;
            }
            OneMeButton oneMeButton = this.E0;
            if (oneMeButton != null) {
                oneMeButton.layout(getPaddingLeft(), ((getMeasuredHeight() / 2) - (oneMeButton.getMeasuredHeight() / 2)) + getVerticalPaddingOffset(), oneMeButton.getMeasuredWidth() + getPaddingLeft(), (oneMeButton.getMeasuredHeight() / 2) + (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
            }
            View viewB2 = ek8.B(t97Var3);
            if (viewB2 != null) {
                measuredHeight = (((getMeasuredHeight() - viewB2.getMeasuredHeight()) - textView.getMeasuredHeight()) - a24.X(2 * dh4.c().getDisplayMetrics().density)) / 2;
                verticalPaddingOffset = getVerticalPaddingOffset();
            } else {
                measuredHeight = (getMeasuredHeight() / 2) - (textView.getMeasuredHeight() / 2);
                verticalPaddingOffset = getVerticalPaddingOffset();
            }
            int i5 = measuredHeight + verticalPaddingOffset;
            View view = this.F0;
            View view2 = this.G0;
            if ((view2 instanceof raa) && g()) {
                raa raaVar = (raa) view2;
                raaVar.layout((getMeasuredWidth() - getPaddingRight()) - raaVar.getMeasuredWidth(), ((getMeasuredHeight() / 2) - (raaVar.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), getMeasuredWidth() - getPaddingRight(), (raaVar.getMeasuredWidth() / 2) + (getHeight() / 2) + getVerticalPaddingOffset());
            } else if (view != null && view2 != null) {
                view.layout((getMeasuredWidth() - getPaddingRight()) - view.getMeasuredWidth(), ((getMeasuredHeight() / 2) - (view.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), getMeasuredWidth() - getPaddingRight(), (view.getMeasuredWidth() / 2) + (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
                float f = 12;
                view2.layout(me4.p(f, dh4.c().getDisplayMetrics().density, xy6.s(view) - view2.getMeasuredWidth()), ((getMeasuredHeight() / 2) - (view2.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), me4.p(f, dh4.c().getDisplayMetrics().density, xy6.s(view)), (view2.getMeasuredWidth() / 2) + (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
            } else if (view2 != null) {
                view2.layout((getMeasuredWidth() - getPaddingRight()) - view2.getMeasuredWidth(), ((getMeasuredHeight() / 2) - (view2.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), getMeasuredWidth() - getPaddingRight(), (view2.getMeasuredWidth() / 2) + (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
            } else if (view != null) {
                view.layout((getMeasuredWidth() - getPaddingRight()) - view.getMeasuredWidth(), ((getMeasuredHeight() / 2) - (view.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), getMeasuredWidth() - getPaddingRight(), (view.getMeasuredWidth() / 2) + (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
            }
            View viewB3 = ek8.B(t97Var);
            View viewB4 = ek8.B(t97Var2);
            int measuredHeight4 = (textView.getMeasuredHeight() / 2) + i5;
            int measuredWidth = (((getMeasuredWidth() / 2) - (viewB3 != null ? (a24.X(8 * dh4.c().getDisplayMetrics().density) + viewB3.getMeasuredWidth()) / 2 : 0)) - (viewB4 != null ? (a24.X(2 * dh4.c().getDisplayMetrics().density) + viewB4.getMeasuredWidth()) / 2 : 0)) - (textView.getMeasuredWidth() / 2);
            if (viewB3 != null) {
                i(viewB3, measuredWidth, measuredHeight4);
                measuredWidth = rf0.b(8, dh4.c().getDisplayMetrics().density, viewB3.getMeasuredWidth(), measuredWidth);
            }
            h(textView, measuredWidth, i5);
            float f2 = 2;
            int iB = rf0.b(f2, dh4.c().getDisplayMetrics().density, textView.getMeasuredWidth(), measuredWidth);
            if (viewB4 != null) {
                i(viewB4, iB, measuredHeight4);
            }
            if (viewB2 != null) {
                int measuredWidth2 = (getMeasuredWidth() / 2) - (viewB2.getMeasuredWidth() / 2);
                View viewB5 = ek8.B(t97Var);
                h(viewB2, measuredWidth2, a24.X(f2 * dh4.c().getDisplayMetrics().density) + (viewB5 != null ? viewB5.getBottom() : textView.getBottom()));
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            View viewB6 = ek8.B(t97Var4);
            if (viewB6 != null) {
                i(viewB6, getPaddingStart(), (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
                return;
            }
            View viewB7 = ek8.B(t97Var3);
            if (viewB7 != null) {
                measuredHeight2 = (((getMeasuredHeight() - viewB7.getMeasuredHeight()) - textView.getMeasuredHeight()) - a24.X(2 * dh4.c().getDisplayMetrics().density)) / 2;
                verticalPaddingOffset2 = getVerticalPaddingOffset();
            } else {
                measuredHeight2 = (getMeasuredHeight() / 2) - (textView.getMeasuredHeight() / 2);
                verticalPaddingOffset2 = getVerticalPaddingOffset();
            }
            int i6 = measuredHeight2 + verticalPaddingOffset2;
            h(textView, getPaddingLeft(), i6);
            View viewB8 = ek8.B(t97Var2);
            if (viewB8 != null) {
                i(viewB8, me4.c(2, dh4.c().getDisplayMetrics().density, textView.getRight()), (textView.getMeasuredHeight() / 2) + i6);
            }
            if (viewB7 != null) {
                h(viewB7, getPaddingLeft(), a24.X(2 * dh4.c().getDisplayMetrics().density) + textView.getBottom());
            }
            View view3 = this.F0;
            View view4 = this.G0;
            if ((view4 instanceof raa) && g()) {
                raa raaVar2 = (raa) view4;
                raaVar2.layout((getMeasuredWidth() - getPaddingRight()) - raaVar2.getMeasuredWidth(), ((getMeasuredHeight() / 2) - (raaVar2.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), getMeasuredWidth() - getPaddingRight(), (raaVar2.getMeasuredWidth() / 2) + (getHeight() / 2) + getVerticalPaddingOffset());
                return;
            }
            if (view3 != null && view4 != null) {
                view3.layout((getMeasuredWidth() - getPaddingRight()) - view3.getMeasuredWidth(), ((getMeasuredHeight() / 2) - (view3.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), getMeasuredWidth() - getPaddingRight(), (view3.getMeasuredWidth() / 2) + (getHeight() / 2) + getVerticalPaddingOffset());
                float f3 = 16;
                view4.layout(me4.p(f3, dh4.c().getDisplayMetrics().density, xy6.s(view3) - view4.getMeasuredWidth()), ((getMeasuredHeight() / 2) - (view4.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), me4.p(f3, dh4.c().getDisplayMetrics().density, xy6.s(view3)), (view4.getMeasuredWidth() / 2) + (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
                return;
            } else if (view4 != null) {
                view4.layout((getMeasuredWidth() - getPaddingRight()) - view4.getMeasuredWidth(), ((getMeasuredHeight() / 2) - (view4.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), getMeasuredWidth() - getPaddingRight(), (view4.getMeasuredWidth() / 2) + (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
                return;
            } else {
                if (view3 != null) {
                    view3.layout((getMeasuredWidth() - getPaddingRight()) - view3.getMeasuredWidth(), ((getMeasuredHeight() / 2) - (view3.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), getMeasuredWidth() - getPaddingRight(), (view3.getMeasuredWidth() / 2) + (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
                    return;
                }
                return;
            }
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        View viewB9 = ek8.B(t97Var4);
        if (viewB9 != null) {
            i(viewB9, getPaddingStart(), (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
            return;
        }
        View viewB10 = ek8.B(t97Var3);
        if (viewB10 != null) {
            measuredHeight3 = ((getMeasuredHeight() - viewB10.getMeasuredHeight()) - textView.getMeasuredHeight()) / 2;
            verticalPaddingOffset3 = getVerticalPaddingOffset();
        } else {
            measuredHeight3 = (getMeasuredHeight() / 2) - (textView.getMeasuredHeight() / 2);
            verticalPaddingOffset3 = getVerticalPaddingOffset();
        }
        int i7 = measuredHeight3 + verticalPaddingOffset3;
        int paddingLeft = getPaddingLeft();
        OneMeButton oneMeButton2 = this.E0;
        if (oneMeButton2 != null) {
            oneMeButton2.layout(getPaddingLeft(), ((getMeasuredHeight() / 2) - (oneMeButton2.getMeasuredHeight() / 2)) + getVerticalPaddingOffset(), oneMeButton2.getMeasuredWidth() + getPaddingLeft(), (oneMeButton2.getMeasuredHeight() / 2) + (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
            paddingLeft += oneMeButton2.getMeasuredWidth();
        }
        View viewB11 = ek8.B(t97Var);
        if (viewB11 != null) {
            int iX = paddingLeft + (this.E0 != null ? a24.X(8 * dh4.c().getDisplayMetrics().density) / 2 : a24.X(8 * dh4.c().getDisplayMetrics().density));
            i(viewB11, iX, (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
            paddingLeft = iX + viewB11.getMeasuredWidth();
        }
        float f4 = 8;
        int iX2 = a24.X(dh4.c().getDisplayMetrics().density * f4) + paddingLeft;
        h(textView, iX2, i7);
        View viewB12 = ek8.B(t97Var2);
        if (viewB12 != null) {
            i(viewB12, me4.c(2, dh4.c().getDisplayMetrics().density, textView.getRight()), (textView.getMeasuredHeight() / 2) + i7);
        }
        if (viewB10 != null) {
            h(viewB10, iX2, textView.getBottom());
        }
        View view5 = this.F0;
        View view6 = this.G0;
        if ((view6 instanceof raa) && g()) {
            raa raaVar3 = (raa) view6;
            raaVar3.layout((getMeasuredWidth() - getPaddingRight()) - raaVar3.getMeasuredWidth(), ((getMeasuredHeight() / 2) - (raaVar3.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), getMeasuredWidth() - getPaddingRight(), (raaVar3.getMeasuredWidth() / 2) + (getHeight() / 2) + getVerticalPaddingOffset());
            return;
        }
        if (view5 != null && view6 != null) {
            view5.layout((getMeasuredWidth() - getPaddingRight()) - view5.getMeasuredWidth(), ((getMeasuredHeight() / 2) - (view5.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), getMeasuredWidth() - getPaddingRight(), (view5.getMeasuredWidth() / 2) + (getHeight() / 2) + getVerticalPaddingOffset());
            view6.layout(me4.p(f4, dh4.c().getDisplayMetrics().density, xy6.s(view5) - view6.getMeasuredWidth()), ((getMeasuredHeight() / 2) - (view6.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), me4.p(f4, dh4.c().getDisplayMetrics().density, xy6.s(view5)), (view6.getMeasuredWidth() / 2) + (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
        } else if (view6 != null) {
            view6.layout((getMeasuredWidth() - getPaddingRight()) - view6.getMeasuredWidth(), ((getMeasuredHeight() / 2) - (view6.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), getMeasuredWidth() - getPaddingRight(), (view6.getMeasuredWidth() / 2) + (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
        } else if (view5 != null) {
            view5.layout((getMeasuredWidth() - getPaddingRight()) - view5.getMeasuredWidth(), ((getMeasuredHeight() / 2) - (view5.getMeasuredWidth() / 2)) + getVerticalPaddingOffset(), getMeasuredWidth() - getPaddingRight(), (view5.getMeasuredWidth() / 2) + (getMeasuredHeight() / 2) + getVerticalPaddingOffset());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iOrdinal = getForm().ordinal();
        t97 t97Var = this.A0;
        TextView textView = this.y0;
        t97 t97Var2 = this.B0;
        t97 t97Var3 = this.z0;
        t97 t97Var4 = this.D0;
        if (iOrdinal == 0) {
            int size = View.MeasureSpec.getSize(i);
            int paddingTop = getPaddingTop() + a24.X(52 * dh4.c().getDisplayMetrics().density) + getPaddingBottom();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            View viewB = ek8.B(t97Var4);
            if (viewB != null) {
                viewB.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
            }
            if (viewB != null) {
                measureChild(viewB, i, i2);
            }
            float f = 12;
            int paddingRight = getPaddingRight() + j(i, i2, a24.X(16 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f), this.F0, this.G0);
            int paddingLeft2 = getPaddingLeft();
            OneMeButton oneMeButton = this.E0;
            if (oneMeButton != null) {
                measureChild(oneMeButton, i, i2);
                paddingLeft2 = rf0.b(f, dh4.c().getDisplayMetrics().density, oneMeButton.getMeasuredWidth(), paddingLeft2);
            }
            int iMax = size - (Math.max(paddingLeft2, paddingRight) * 2);
            View viewB2 = ek8.B(t97Var3);
            if (viewB2 != null) {
                viewB2.measure(View.MeasureSpec.makeMeasureSpec(iMax, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
            View viewB3 = ek8.B(t97Var);
            if (viewB3 != null) {
                measureChild(viewB3, i, i2);
                iMax -= a24.X(8 * dh4.c().getDisplayMetrics().density) + viewB3.getMeasuredWidth();
            }
            View viewB4 = ek8.B(t97Var2);
            if (viewB4 != null) {
                measureChild(viewB4, i, i2);
                iMax -= a24.X(2 * dh4.c().getDisplayMetrics().density) + viewB4.getMeasuredWidth();
            }
            textView.measure(View.MeasureSpec.makeMeasureSpec(iMax, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
            setMeasuredDimension(size, paddingTop);
            return;
        }
        if (iOrdinal == 1) {
            int size2 = View.MeasureSpec.getSize(i);
            int paddingBottom = getPaddingBottom() + getPaddingTop() + a24.X(52 * dh4.c().getDisplayMetrics().density);
            int paddingLeft3 = (size2 - getPaddingLeft()) - getPaddingRight();
            View viewB5 = ek8.B(t97Var4);
            if (viewB5 != null) {
                viewB5.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft3, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
            }
            int iJ = paddingLeft3 - j(i, i2, a24.X(16 * dh4.c().getDisplayMetrics().density), a24.X(12 * dh4.c().getDisplayMetrics().density), this.F0, this.G0);
            View viewB6 = ek8.B(t97Var3);
            if (viewB6 != null) {
                viewB6.measure(View.MeasureSpec.makeMeasureSpec(iJ, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
            View viewB7 = ek8.B(t97Var2);
            if (viewB7 != null) {
                measureChild(viewB7, i, i2);
                iJ -= a24.X(2 * dh4.c().getDisplayMetrics().density) + viewB7.getMeasuredWidth();
            }
            textView.measure(View.MeasureSpec.makeMeasureSpec(iJ, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
            setMeasuredDimension(size2, paddingBottom);
            return;
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int size3 = View.MeasureSpec.getSize(i);
        float f2 = 64;
        int paddingBottom2 = getPaddingBottom() + getPaddingTop() + a24.X(dh4.c().getDisplayMetrics().density * f2);
        int paddingLeft4 = (size3 - getPaddingLeft()) - getPaddingRight();
        View viewB8 = ek8.B(t97Var4);
        if (viewB8 != null) {
            viewB8.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft4, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom2, 1073741824));
        }
        float f3 = 8;
        int iJ2 = paddingLeft4 - j(i, i2, a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), this.F0, this.G0);
        OneMeButton oneMeButton2 = this.E0;
        if (oneMeButton2 != null) {
            measureChild(oneMeButton2, i, i2);
            iJ2 -= oneMeButton2.getMeasuredWidth();
        }
        View viewB9 = ek8.B(t97Var);
        if (viewB9 != null) {
            measureChild(viewB9, i, i2);
            iJ2 -= a24.X(f3 * dh4.c().getDisplayMetrics().density) + (viewB9.getMeasuredWidth() + (this.E0 != null ? a24.X(dh4.c().getDisplayMetrics().density * f3) / 2 : a24.X(dh4.c().getDisplayMetrics().density * f3)));
        }
        View viewB10 = ek8.B(t97Var3);
        if (viewB10 != null) {
            viewB10.measure(View.MeasureSpec.makeMeasureSpec(iJ2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        View viewB11 = ek8.B(t97Var2);
        if (viewB11 != null) {
            measureChild(viewB11, i, i2);
            iJ2 -= a24.X(2 * dh4.c().getDisplayMetrics().density) + viewB11.getMeasuredWidth();
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(iJ2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        setMeasuredDimension(size3, getPaddingBottom() + getPaddingTop() + a24.X(f2 * dh4.c().getDisplayMetrics().density));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        s59 s59Var = km4.y0;
        km4 km4VarN = s59Var.n(getContext());
        pda currentTheme = getCurrentTheme();
        km4VarN.getClass();
        km4.c(this, currentTheme);
        k();
        t97 t97Var = this.z0;
        if (t97Var.a()) {
            ddd dddVar = (ddd) t97Var.getValue();
            CharSequence text = dddVar.getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            Object[] spans = spanned != null ? spanned.getSpans(0, dddVar.getText().length(), mhe.class) : null;
            if (spans == null) {
                spans = new mhe[0];
            }
            for (Object obj : spans) {
                mhe mheVar = (mhe) obj;
                mheVar.onThemeChanged(getCurrentTheme());
                tge.b(dddVar, mheVar);
            }
        }
        t97 t97Var2 = this.B0;
        if (t97Var2.a()) {
            ImageView imageView = (ImageView) t97Var2.getValue();
            imageView.setImageTintList(ColorStateList.valueOf(s59Var.r(imageView).getIcon().f));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        TouchDelegate touchDelegate;
        View view;
        TouchDelegate touchDelegate2;
        View view2;
        TouchDelegate touchDelegate3;
        OneMeButton oneMeButton;
        if (motionEvent == null || this.J0) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 1) {
            if (this.H0.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                s16 s16Var = this.K0;
                if (s16Var != null) {
                    s16Var.invoke();
                }
                performClick();
                return true;
            }
        }
        OneMeButton oneMeButton2 = this.E0;
        if (oneMeButton2 != null && (touchDelegate3 = oneMeButton2.getTouchDelegate()) != null && touchDelegate3.onTouchEvent(motionEvent)) {
            if (motionEvent.getAction() == 1 && (oneMeButton = this.E0) != null) {
                oneMeButton.performClick();
            }
            return true;
        }
        View view3 = this.G0;
        if (view3 != null && (touchDelegate2 = view3.getTouchDelegate()) != null && touchDelegate2.onTouchEvent(motionEvent)) {
            if (motionEvent.getAction() == 1 && (view2 = this.G0) != null) {
                view2.performClick();
            }
            return true;
        }
        View view4 = this.F0;
        if (view4 != null && (touchDelegate = view4.getTouchDelegate()) != null && touchDelegate.onTouchEvent(motionEvent) && motionEvent.getAction() == 1 && (view = this.F0) != null) {
            view.performClick();
        }
        return true;
    }

    public final void setActionsHorizontalPadding(wia wiaVar) {
        this.w0.o1(this, L0[4], wiaVar);
    }

    public final void setAvatar(eea eeaVar) {
        if (getForm() == fea.b) {
            throw new IllegalStateException("setAvatar can't be applied for Form.Main");
        }
        t97 t97Var = this.A0;
        int i = 8;
        if (eeaVar != null) {
            mz9 mz9Var = (mz9) t97Var.getValue();
            mz9Var.g(new ub0(eeaVar.b, eeaVar.c), true);
            mz9Var.setAvatarUrl(eeaVar.a);
            mz9.h(mz9Var, eeaVar.d, null, 30);
            if (!g() && !this.J0) {
                i = 0;
            }
            mz9Var.setVisibility(i);
        } else if (t97Var.a()) {
            ((mz9) t97Var.getValue()).setVisibility(8);
        }
        if (g()) {
            return;
        }
        requestLayout();
    }

    public final void setAvatarAlpha(float f) {
        t97 t97Var = this.A0;
        if (t97Var.a()) {
            ((mz9) t97Var.getValue()).setAlpha(f);
        }
    }

    public final void setCustomTheme(pda pdaVar) {
        this.a.o1(this, L0[0], pdaVar);
    }

    public final void setDropdownRotationProgress(float f) {
        t97 t97Var = this.B0;
        if (t97Var.a()) {
            ((ImageView) t97Var.getValue()).setRotation(gwf.i(f, 0.0f, 1.0f) * 180.0f);
        }
    }

    public final void setForm(fea feaVar) {
        this.b.o1(this, L0[1], feaVar);
    }

    public final void setLeftActions(bea beaVar) {
        this.o.o1(this, L0[3], beaVar);
    }

    public final void setRightActions(dea deaVar) {
        this.c.o1(this, L0[2], deaVar);
    }

    public final void setShowDropdown(boolean z) {
        ((View) this.B0.getValue()).setVisibility(z ? 0 : 8);
        requestLayout();
    }

    public final void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public final void setTextShimmerEnabled(boolean z) {
        this.x0.o1(this, L0[5], Boolean.valueOf(z));
    }

    public final void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public final void setTitleAlpha(float f) {
        this.y0.setAlpha(f);
    }

    public final void setTitleClickListener(s16 s16Var) {
        this.K0 = s16Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public final void setSubtitle(CharSequence charSequence) {
        this.I0 = charSequence != null;
        t97 t97Var = this.z0;
        if (charSequence != null) {
            ((ddd) t97Var.getValue()).setText(charSequence);
            ((View) t97Var.getValue()).setVisibility((g() || this.J0) ? 8 : 0);
        } else if (t97Var.a()) {
            ((ddd) t97Var.getValue()).setVisibility(8);
        }
        if (g()) {
            return;
        }
        requestLayout();
    }

    public final void setTitle(CharSequence charSequence) {
        this.y0.setText(charSequence);
    }
}
