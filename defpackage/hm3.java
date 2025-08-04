package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: classes2.dex */
public final class hm3 extends ViewGroup implements i04, yxc, i0c, zq8, vxc {
    public final mz9 A0;
    public final t97 B0;
    public final t97 C0;
    public final h04 D0;
    public final int E0;
    public boolean F0;
    public final nzb a;
    public final uq8 b;
    public final txc c;
    public final u16 o;
    public final r7e w0;
    public final zxc x0;
    public final TextView y0;
    public final TextView z0;

    public hm3(final Context context, h87 h87Var) {
        final int i = 0;
        final int i2 = 1;
        nzb nzbVar = new nzb();
        uq8 uq8Var = new uq8();
        txc txcVar = new txc();
        super(context);
        this.a = nzbVar;
        this.b = uq8Var;
        this.c = txcVar;
        this.o = h87Var;
        this.w0 = new r7e(new nl1(21, this));
        this.x0 = new zxc(this);
        TextView textView = new TextView(context);
        nge ngeVar = nte.a;
        jp2.i.b(textView, yq4.b);
        textView.setTextColor(getTitleColor());
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        this.y0 = textView;
        TextView textView2 = new TextView(context);
        jp2.f.b(textView2, yq4.b);
        textView2.setTextColor(getSubtitleColor());
        this.z0 = textView2;
        mz9 mz9Var = new mz9(context);
        this.A0 = mz9Var;
        this.B0 = ez3.O(3, new s16() { // from class: gm3
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return hm3.a(context, this);
                    default:
                        return hm3.b(context, this);
                }
            }
        });
        this.C0 = ez3.O(3, new s16() { // from class: gm3
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return hm3.a(context, this);
                    default:
                        return hm3.b(context, this);
                }
            }
        });
        h04 h04Var = new h04(context);
        h04Var.setBackgroundEnabled$message_list_release(false);
        this.D0 = h04Var;
        this.E0 = 4;
        nzbVar.b = this;
        uq8Var.b = this;
        txcVar.b = this;
        setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        float f = 44;
        addView(mz9Var, new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        addView(textView, new ViewGroup.LayoutParams(-2, -2));
        addView(textView2, new ViewGroup.LayoutParams(-2, -2));
        addView(h04Var, new ViewGroup.LayoutParams(-2, -2));
        setClipChildren(true);
        setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        lu7 lu7Var = on8.y;
        pda pdaVarR = km4.y0.r(this);
        lu7Var.getClass();
        setBackground(lu7.g(pdaVarR));
        setWillNotDraw(false);
        setTransitionGroup(true);
    }

    public static AppCompatImageView a(Context context, hm3 hm3Var) {
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setBackground(hm3Var.getIconBackground());
        int iX = a24.X(4 * dh4.c().getDisplayMetrics().density);
        appCompatImageView.setPadding(iX, iX, iX, iX);
        float f = 32;
        hm3Var.addView(appCompatImageView, new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        appCompatImageView.requestLayout();
        return appCompatImageView;
    }

    public static AppCompatImageView b(Context context, hm3 hm3Var) {
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setBackground(hm3Var.getIconBackground());
        int iX = a24.X(4 * dh4.c().getDisplayMetrics().density);
        appCompatImageView.setPadding(iX, iX, iX, iX);
        float f = 32;
        hm3Var.addView(appCompatImageView, new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        appCompatImageView.requestLayout();
        return appCompatImageView;
    }

    public static ShapeDrawable d(hm3 hm3Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(hm3Var.getIconBackgroundColor());
        return shapeDrawable;
    }

    private final dr0 getColors() {
        return km4.y0.r(this).a().a(this.F0);
    }

    private final ShapeDrawable getIconBackground() {
        return (ShapeDrawable) this.w0.getValue();
    }

    private final int getIconBackgroundColor() {
        return getColors().a.g;
    }

    private final int getIconColor() {
        return getColors().c.d;
    }

    private final int getSubtitleColor() {
        return getColors().b.e;
    }

    private final int getTitleColor() {
        return getColors().b.d;
    }

    private final void setSubtitle(CharSequence charSequence) {
        this.z0.setText(charSequence);
    }

    private final void setTitle(CharSequence charSequence) {
        this.y0.setText(charSequence);
    }

    @Override // defpackage.zq8
    public final void c(dr0 dr0Var) {
        this.b.c(dr0Var);
    }

    public final void e() {
        this.y0.setTextColor(getTitleColor());
        this.z0.setTextColor(getSubtitleColor());
        getIconBackground().getPaint().setColor(getIconBackgroundColor());
        this.D0.setTextColor$message_list_release(getColors().c.a);
        t97 t97Var = this.C0;
        if (t97Var.a()) {
            ((AppCompatImageView) t97Var.getValue()).setImageTintList(ColorStateList.valueOf(getIconColor()));
        }
        t97 t97Var2 = this.B0;
        if (t97Var2.a()) {
            ((AppCompatImageView) t97Var2.getValue()).setImageTintList(ColorStateList.valueOf(getIconColor()));
        }
    }

    @Override // defpackage.i0c
    public final void f(yr8 yr8Var, boolean z) {
        this.a.f(yr8Var, z);
    }

    @Override // defpackage.i04
    public final void g(CharSequence charSequence, boolean z) {
        k77[] k77VarArr = h04.H0;
        this.D0.c(charSequence, false);
    }

    public int getAliasWidthWithPaddings() {
        return this.c.h0();
    }

    public final void h(t97 t97Var, Drawable drawable) {
        if (drawable == null) {
            if (t97Var.a()) {
                AppCompatImageView appCompatImageView = (AppCompatImageView) t97Var.getValue();
                appCompatImageView.setImageDrawable(null);
                appCompatImageView.setVisibility(8);
                return;
            }
            return;
        }
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) t97Var.getValue();
        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
        appCompatImageView2.setPadding(iX, iX, iX, iX);
        appCompatImageView2.setImageDrawable(drawable);
        appCompatImageView2.setImageTintList(ColorStateList.valueOf(getIconColor()));
        appCompatImageView2.setVisibility(0);
    }

    public final void i(final ag3 ag3Var) {
        this.F0 = ag3Var.g;
        setTitle(ag3Var.b);
        setSubtitle(ag3Var.h);
        dz9 dz9Var = dz9.a;
        mz9 mz9Var = this.A0;
        mz9Var.setAvatarShape(dz9Var);
        mz9Var.g(new ub0(ag3Var.e, ag3Var.a), true);
        mz9Var.setAvatarUrl(ag3Var.d);
        t97 t97Var = this.C0;
        h(t97Var, ag3Var.j);
        t97 t97Var2 = this.B0;
        h(t97Var2, ag3Var.i);
        if (t97Var.a()) {
            final int i = 0;
            a24.Z((AppCompatImageView) t97Var.getValue(), 300L, new View.OnClickListener(this) { // from class: fm3
                public final /* synthetic */ hm3 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            ag3 ag3Var2 = ag3Var;
                            this.b.o.invoke(new rv8(ag3Var2.k, ag3Var2));
                            break;
                        default:
                            ag3 ag3Var3 = ag3Var;
                            this.b.o.invoke(new sv8(ag3Var3.k, ag3Var3));
                            break;
                    }
                }
            });
        }
        if (t97Var2.a()) {
            final int i2 = 1;
            a24.Z((AppCompatImageView) t97Var2.getValue(), 300L, new View.OnClickListener(this) { // from class: fm3
                public final /* synthetic */ hm3 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i2) {
                        case 0:
                            ag3 ag3Var2 = ag3Var;
                            this.b.o.invoke(new rv8(ag3Var2.k, ag3Var2));
                            break;
                        default:
                            ag3 ag3Var3 = ag3Var;
                            this.b.o.invoke(new sv8(ag3Var3.k, ag3Var3));
                            break;
                    }
                }
            });
        }
    }

    @Override // defpackage.i0c
    public final void k(dr0 dr0Var, boolean z) {
        this.a.k(dr0Var, z);
    }

    @Override // defpackage.zq8
    public final void l() {
        this.b.l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iB;
        float f;
        int measuredHeight;
        int iX;
        float f2 = 8;
        int iX2 = a24.X(dh4.c().getDisplayMetrics().density * f2);
        float f3 = 10;
        int iX3 = a24.X(dh4.c().getDisplayMetrics().density * f3);
        int iX4 = a24.X(32 * dh4.c().getDisplayMetrics().density);
        int iX5 = a24.X(dh4.c().getDisplayMetrics().density * f3);
        zxc zxcVar = this.x0;
        if (ek8.L(zxcVar.b)) {
            zxcVar.c(iX5, iX3);
            iB = rf0.b(4, dh4.c().getDisplayMetrics().density, zxcVar.a(), iX3);
        } else {
            iB = iX3;
        }
        txc txcVar = this.c;
        if (ek8.L((t97) txcVar.c) && ek8.L(zxcVar.b)) {
            txcVar.T((getMeasuredWidth() - iX5) - txcVar.L(), ((zxcVar.a() / 2) - (txcVar.K() / 2)) + iX3);
        }
        uq8 uq8Var = this.b;
        if (ek8.L((t97) uq8Var.c)) {
            uq8Var.T(iX5, iB);
            iB = rf0.b(4, dh4.c().getDisplayMetrics().density, uq8Var.K(), iB);
        }
        mz9 mz9Var = this.A0;
        int measuredWidth = mz9Var.getMeasuredWidth() + iX2 + iX5;
        TextView textView = this.y0;
        int measuredHeight2 = textView.getMeasuredHeight();
        TextView textView2 = this.z0;
        if (textView2.getMeasuredHeight() + measuredHeight2 > mz9Var.getMeasuredHeight()) {
            n1g.D(textView, measuredWidth, iB, 0, 12);
            n1g.D(textView2, measuredWidth, textView.getBottom(), 0, 12);
            iX = a24.X(((textView2.getMeasuredHeight() + textView.getMeasuredHeight()) / 2.0f) + textView.getTop());
            n1g.D(mz9Var, iX5, iX - (mz9Var.getMeasuredHeight() / 2), 0, 12);
            measuredHeight = textView2.getMeasuredHeight() + textView.getMeasuredHeight() + iB;
            f = f3;
        } else {
            n1g.D(mz9Var, iX5, iB, 0, 12);
            int measuredHeight3 = (mz9Var.getMeasuredHeight() / 2) + iB;
            f = f3;
            n1g.C(textView, measuredWidth, measuredHeight3 - textView.getMeasuredHeight(), textView.getMeasuredWidth() + measuredWidth, textView.getMeasuredHeight() + measuredHeight3);
            n1g.D(textView2, measuredWidth, measuredHeight3, 0, 12);
            measuredHeight = mz9Var.getMeasuredHeight() + iB;
            iX = measuredHeight3;
        }
        int i5 = iX - (iX4 / 2);
        int measuredWidth2 = getMeasuredWidth() - iX3;
        t97 t97Var = this.C0;
        if (ek8.L(t97Var)) {
            int i6 = measuredWidth2 - iX4;
            n1g.C((AppCompatImageView) t97Var.getValue(), i6, i5, measuredWidth2, i5 + iX4);
            measuredWidth2 = i6 - iX2;
        }
        t97 t97Var2 = this.B0;
        if (ek8.L(t97Var2)) {
            n1g.C((AppCompatImageView) t97Var2.getValue(), measuredWidth2 - iX4, i5, measuredWidth2, iX4 + i5);
        }
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.T(a24.X(dh4.c().getDisplayMetrics().density * f), me4.c(f2, dh4.c().getDisplayMetrics().density, measuredHeight));
            nzbVar.K();
        }
        int measuredWidth3 = getMeasuredWidth();
        h04 h04Var = this.D0;
        int measuredWidth4 = (measuredWidth3 - h04Var.getMeasuredWidth()) - iX2;
        int iP = me4.p(6, dh4.c().getDisplayMetrics().density, getMeasuredHeight() - h04Var.getMeasuredHeight());
        int measuredWidth5 = h04Var.getMeasuredWidth() + measuredWidth4;
        int measuredHeight4 = h04Var.getMeasuredHeight() + iP;
        View view = (View) h04Var.getParent();
        if (xy6.w(h04Var)) {
            h04Var.layout(view.getMeasuredWidth() - measuredWidth5, iP, view.getMeasuredWidth() - measuredWidth4, measuredHeight4);
        } else {
            h04Var.layout(measuredWidth4, iP, measuredWidth5, measuredHeight4);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iX;
        int iB;
        int size = View.MeasureSpec.getSize(i);
        float f = 10;
        int iL = rf0.l(f, dh4.c().getDisplayMetrics().density, 2, size);
        int iX2 = a24.X(32 * dh4.c().getDisplayMetrics().density);
        int iX3 = a24.X(44 * dh4.c().getDisplayMetrics().density);
        float f2 = 8;
        int iX4 = a24.X(dh4.c().getDisplayMetrics().density * f2);
        int iX5 = a24.X(dh4.c().getDisplayMetrics().density * f);
        t97 t97Var = this.C0;
        int i3 = iX2 + iX4;
        Integer numValueOf = Integer.valueOf(i3);
        if (!ek8.L(t97Var)) {
            numValueOf = 0;
        }
        int iIntValue = iL - numValueOf.intValue();
        t97 t97Var2 = this.B0;
        Integer numValueOf2 = Integer.valueOf(i3);
        if (!ek8.L(t97Var2)) {
            numValueOf2 = 0;
        }
        int iIntValue2 = (((iIntValue - numValueOf2.intValue()) - (iX3 + iX4)) - iX5) - iX5;
        txc txcVar = this.c;
        boolean zL = ek8.L((t97) txcVar.c);
        zxc zxcVar = this.x0;
        if (zL && ek8.L(zxcVar.b)) {
            txcVar.U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
        }
        if (ek8.L(zxcVar.b)) {
            zxcVar.d(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            iX = me4.c(this.E0, dh4.c().getDisplayMetrics().density, zxcVar.a() + iX4);
        } else {
            iX = a24.X(dh4.c().getDisplayMetrics().density * f);
        }
        uq8 uq8Var = this.b;
        if (ek8.L((t97) uq8Var.c)) {
            uq8Var.U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            iX += uq8Var.K();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iX3, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iX3, 1073741824);
        mz9 mz9Var = this.A0;
        mz9Var.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        TextView textView = this.y0;
        textView.measure(View.MeasureSpec.makeMeasureSpec(iIntValue2, 1073741824), i2);
        TextView textView2 = this.z0;
        textView2.measure(View.MeasureSpec.makeMeasureSpec(iIntValue2, Integer.MIN_VALUE), i2);
        if (ek8.L(t97Var)) {
            ((AppCompatImageView) t97Var.getValue()).measure(View.MeasureSpec.makeMeasureSpec(iX2, 1073741824), i2);
        }
        if (ek8.L(t97Var2)) {
            ((AppCompatImageView) t97Var2.getValue()).measure(View.MeasureSpec.makeMeasureSpec(iX2, 1073741824), i2);
        }
        int iMax = Math.max(mz9Var.getMeasuredHeight(), textView2.getMeasuredHeight() + textView.getMeasuredHeight()) + iX;
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            iMax = rf0.b(f2, dh4.c().getDisplayMetrics().density, nzbVar.K(), iMax);
        }
        h04 h04Var = this.D0;
        h04Var.measure(i, i2);
        float f3 = 6;
        int iC = me4.c(f, dh4.c().getDisplayMetrics().density, h04Var.getMeasuredWidth() + me4.c(f3, dh4.c().getDisplayMetrics().density, nzbVar.L()));
        if (!ek8.L((t97) nzbVar.c) || iC >= iL) {
            iB = rf0.b(f3, dh4.c().getDisplayMetrics().density, h04Var.getMeasuredHeight(), iMax);
        } else {
            iB = me4.c(f, dh4.c().getDisplayMetrics().density, iMax);
        }
        setMeasuredDimension(size, iB);
    }

    @Override // defpackage.i0c
    public final void q(boolean z) {
        this.a.q(z);
    }

    @Override // defpackage.vxc
    public void setAlias(Layout layout) {
        this.c.setAlias(layout);
    }

    @Override // defpackage.vxc
    public void setAliasColor(int i) {
        this.c.setAliasColor(i);
    }

    @Override // defpackage.i0c
    public void setChipObserver(syb sybVar) {
        this.a.setChipObserver(sybVar);
    }

    @Override // defpackage.i04
    public void setDateBackgroundColor(int i) {
    }

    @Override // defpackage.i04
    public void setDateTextColor(int i) {
        this.D0.setTextColor$message_list_release(i);
    }

    @Override // defpackage.i04
    public void setDateViewStatus(dcf dcfVar) {
        this.D0.setStatus$message_list_release(dcfVar);
    }

    @Override // defpackage.zq8
    public void setForwardClickListener(u16 u16Var) {
        this.b.X = u16Var;
    }

    @Override // defpackage.i0c
    public void setIsIncoming(boolean z) {
        this.a.o = z;
    }

    @Override // defpackage.zq8
    public void setLink(tq8 tq8Var) {
        this.b.setLink(tq8Var);
    }

    @Override // defpackage.i0c
    public void setOnClickListener(u16 u16Var) {
        this.a.X = u16Var;
    }

    @Override // defpackage.zq8
    public void setReplyClickListener(i26 i26Var) {
        this.b.o = i26Var;
    }

    @Override // defpackage.yxc
    public void setSenderName(Layout layout) {
        this.x0.e(layout);
    }

    @Override // defpackage.yxc
    public void setSenderNameColor(int i) {
        this.x0.f(i);
    }

    @Override // defpackage.i0c
    public void setStackFromEnd(boolean z) {
        this.a.Z = z;
    }
}
