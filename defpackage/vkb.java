package defpackage;

import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import one.me.chatscreen.mediabar.MediaBarWidget;
import ru.ok.tamtam.android.widgets.quickcamera.CameraxCameraApiView;

/* loaded from: classes2.dex */
public final class vkb extends FrameLayout {
    public static final float L0 = dh4.c().getDisplayMetrics().density * 24.0f;
    public final v7a A0;
    public final Chronometer B0;
    public final LinearLayout C0;
    public final v7a D0;
    public final dt1 E0;
    public final v7a F0;
    public final v7a G0;
    public final FrameLayout H0;
    public final t97 I0;
    public final t97 J0;
    public final t97 K0;
    public final FloatEvaluator a;
    public boolean b;
    public ValueAnimator c;
    public ykb o;
    public ExecutorService w0;
    public e3 x0;
    public final CameraxCameraApiView y0;
    public final AppCompatImageView z0;

    public vkb(Context context) {
        super(context, null, 0, 0);
        this.a = new FloatEvaluator();
        CameraxCameraApiView cameraxCameraApiView = new CameraxCameraApiView(context, null, 14);
        cameraxCameraApiView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.y0 = cameraxCameraApiView;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        s59 s59Var = km4.y0;
        s59Var.r(appCompatImageView);
        appCompatImageView.setImageTintList(ColorStateList.valueOf(-1));
        appCompatImageView.setImageResource(zhc.l);
        this.z0 = appCompatImageView;
        v7a v7aVar = new v7a(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388659);
        float f = 12;
        float f2 = 6;
        layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        v7aVar.setLayoutParams(layoutParams);
        s7a s7aVar = s7a.b;
        v7aVar.setMode(s7aVar);
        int i = zhc.u;
        float f3 = L0;
        v7aVar.a(f3, i, "M12 10.586L5.734 4.32c-0.39-0.39-1.024-0.39-1.414 0-0.39 0.39-0.39 1.023 0 1.414L10.586 12 4.32 18.266c-0.39 0.39-0.39 1.024 0 1.414 0.39 0.39 1.023 0.39 1.414 0L12 13.414l6.266 6.266c0.39 0.39 1.024 0.39 1.414 0 0.39-0.39 0.39-1.024 0-1.414L13.414 12l6.266-6.266c0.39-0.39 0.39-1.023 0-1.414-0.39-0.39-1.024-0.39-1.414 0L12 10.586z");
        final int i2 = 0;
        a24.Z(v7aVar, 300L, new View.OnClickListener(this) { // from class: qkb
            public final /* synthetic */ vkb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object value;
                ns1 ns1Var;
                Object value2;
                Object obj;
                kkb kkbVar = kkb.a;
                vkb vkbVar = this.b;
                switch (i2) {
                    case 0:
                        e3 e3Var = vkbVar.x0;
                        if (e3Var != null) {
                            int i3 = lt1.E0;
                            lt1 lt1Var = (lt1) e3Var.a;
                            lt1Var.a(false, true);
                            kt1 listener = lt1Var.getListener();
                            if (listener != null) {
                                xg9.g(((MediaBarWidget) listener).o, mnc.CHAT_ATTACH_PICKER);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ykb ykbVar = vkbVar.o;
                        grd grdVar = (ykbVar != null ? ykbVar : null).y0;
                        do {
                            value = grdVar.getValue();
                            int iOrdinal = ((ns1) value).ordinal();
                            if (iOrdinal == 0) {
                                ns1Var = ns1.b;
                            } else if (iOrdinal != 1) {
                                ns1Var = ns1.a;
                                if (iOrdinal != 2 && iOrdinal != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                ns1Var = ns1.c;
                            }
                        } while (!grdVar.b(value, ns1Var));
                        return;
                    case 2:
                        ykb ykbVar2 = vkbVar.o;
                        if (ykbVar2 == null) {
                            ykbVar2 = null;
                        }
                        ykbVar2.getClass();
                        udd.q("QuickCameraViewModel", "onClickTake()");
                        grd grdVar2 = ykbVar2.x0;
                        lkb lkbVar = (lkb) grdVar2.getValue();
                        boolean z = lkbVar instanceof hkb;
                        l05 l05Var = ykbVar2.z0;
                        if (z) {
                            grdVar2.m(null, ikb.a);
                            taf.o(l05Var, ekb.a);
                            return;
                        }
                        if (lkbVar instanceof ikb) {
                            return;
                        }
                        if (!(lkbVar instanceof kkb)) {
                            if (!(lkbVar instanceof jkb)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            grdVar2.m(null, kkbVar);
                            taf.o(l05Var, dkb.a);
                            return;
                        }
                        if (!ykbVar2.B0.h()) {
                            taf.o(ykbVar2.A0, nkb.a);
                            return;
                        } else {
                            grdVar2.m(null, new jkb(SystemClock.elapsedRealtime()));
                            taf.o(l05Var, new ckb(((mg5) ykbVar2.X).n(ykbVar2.Y.a())));
                            return;
                        }
                    case 3:
                        vkbVar.getCameraApi().f(!vkbVar.getCameraApi().j());
                        return;
                    default:
                        ykb ykbVar3 = vkbVar.o;
                        grd grdVar3 = (ykbVar3 != null ? ykbVar3 : null).x0;
                        do {
                            value2 = grdVar3.getValue();
                            obj = (lkb) value2;
                            if (obj instanceof hkb) {
                                obj = kkbVar;
                            } else if (obj instanceof kkb) {
                                obj = hkb.a;
                            } else if (!(obj instanceof jkb) && !(obj instanceof ikb)) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } while (!grdVar3.b(value2, obj));
                        return;
                }
            }
        });
        this.A0 = v7aVar;
        Chronometer chronometer = new Chronometer(context);
        s59Var.r(chronometer);
        chronometer.setTextColor(-1);
        this.B0 = chronometer;
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 1);
        float f4 = 16;
        layoutParams2.setMargins(((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, a24.X(dh4.c().getDisplayMetrics().density * f4), ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
        linearLayout.setLayoutParams(layoutParams2);
        linearLayout.setOrientation(0);
        linearLayout.setVerticalGravity(16);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 12.0f);
        js.D(gradientDrawable, s59Var.r(linearLayout).b().e);
        linearLayout.setBackground(gradientDrawable);
        float f5 = 8;
        linearLayout.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(dh4.c().getDisplayMetrics().density * f5), a24.X(f4 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f5));
        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context, null);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f));
        layoutParams3.setMargins(((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin, ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin, a24.X(f5 * dh4.c().getDisplayMetrics().density), ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin);
        appCompatImageView2.setLayoutParams(layoutParams3);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        js.D(gradientDrawable2, s59Var.r(appCompatImageView2).e().a);
        gradientDrawable2.setCornerRadius(dh4.c().getDisplayMetrics().density * 6.0f);
        appCompatImageView2.setImageDrawable(gradientDrawable2);
        linearLayout.addView(appCompatImageView2);
        linearLayout.addView(chronometer);
        this.C0 = linearLayout;
        v7a v7aVar2 = new v7a(context);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2, 8388661);
        layoutParams4.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(f * dh4.c().getDisplayMetrics().density), ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin);
        v7aVar2.setLayoutParams(layoutParams4);
        v7aVar2.setMode(s7aVar);
        final int i3 = 1;
        a24.Z(v7aVar2, 300L, new View.OnClickListener(this) { // from class: qkb
            public final /* synthetic */ vkb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object value;
                ns1 ns1Var;
                Object value2;
                Object obj;
                kkb kkbVar = kkb.a;
                vkb vkbVar = this.b;
                switch (i3) {
                    case 0:
                        e3 e3Var = vkbVar.x0;
                        if (e3Var != null) {
                            int i32 = lt1.E0;
                            lt1 lt1Var = (lt1) e3Var.a;
                            lt1Var.a(false, true);
                            kt1 listener = lt1Var.getListener();
                            if (listener != null) {
                                xg9.g(((MediaBarWidget) listener).o, mnc.CHAT_ATTACH_PICKER);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ykb ykbVar = vkbVar.o;
                        grd grdVar = (ykbVar != null ? ykbVar : null).y0;
                        do {
                            value = grdVar.getValue();
                            int iOrdinal = ((ns1) value).ordinal();
                            if (iOrdinal == 0) {
                                ns1Var = ns1.b;
                            } else if (iOrdinal != 1) {
                                ns1Var = ns1.a;
                                if (iOrdinal != 2 && iOrdinal != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                ns1Var = ns1.c;
                            }
                        } while (!grdVar.b(value, ns1Var));
                        return;
                    case 2:
                        ykb ykbVar2 = vkbVar.o;
                        if (ykbVar2 == null) {
                            ykbVar2 = null;
                        }
                        ykbVar2.getClass();
                        udd.q("QuickCameraViewModel", "onClickTake()");
                        grd grdVar2 = ykbVar2.x0;
                        lkb lkbVar = (lkb) grdVar2.getValue();
                        boolean z = lkbVar instanceof hkb;
                        l05 l05Var = ykbVar2.z0;
                        if (z) {
                            grdVar2.m(null, ikb.a);
                            taf.o(l05Var, ekb.a);
                            return;
                        }
                        if (lkbVar instanceof ikb) {
                            return;
                        }
                        if (!(lkbVar instanceof kkb)) {
                            if (!(lkbVar instanceof jkb)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            grdVar2.m(null, kkbVar);
                            taf.o(l05Var, dkb.a);
                            return;
                        }
                        if (!ykbVar2.B0.h()) {
                            taf.o(ykbVar2.A0, nkb.a);
                            return;
                        } else {
                            grdVar2.m(null, new jkb(SystemClock.elapsedRealtime()));
                            taf.o(l05Var, new ckb(((mg5) ykbVar2.X).n(ykbVar2.Y.a())));
                            return;
                        }
                    case 3:
                        vkbVar.getCameraApi().f(!vkbVar.getCameraApi().j());
                        return;
                    default:
                        ykb ykbVar3 = vkbVar.o;
                        grd grdVar3 = (ykbVar3 != null ? ykbVar3 : null).x0;
                        do {
                            value2 = grdVar3.getValue();
                            obj = (lkb) value2;
                            if (obj instanceof hkb) {
                                obj = kkbVar;
                            } else if (obj instanceof kkb) {
                                obj = hkb.a;
                            } else if (!(obj instanceof jkb) && !(obj instanceof ikb)) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } while (!grdVar3.b(value2, obj));
                        return;
                }
            }
        });
        this.D0 = v7aVar2;
        dt1 dt1Var = new dt1(context);
        float f6 = 72;
        dt1Var.setLayoutParams(new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f6), a24.X(f6 * dh4.c().getDisplayMetrics().density), 17));
        final int i4 = 2;
        a24.Z(dt1Var, 300L, new View.OnClickListener(this) { // from class: qkb
            public final /* synthetic */ vkb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object value;
                ns1 ns1Var;
                Object value2;
                Object obj;
                kkb kkbVar = kkb.a;
                vkb vkbVar = this.b;
                switch (i4) {
                    case 0:
                        e3 e3Var = vkbVar.x0;
                        if (e3Var != null) {
                            int i32 = lt1.E0;
                            lt1 lt1Var = (lt1) e3Var.a;
                            lt1Var.a(false, true);
                            kt1 listener = lt1Var.getListener();
                            if (listener != null) {
                                xg9.g(((MediaBarWidget) listener).o, mnc.CHAT_ATTACH_PICKER);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ykb ykbVar = vkbVar.o;
                        grd grdVar = (ykbVar != null ? ykbVar : null).y0;
                        do {
                            value = grdVar.getValue();
                            int iOrdinal = ((ns1) value).ordinal();
                            if (iOrdinal == 0) {
                                ns1Var = ns1.b;
                            } else if (iOrdinal != 1) {
                                ns1Var = ns1.a;
                                if (iOrdinal != 2 && iOrdinal != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                ns1Var = ns1.c;
                            }
                        } while (!grdVar.b(value, ns1Var));
                        return;
                    case 2:
                        ykb ykbVar2 = vkbVar.o;
                        if (ykbVar2 == null) {
                            ykbVar2 = null;
                        }
                        ykbVar2.getClass();
                        udd.q("QuickCameraViewModel", "onClickTake()");
                        grd grdVar2 = ykbVar2.x0;
                        lkb lkbVar = (lkb) grdVar2.getValue();
                        boolean z = lkbVar instanceof hkb;
                        l05 l05Var = ykbVar2.z0;
                        if (z) {
                            grdVar2.m(null, ikb.a);
                            taf.o(l05Var, ekb.a);
                            return;
                        }
                        if (lkbVar instanceof ikb) {
                            return;
                        }
                        if (!(lkbVar instanceof kkb)) {
                            if (!(lkbVar instanceof jkb)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            grdVar2.m(null, kkbVar);
                            taf.o(l05Var, dkb.a);
                            return;
                        }
                        if (!ykbVar2.B0.h()) {
                            taf.o(ykbVar2.A0, nkb.a);
                            return;
                        } else {
                            grdVar2.m(null, new jkb(SystemClock.elapsedRealtime()));
                            taf.o(l05Var, new ckb(((mg5) ykbVar2.X).n(ykbVar2.Y.a())));
                            return;
                        }
                    case 3:
                        vkbVar.getCameraApi().f(!vkbVar.getCameraApi().j());
                        return;
                    default:
                        ykb ykbVar3 = vkbVar.o;
                        grd grdVar3 = (ykbVar3 != null ? ykbVar3 : null).x0;
                        do {
                            value2 = grdVar3.getValue();
                            obj = (lkb) value2;
                            if (obj instanceof hkb) {
                                obj = kkbVar;
                            } else if (obj instanceof kkb) {
                                obj = hkb.a;
                            } else if (!(obj instanceof jkb) && !(obj instanceof ikb)) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } while (!grdVar3.b(value2, obj));
                        return;
                }
            }
        });
        this.E0 = dt1Var;
        v7a v7aVar3 = new v7a(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2, 17);
        float f7 = 90;
        layoutParams5.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f7), ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin, ((ViewGroup.MarginLayoutParams) layoutParams5).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin);
        v7aVar3.setLayoutParams(layoutParams5);
        v7aVar3.setMode(s7aVar);
        v7aVar3.a(f3, zhc.b0, "M16.472 8C15.374 6.772 13.777 6 12 6c-2.974 0-5.443 2.164-5.918 5.004C5.992 11.55 5.552 12 5 12s-1.006-0.45-0.938-0.998C4.552 7.055 7.92 4 12 4c2.39 0 4.534 1.047 6 2.708V5c0-0.552 0.448-1 1-1s1 0.448 1 1v4c0 0.552-0.448 1-1 1h-4c-0.552 0-1-0.448-1-1s0.448-1 1-1h1.472zM10 15c0-0.552-0.448-1-1-1H5c-0.552 0-1 0.448-1 1v4c0 0.552 0.448 1 1 1s1-0.448 1-1v-1.708C7.466 18.952 9.61 20 12 20c4.08 0 7.447-3.055 7.938-7.002C20.007 12.45 19.552 12 19 12c-0.552 0-0.991 0.451-1.082 0.996C17.443 15.836 14.975 18 12 18c-1.777 0-3.374-0.773-4.472-2H9c0.552 0 1-0.448 1-1z");
        final int i5 = 3;
        a24.Z(v7aVar3, 300L, new View.OnClickListener(this) { // from class: qkb
            public final /* synthetic */ vkb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object value;
                ns1 ns1Var;
                Object value2;
                Object obj;
                kkb kkbVar = kkb.a;
                vkb vkbVar = this.b;
                switch (i5) {
                    case 0:
                        e3 e3Var = vkbVar.x0;
                        if (e3Var != null) {
                            int i32 = lt1.E0;
                            lt1 lt1Var = (lt1) e3Var.a;
                            lt1Var.a(false, true);
                            kt1 listener = lt1Var.getListener();
                            if (listener != null) {
                                xg9.g(((MediaBarWidget) listener).o, mnc.CHAT_ATTACH_PICKER);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ykb ykbVar = vkbVar.o;
                        grd grdVar = (ykbVar != null ? ykbVar : null).y0;
                        do {
                            value = grdVar.getValue();
                            int iOrdinal = ((ns1) value).ordinal();
                            if (iOrdinal == 0) {
                                ns1Var = ns1.b;
                            } else if (iOrdinal != 1) {
                                ns1Var = ns1.a;
                                if (iOrdinal != 2 && iOrdinal != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                ns1Var = ns1.c;
                            }
                        } while (!grdVar.b(value, ns1Var));
                        return;
                    case 2:
                        ykb ykbVar2 = vkbVar.o;
                        if (ykbVar2 == null) {
                            ykbVar2 = null;
                        }
                        ykbVar2.getClass();
                        udd.q("QuickCameraViewModel", "onClickTake()");
                        grd grdVar2 = ykbVar2.x0;
                        lkb lkbVar = (lkb) grdVar2.getValue();
                        boolean z = lkbVar instanceof hkb;
                        l05 l05Var = ykbVar2.z0;
                        if (z) {
                            grdVar2.m(null, ikb.a);
                            taf.o(l05Var, ekb.a);
                            return;
                        }
                        if (lkbVar instanceof ikb) {
                            return;
                        }
                        if (!(lkbVar instanceof kkb)) {
                            if (!(lkbVar instanceof jkb)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            grdVar2.m(null, kkbVar);
                            taf.o(l05Var, dkb.a);
                            return;
                        }
                        if (!ykbVar2.B0.h()) {
                            taf.o(ykbVar2.A0, nkb.a);
                            return;
                        } else {
                            grdVar2.m(null, new jkb(SystemClock.elapsedRealtime()));
                            taf.o(l05Var, new ckb(((mg5) ykbVar2.X).n(ykbVar2.Y.a())));
                            return;
                        }
                    case 3:
                        vkbVar.getCameraApi().f(!vkbVar.getCameraApi().j());
                        return;
                    default:
                        ykb ykbVar3 = vkbVar.o;
                        grd grdVar3 = (ykbVar3 != null ? ykbVar3 : null).x0;
                        do {
                            value2 = grdVar3.getValue();
                            obj = (lkb) value2;
                            if (obj instanceof hkb) {
                                obj = kkbVar;
                            } else if (obj instanceof kkb) {
                                obj = hkb.a;
                            } else if (!(obj instanceof jkb) && !(obj instanceof ikb)) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } while (!grdVar3.b(value2, obj));
                        return;
                }
            }
        });
        this.F0 = v7aVar3;
        v7a v7aVar4 = new v7a(context);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2, 17);
        layoutParams6.setMargins(((ViewGroup.MarginLayoutParams) layoutParams6).leftMargin, ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin, a24.X(f7 * dh4.c().getDisplayMetrics().density), ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin);
        v7aVar4.setLayoutParams(layoutParams6);
        v7aVar4.setMode(s7aVar);
        final int i6 = 4;
        a24.Z(v7aVar4, 300L, new View.OnClickListener(this) { // from class: qkb
            public final /* synthetic */ vkb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object value;
                ns1 ns1Var;
                Object value2;
                Object obj;
                kkb kkbVar = kkb.a;
                vkb vkbVar = this.b;
                switch (i6) {
                    case 0:
                        e3 e3Var = vkbVar.x0;
                        if (e3Var != null) {
                            int i32 = lt1.E0;
                            lt1 lt1Var = (lt1) e3Var.a;
                            lt1Var.a(false, true);
                            kt1 listener = lt1Var.getListener();
                            if (listener != null) {
                                xg9.g(((MediaBarWidget) listener).o, mnc.CHAT_ATTACH_PICKER);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ykb ykbVar = vkbVar.o;
                        grd grdVar = (ykbVar != null ? ykbVar : null).y0;
                        do {
                            value = grdVar.getValue();
                            int iOrdinal = ((ns1) value).ordinal();
                            if (iOrdinal == 0) {
                                ns1Var = ns1.b;
                            } else if (iOrdinal != 1) {
                                ns1Var = ns1.a;
                                if (iOrdinal != 2 && iOrdinal != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                ns1Var = ns1.c;
                            }
                        } while (!grdVar.b(value, ns1Var));
                        return;
                    case 2:
                        ykb ykbVar2 = vkbVar.o;
                        if (ykbVar2 == null) {
                            ykbVar2 = null;
                        }
                        ykbVar2.getClass();
                        udd.q("QuickCameraViewModel", "onClickTake()");
                        grd grdVar2 = ykbVar2.x0;
                        lkb lkbVar = (lkb) grdVar2.getValue();
                        boolean z = lkbVar instanceof hkb;
                        l05 l05Var = ykbVar2.z0;
                        if (z) {
                            grdVar2.m(null, ikb.a);
                            taf.o(l05Var, ekb.a);
                            return;
                        }
                        if (lkbVar instanceof ikb) {
                            return;
                        }
                        if (!(lkbVar instanceof kkb)) {
                            if (!(lkbVar instanceof jkb)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            grdVar2.m(null, kkbVar);
                            taf.o(l05Var, dkb.a);
                            return;
                        }
                        if (!ykbVar2.B0.h()) {
                            taf.o(ykbVar2.A0, nkb.a);
                            return;
                        } else {
                            grdVar2.m(null, new jkb(SystemClock.elapsedRealtime()));
                            taf.o(l05Var, new ckb(((mg5) ykbVar2.X).n(ykbVar2.Y.a())));
                            return;
                        }
                    case 3:
                        vkbVar.getCameraApi().f(!vkbVar.getCameraApi().j());
                        return;
                    default:
                        ykb ykbVar3 = vkbVar.o;
                        grd grdVar3 = (ykbVar3 != null ? ykbVar3 : null).x0;
                        do {
                            value2 = grdVar3.getValue();
                            obj = (lkb) value2;
                            if (obj instanceof hkb) {
                                obj = kkbVar;
                            } else if (obj instanceof kkb) {
                                obj = hkb.a;
                            } else if (!(obj instanceof jkb) && !(obj instanceof ikb)) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } while (!grdVar3.b(value2, obj));
                        return;
                }
            }
        });
        this.G0 = v7aVar4;
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -2, 80);
        layoutParams7.setMargins(((ViewGroup.MarginLayoutParams) layoutParams7).leftMargin, ((ViewGroup.MarginLayoutParams) layoutParams7).topMargin, ((ViewGroup.MarginLayoutParams) layoutParams7).rightMargin, a24.X(64 * dh4.c().getDisplayMetrics().density));
        frameLayout.setLayoutParams(layoutParams7);
        frameLayout.addView(v7aVar4);
        frameLayout.addView(dt1Var);
        frameLayout.addView(v7aVar3);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout2.setAlpha(0.0f);
        frameLayout2.addView(v7aVar);
        frameLayout2.addView(linearLayout);
        frameLayout2.addView(v7aVar2);
        frameLayout2.addView(frameLayout);
        ek8.g(frameLayout2, new sy6(3, new up0(3, 3, false)), null);
        this.H0 = frameLayout2;
        this.I0 = ez3.O(3, new t2a(context, 13));
        this.J0 = ez3.O(3, new t2a(context, 14));
        this.K0 = ez3.O(3, new t2a(context, 15));
        addView(cameraxCameraApiView);
        addView(appCompatImageView);
        addView(frameLayout2);
        setBackgroundColor(-16777216);
    }

    public static final void a(vkb vkbVar, ns1 ns1Var) {
        Drawable flashOffDrawable;
        String str;
        int iOrdinal = ns1Var.ordinal();
        if (iOrdinal == 0) {
            flashOffDrawable = vkbVar.getFlashOffDrawable();
        } else if (iOrdinal == 1) {
            flashOffDrawable = vkbVar.getFlashOnDrawable();
        } else if (iOrdinal == 2) {
            flashOffDrawable = vkbVar.getFlashAutoDrawable();
        } else {
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            flashOffDrawable = vkbVar.getFlashOnDrawable();
        }
        int iOrdinal2 = ns1Var.ordinal();
        if (iOrdinal2 != 0) {
            str = "M14.16 3.854l-7.786 8.384 3.643 0.52c1.23 0.176 1.987 1.439 1.563 2.607l-1.74 4.781 7.786-8.384-3.643-0.52c-1.23-0.176-1.987-1.439-1.563-2.607l1.74-4.781zm0.285-3.248c1.098-1.181 3.025-0.003 2.474 1.512l-2.6 7.152 4.576 0.653c1.181 0.17 1.686 1.596 0.874 2.47l-10.214 11c-1.097 1.182-3.025 0.004-2.474-1.51l2.601-7.153-4.577-0.653c-1.181-0.17-1.686-1.596-0.874-2.47l10.214-11z";
            if (iOrdinal2 != 1) {
                if (iOrdinal2 == 2) {
                    str = "M14.919 2.118c0.55-1.515-1.376-2.693-2.474-1.512l-10.214 11c-0.812 0.875-0.307 2.302 0.874 2.47l4.577 0.654-2.6 7.152c-0.552 1.515 1.376 2.693 2.473 1.511l10.214-11c0.812-0.874 0.307-2.3-0.874-2.47L12.318 9.27l2.6-7.152zM4.374 12.238l7.785-8.384-1.739 4.781c-0.424 1.168 0.333 2.431 1.563 2.607l3.643 0.52-7.785 8.384 1.739-4.782c0.424-1.168-0.333-2.43-1.563-2.606l-3.643-0.52zm15.456 3.843c-0.53-1.428-2.546-1.438-3.09-0.015l-2.181 5.713c-0.177 0.464 0.055 0.984 0.52 1.162 0.464 0.177 0.984-0.056 1.162-0.52l0.395-1.036h3.239l0.38 1.028c0.174 0.466 0.691 0.704 1.158 0.53 0.466-0.172 0.703-0.69 0.53-1.156l-2.114-5.706zm-0.622 3.504L18.28 17.08l-0.956 2.504h1.884z";
                } else if (iOrdinal2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        } else {
            str = "M10 5.792c0-0.301 0.133-0.571 0.344-0.755l4.101-4.43c1.098-1.182 3.025-0.004 2.474 1.51l-1.643 4.52h0.002l-0.33 0.9-0.561 1.543-0.003-0.003-0.07 0.192 0.306 0.044 4.275 0.61c1.181 0.17 1.686 1.596 0.874 2.47l-1 1.069c-0.182 0.188-0.437 0.305-0.72 0.305-0.552 0-1-0.448-1-1 0-0.302 0.134-0.573 0.346-0.756l0.23-0.249-0.649-0.092-0.008-0.008-1.668-0.23-2.855-2.866 0.972-2.68h0.003l0.74-2.032-2.372 2.553C11.605 6.641 11.32 6.792 11 6.792c-0.552 0-1-0.448-1-1z M7.101 8.516L3.293 4.707c-0.39-0.39-0.39-1.024 0-1.414 0.39-0.39 1.024-0.39 1.414 0l16 16c0.39 0.39 0.39 1.024 0 1.414-0.39 0.39-1.024 0.39-1.414 0l-3.756-3.756-5.982 6.443c-1.097 1.181-3.025 0.003-2.474-1.512l2.601-7.152-4.577-0.653c-1.181-0.17-1.686-1.596-0.874-2.47l2.87-3.091zm7.02 7.02L8.518 9.93l-2.143 2.307 3.643 0.52c1.23 0.176 1.987 1.439 1.563 2.607l-1.74 4.781 4.282-4.61z";
        }
        aba abaVar = vkbVar.D0.c;
        abaVar.setImageDrawable(flashOffDrawable);
        abaVar.w0 = h2g.f(str);
        abaVar.o = L0;
        abaVar.invalidate();
        vkbVar.getCameraApi().setFlash(ns1Var.name());
    }

    public static final void b(vkb vkbVar, float f, float f2, float f3, float f4, float f5) {
        AppCompatImageView appCompatImageView = vkbVar.z0;
        Float fValueOf = Float.valueOf(f);
        Float fValueOf2 = Float.valueOf(f2);
        FloatEvaluator floatEvaluator = vkbVar.a;
        appCompatImageView.setAlpha(floatEvaluator.evaluate(f5, (Number) fValueOf, (Number) fValueOf2).floatValue());
        vkbVar.H0.setAlpha(floatEvaluator.evaluate(f5, (Number) Float.valueOf(f3), (Number) Float.valueOf(f4)).floatValue());
    }

    private final Drawable getFlashAutoDrawable() {
        return (Drawable) this.I0.getValue();
    }

    private final Drawable getFlashOffDrawable() {
        return (Drawable) this.K0.getValue();
    }

    private final Drawable getFlashOnDrawable() {
        return (Drawable) this.J0.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.b) {
            return false;
        }
        if (keyEvent.getKeyCode() != 25 && keyEvent.getKeyCode() != 24) {
            return false;
        }
        int action = keyEvent.getAction();
        return action == 0 || action == 1;
    }

    public final os1 getCameraApi() {
        return this.y0;
    }
}
