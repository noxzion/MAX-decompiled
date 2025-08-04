package one.me.chatscreen.search;

import android.content.res.ColorStateList;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.a06;
import defpackage.a24;
import defpackage.avf;
import defpackage.bf3;
import defpackage.ck5;
import defpackage.crc;
import defpackage.dh4;
import defpackage.drc;
import defpackage.ex9;
import defpackage.ez3;
import defpackage.hc9;
import defpackage.hr1;
import defpackage.hw9;
import defpackage.ik5;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.mrc;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.s16;
import defpackage.t97;
import defpackage.urd;
import defpackage.wia;
import defpackage.wua;
import defpackage.wx3;
import defpackage.x54;
import java.util.ArrayList;
import kotlin.Metadata;
import one.me.chatscreen.search.SearchMessageBottomWidget;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, d2 = {"Lone/me/chatscreen/search/SearchMessageBottomWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "(Ljava/lang/String;Lx54;)V", "chat-screen_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class SearchMessageBottomWidget extends Widget {
    public static final /* synthetic */ k77[] w0 = {new hc9(SearchMessageBottomWidget.class, "parentScopeId", "getParentScopeId-IluPPks()Ljava/lang/String;"), m4b.g(m7c.a, SearchMessageBottomWidget.class, "searchResultTextView", "getSearchResultTextView()Landroidx/appcompat/widget/AppCompatTextView;", 0), new khb(SearchMessageBottomWidget.class, "upButton", "getUpButton()Landroidx/appcompat/widget/AppCompatImageView;", 0), new khb(SearchMessageBottomWidget.class, "downButton", "getDownButton()Landroidx/appcompat/widget/AppCompatImageView;", 0), new khb(SearchMessageBottomWidget.class, "separatorView", "getSeparatorView()Landroid/view/View;", 0)};
    public final nl0 X;
    public boolean Y;
    public boolean Z;
    public final t97 a;
    public final nl0 b;
    public final nl0 c;
    public final nl0 o;

    public SearchMessageBottomWidget(String str, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str))));
    }

    public final AppCompatImageView l0() {
        k77 k77Var = w0[3];
        return (AppCompatImageView) this.o.getValue();
    }

    public final AppCompatTextView m0() {
        k77 k77Var = w0[1];
        return (AppCompatTextView) this.b.getValue();
    }

    public final View n0() {
        k77 k77Var = w0[4];
        return (View) this.X.getValue();
    }

    public final AppCompatImageView o0() {
        k77 k77Var = w0[2];
        return (AppCompatImageView) this.c.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        float f = 12;
        float f2 = 4;
        constraintLayout.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        constraintLayout.setMinHeight(a24.X(44 * dh4.c().getDisplayMetrics().density));
        constraintLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        constraintLayout.addView(m0());
        constraintLayout.addView(o0());
        constraintLayout.addView(n0());
        constraintLayout.addView(l0());
        urd.B(new wua(this, null, 11, false), constraintLayout);
        bf3 bf3VarP = a06.p(constraintLayout);
        int id = m0().getId();
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 7, o0().getId(), 6);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id, 4));
        bf3VarP.d(id, 4, 0, 4);
        bf3VarP.g(id).d.l0 = true;
        bf3VarP.g(id).d.w = 0.0f;
        int id2 = o0().getId();
        bf3VarP.d(id2, 3, 0, 3);
        bf3VarP.d(id2, 7, n0().getId(), 6);
        float f3 = 10;
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id2, 4));
        bf3VarP.d(id2, 4, 0, 4);
        int id3 = n0().getId();
        bf3VarP.d(id3, 3, 0, 3);
        bf3VarP.d(id3, 7, l0().getId(), 6);
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id3, 4));
        bf3VarP.d(id3, 4, 0, 4);
        int id4 = l0().getId();
        bf3VarP.d(id4, 3, 0, 3);
        bf3VarP.d(id4, 7, 0, 7);
        bf3VarP.d(id4, 4, 0, 4);
        bf3VarP.a(constraintLayout);
        return constraintLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        p0().q();
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ex9 ex9VarH = getRouter().h();
        if (ex9VarH != null) {
            ex9VarH.b(p0().X);
        }
        ez3.N(new ck5(p0().Y, new crc(view, this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(new ik5(wx3.e(p0().w0, this.lifecycleOwner.R(), ob7.o), 2), new drc(this, null), 5), getViewLifecycleScope());
    }

    public final mrc p0() {
        return (mrc) this.a.getValue();
    }

    public final void q0(AppCompatImageView appCompatImageView, boolean z) {
        appCompatImageView.setImageTintList(ColorStateList.valueOf(z ? r0().b.a : r0().b.b));
    }

    public final avf r0() {
        return km4.y0.n(getContext()).g().a().d();
    }

    public SearchMessageBottomWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        jr jrVar = new jr(inc.class, Widget.ARG_SCOPE_ID);
        k77 k77Var = w0[0];
        this.a = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, mrc.class, null);
        final int i = 0;
        this.b = binding(new s16(this) { // from class: arc
            public final /* synthetic */ SearchMessageBottomWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                final int i2 = 1;
                s59 s59Var = km4.y0;
                final SearchMessageBottomWidget searchMessageBottomWidget = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = SearchMessageBottomWidget.w0;
                        AppCompatTextView appCompatTextView = new AppCompatTextView(searchMessageBottomWidget.getContext(), null);
                        appCompatTextView.setId(j2a.d);
                        appCompatTextView.setMaxLines(1);
                        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                        nte.m.b(appCompatTextView, yq4.b);
                        appCompatTextView.setTextColor(ColorStateList.valueOf(s59Var.r(appCompatTextView).a().d().b.b));
                        appCompatTextView.setText(k2a.g);
                        appCompatTextView.setLayoutParams(new re3(-2, -2));
                        return appCompatTextView;
                    case 1:
                        k77[] k77VarArr2 = SearchMessageBottomWidget.w0;
                        AppCompatImageView appCompatImageView = new AppCompatImageView(searchMessageBottomWidget.getContext(), null);
                        appCompatImageView.setId(j2a.g);
                        float f = 32;
                        appCompatImageView.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        appCompatImageView.setImageResource(i2a.d);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView).a().d().b.b));
                        appCompatImageView.setContentDescription(appCompatImageView.getContext().getString(k2a.i));
                        int iX = a24.X(4 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        a24.Z(appCompatImageView, 300L, new View.OnClickListener() { // from class: brc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                SearchMessageBottomWidget searchMessageBottomWidget2 = searchMessageBottomWidget;
                                switch (i2) {
                                    case 0:
                                        if (searchMessageBottomWidget2.Z) {
                                            ki2 ki2Var = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i3 = ki2Var.d;
                                            if (i3 - 1 >= 0) {
                                                int i4 = i3 - 1;
                                                ki2Var.d = i4;
                                                hi2 hi2Var = ki2Var.g;
                                                if (hi2Var != null) {
                                                    hi2Var.d(i4, ki2Var.k);
                                                }
                                                hi2 hi2Var2 = ki2Var.g;
                                                if (hi2Var2 != null) {
                                                    hi2Var2.e((ds8) ki2Var.f.get(ki2Var.d - 1));
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        if (searchMessageBottomWidget2.Y) {
                                            ki2 ki2Var2 = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i5 = ki2Var2.d + 1;
                                            ArrayList arrayList = ki2Var2.f;
                                            if (i5 <= arrayList.size()) {
                                                int i6 = ki2Var2.d + 1;
                                                ki2Var2.d = i6;
                                                hi2 hi2Var3 = ki2Var2.g;
                                                if (hi2Var3 != null) {
                                                    hi2Var3.d(i6, ki2Var2.k);
                                                }
                                                hi2 hi2Var4 = ki2Var2.g;
                                                if (hi2Var4 != null) {
                                                    hi2Var4.e((ds8) arrayList.get(ki2Var2.d - 1));
                                                }
                                                if (ki2Var2.d + 1 <= arrayList.size() && ki2Var2.g != null) {
                                                }
                                            }
                                            String str = ki2Var2.c;
                                            if (ki2Var2.h && arrayList.size() - ki2Var2.d < 5 && ki2Var2.j != 0 && str != null && str.length() != 0) {
                                                udd.q("ki2", "Search for next messages");
                                                ki2Var2.h = false;
                                                xs7.E(ki2Var2.e, null, null, new ii2(ki2Var2, str, ki2Var2.j, null), 3);
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        int i3 = s59Var.r(appCompatImageView).c().a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i3), null, shapeDrawable));
                        return appCompatImageView;
                    case 2:
                        k77[] k77VarArr3 = SearchMessageBottomWidget.w0;
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(searchMessageBottomWidget.getContext(), null);
                        appCompatImageView2.setId(j2a.e);
                        float f2 = 32;
                        appCompatImageView2.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        appCompatImageView2.setImageResource(i2a.c);
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView2).a().d().b.b));
                        appCompatImageView2.setContentDescription(appCompatImageView2.getContext().getString(k2a.f));
                        int iX2 = a24.X(4 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX2, iX2, iX2, iX2);
                        final int i4 = 0;
                        a24.Z(appCompatImageView2, 300L, new View.OnClickListener() { // from class: brc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                SearchMessageBottomWidget searchMessageBottomWidget2 = searchMessageBottomWidget;
                                switch (i4) {
                                    case 0:
                                        if (searchMessageBottomWidget2.Z) {
                                            ki2 ki2Var = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i32 = ki2Var.d;
                                            if (i32 - 1 >= 0) {
                                                int i42 = i32 - 1;
                                                ki2Var.d = i42;
                                                hi2 hi2Var = ki2Var.g;
                                                if (hi2Var != null) {
                                                    hi2Var.d(i42, ki2Var.k);
                                                }
                                                hi2 hi2Var2 = ki2Var.g;
                                                if (hi2Var2 != null) {
                                                    hi2Var2.e((ds8) ki2Var.f.get(ki2Var.d - 1));
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        if (searchMessageBottomWidget2.Y) {
                                            ki2 ki2Var2 = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i5 = ki2Var2.d + 1;
                                            ArrayList arrayList = ki2Var2.f;
                                            if (i5 <= arrayList.size()) {
                                                int i6 = ki2Var2.d + 1;
                                                ki2Var2.d = i6;
                                                hi2 hi2Var3 = ki2Var2.g;
                                                if (hi2Var3 != null) {
                                                    hi2Var3.d(i6, ki2Var2.k);
                                                }
                                                hi2 hi2Var4 = ki2Var2.g;
                                                if (hi2Var4 != null) {
                                                    hi2Var4.e((ds8) arrayList.get(ki2Var2.d - 1));
                                                }
                                                if (ki2Var2.d + 1 <= arrayList.size() && ki2Var2.g != null) {
                                                }
                                            }
                                            String str = ki2Var2.c;
                                            if (ki2Var2.h && arrayList.size() - ki2Var2.d < 5 && ki2Var2.j != 0 && str != null && str.length() != 0) {
                                                udd.q("ki2", "Search for next messages");
                                                ki2Var2.h = false;
                                                xs7.E(ki2Var2.e, null, null, new ii2(ki2Var2, str, ki2Var2.j, null), 3);
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        int i5 = s59Var.r(appCompatImageView2).c().a.f;
                        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                        shapeDrawable2.getPaint().setColor(-1);
                        appCompatImageView2.setBackground(new RippleDrawable(ColorStateList.valueOf(i5), null, shapeDrawable2));
                        return appCompatImageView2;
                    default:
                        k77[] k77VarArr4 = SearchMessageBottomWidget.w0;
                        View view = new View(searchMessageBottomWidget.getContext());
                        view.setId(j2a.f);
                        view.setLayoutParams(new re3(a24.X(1 * dh4.c().getDisplayMetrics().density), a24.X(18 * dh4.c().getDisplayMetrics().density)));
                        view.setBackgroundColor(s59Var.r(view).a().d().b.b);
                        return view;
                }
            }
        });
        final int i2 = 1;
        this.c = binding(new s16(this) { // from class: arc
            public final /* synthetic */ SearchMessageBottomWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                final int i22 = 1;
                s59 s59Var = km4.y0;
                final SearchMessageBottomWidget searchMessageBottomWidget = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = SearchMessageBottomWidget.w0;
                        AppCompatTextView appCompatTextView = new AppCompatTextView(searchMessageBottomWidget.getContext(), null);
                        appCompatTextView.setId(j2a.d);
                        appCompatTextView.setMaxLines(1);
                        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                        nte.m.b(appCompatTextView, yq4.b);
                        appCompatTextView.setTextColor(ColorStateList.valueOf(s59Var.r(appCompatTextView).a().d().b.b));
                        appCompatTextView.setText(k2a.g);
                        appCompatTextView.setLayoutParams(new re3(-2, -2));
                        return appCompatTextView;
                    case 1:
                        k77[] k77VarArr2 = SearchMessageBottomWidget.w0;
                        AppCompatImageView appCompatImageView = new AppCompatImageView(searchMessageBottomWidget.getContext(), null);
                        appCompatImageView.setId(j2a.g);
                        float f = 32;
                        appCompatImageView.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        appCompatImageView.setImageResource(i2a.d);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView).a().d().b.b));
                        appCompatImageView.setContentDescription(appCompatImageView.getContext().getString(k2a.i));
                        int iX = a24.X(4 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        a24.Z(appCompatImageView, 300L, new View.OnClickListener() { // from class: brc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                SearchMessageBottomWidget searchMessageBottomWidget2 = searchMessageBottomWidget;
                                switch (i22) {
                                    case 0:
                                        if (searchMessageBottomWidget2.Z) {
                                            ki2 ki2Var = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i32 = ki2Var.d;
                                            if (i32 - 1 >= 0) {
                                                int i42 = i32 - 1;
                                                ki2Var.d = i42;
                                                hi2 hi2Var = ki2Var.g;
                                                if (hi2Var != null) {
                                                    hi2Var.d(i42, ki2Var.k);
                                                }
                                                hi2 hi2Var2 = ki2Var.g;
                                                if (hi2Var2 != null) {
                                                    hi2Var2.e((ds8) ki2Var.f.get(ki2Var.d - 1));
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        if (searchMessageBottomWidget2.Y) {
                                            ki2 ki2Var2 = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i5 = ki2Var2.d + 1;
                                            ArrayList arrayList = ki2Var2.f;
                                            if (i5 <= arrayList.size()) {
                                                int i6 = ki2Var2.d + 1;
                                                ki2Var2.d = i6;
                                                hi2 hi2Var3 = ki2Var2.g;
                                                if (hi2Var3 != null) {
                                                    hi2Var3.d(i6, ki2Var2.k);
                                                }
                                                hi2 hi2Var4 = ki2Var2.g;
                                                if (hi2Var4 != null) {
                                                    hi2Var4.e((ds8) arrayList.get(ki2Var2.d - 1));
                                                }
                                                if (ki2Var2.d + 1 <= arrayList.size() && ki2Var2.g != null) {
                                                }
                                            }
                                            String str = ki2Var2.c;
                                            if (ki2Var2.h && arrayList.size() - ki2Var2.d < 5 && ki2Var2.j != 0 && str != null && str.length() != 0) {
                                                udd.q("ki2", "Search for next messages");
                                                ki2Var2.h = false;
                                                xs7.E(ki2Var2.e, null, null, new ii2(ki2Var2, str, ki2Var2.j, null), 3);
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        int i3 = s59Var.r(appCompatImageView).c().a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i3), null, shapeDrawable));
                        return appCompatImageView;
                    case 2:
                        k77[] k77VarArr3 = SearchMessageBottomWidget.w0;
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(searchMessageBottomWidget.getContext(), null);
                        appCompatImageView2.setId(j2a.e);
                        float f2 = 32;
                        appCompatImageView2.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        appCompatImageView2.setImageResource(i2a.c);
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView2).a().d().b.b));
                        appCompatImageView2.setContentDescription(appCompatImageView2.getContext().getString(k2a.f));
                        int iX2 = a24.X(4 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX2, iX2, iX2, iX2);
                        final int i4 = 0;
                        a24.Z(appCompatImageView2, 300L, new View.OnClickListener() { // from class: brc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                SearchMessageBottomWidget searchMessageBottomWidget2 = searchMessageBottomWidget;
                                switch (i4) {
                                    case 0:
                                        if (searchMessageBottomWidget2.Z) {
                                            ki2 ki2Var = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i32 = ki2Var.d;
                                            if (i32 - 1 >= 0) {
                                                int i42 = i32 - 1;
                                                ki2Var.d = i42;
                                                hi2 hi2Var = ki2Var.g;
                                                if (hi2Var != null) {
                                                    hi2Var.d(i42, ki2Var.k);
                                                }
                                                hi2 hi2Var2 = ki2Var.g;
                                                if (hi2Var2 != null) {
                                                    hi2Var2.e((ds8) ki2Var.f.get(ki2Var.d - 1));
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        if (searchMessageBottomWidget2.Y) {
                                            ki2 ki2Var2 = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i5 = ki2Var2.d + 1;
                                            ArrayList arrayList = ki2Var2.f;
                                            if (i5 <= arrayList.size()) {
                                                int i6 = ki2Var2.d + 1;
                                                ki2Var2.d = i6;
                                                hi2 hi2Var3 = ki2Var2.g;
                                                if (hi2Var3 != null) {
                                                    hi2Var3.d(i6, ki2Var2.k);
                                                }
                                                hi2 hi2Var4 = ki2Var2.g;
                                                if (hi2Var4 != null) {
                                                    hi2Var4.e((ds8) arrayList.get(ki2Var2.d - 1));
                                                }
                                                if (ki2Var2.d + 1 <= arrayList.size() && ki2Var2.g != null) {
                                                }
                                            }
                                            String str = ki2Var2.c;
                                            if (ki2Var2.h && arrayList.size() - ki2Var2.d < 5 && ki2Var2.j != 0 && str != null && str.length() != 0) {
                                                udd.q("ki2", "Search for next messages");
                                                ki2Var2.h = false;
                                                xs7.E(ki2Var2.e, null, null, new ii2(ki2Var2, str, ki2Var2.j, null), 3);
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        int i5 = s59Var.r(appCompatImageView2).c().a.f;
                        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                        shapeDrawable2.getPaint().setColor(-1);
                        appCompatImageView2.setBackground(new RippleDrawable(ColorStateList.valueOf(i5), null, shapeDrawable2));
                        return appCompatImageView2;
                    default:
                        k77[] k77VarArr4 = SearchMessageBottomWidget.w0;
                        View view = new View(searchMessageBottomWidget.getContext());
                        view.setId(j2a.f);
                        view.setLayoutParams(new re3(a24.X(1 * dh4.c().getDisplayMetrics().density), a24.X(18 * dh4.c().getDisplayMetrics().density)));
                        view.setBackgroundColor(s59Var.r(view).a().d().b.b);
                        return view;
                }
            }
        });
        final int i3 = 2;
        this.o = binding(new s16(this) { // from class: arc
            public final /* synthetic */ SearchMessageBottomWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                final int i22 = 1;
                s59 s59Var = km4.y0;
                final SearchMessageBottomWidget searchMessageBottomWidget = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = SearchMessageBottomWidget.w0;
                        AppCompatTextView appCompatTextView = new AppCompatTextView(searchMessageBottomWidget.getContext(), null);
                        appCompatTextView.setId(j2a.d);
                        appCompatTextView.setMaxLines(1);
                        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                        nte.m.b(appCompatTextView, yq4.b);
                        appCompatTextView.setTextColor(ColorStateList.valueOf(s59Var.r(appCompatTextView).a().d().b.b));
                        appCompatTextView.setText(k2a.g);
                        appCompatTextView.setLayoutParams(new re3(-2, -2));
                        return appCompatTextView;
                    case 1:
                        k77[] k77VarArr2 = SearchMessageBottomWidget.w0;
                        AppCompatImageView appCompatImageView = new AppCompatImageView(searchMessageBottomWidget.getContext(), null);
                        appCompatImageView.setId(j2a.g);
                        float f = 32;
                        appCompatImageView.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        appCompatImageView.setImageResource(i2a.d);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView).a().d().b.b));
                        appCompatImageView.setContentDescription(appCompatImageView.getContext().getString(k2a.i));
                        int iX = a24.X(4 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        a24.Z(appCompatImageView, 300L, new View.OnClickListener() { // from class: brc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                SearchMessageBottomWidget searchMessageBottomWidget2 = searchMessageBottomWidget;
                                switch (i22) {
                                    case 0:
                                        if (searchMessageBottomWidget2.Z) {
                                            ki2 ki2Var = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i32 = ki2Var.d;
                                            if (i32 - 1 >= 0) {
                                                int i42 = i32 - 1;
                                                ki2Var.d = i42;
                                                hi2 hi2Var = ki2Var.g;
                                                if (hi2Var != null) {
                                                    hi2Var.d(i42, ki2Var.k);
                                                }
                                                hi2 hi2Var2 = ki2Var.g;
                                                if (hi2Var2 != null) {
                                                    hi2Var2.e((ds8) ki2Var.f.get(ki2Var.d - 1));
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        if (searchMessageBottomWidget2.Y) {
                                            ki2 ki2Var2 = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i5 = ki2Var2.d + 1;
                                            ArrayList arrayList = ki2Var2.f;
                                            if (i5 <= arrayList.size()) {
                                                int i6 = ki2Var2.d + 1;
                                                ki2Var2.d = i6;
                                                hi2 hi2Var3 = ki2Var2.g;
                                                if (hi2Var3 != null) {
                                                    hi2Var3.d(i6, ki2Var2.k);
                                                }
                                                hi2 hi2Var4 = ki2Var2.g;
                                                if (hi2Var4 != null) {
                                                    hi2Var4.e((ds8) arrayList.get(ki2Var2.d - 1));
                                                }
                                                if (ki2Var2.d + 1 <= arrayList.size() && ki2Var2.g != null) {
                                                }
                                            }
                                            String str = ki2Var2.c;
                                            if (ki2Var2.h && arrayList.size() - ki2Var2.d < 5 && ki2Var2.j != 0 && str != null && str.length() != 0) {
                                                udd.q("ki2", "Search for next messages");
                                                ki2Var2.h = false;
                                                xs7.E(ki2Var2.e, null, null, new ii2(ki2Var2, str, ki2Var2.j, null), 3);
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        int i32 = s59Var.r(appCompatImageView).c().a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i32), null, shapeDrawable));
                        return appCompatImageView;
                    case 2:
                        k77[] k77VarArr3 = SearchMessageBottomWidget.w0;
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(searchMessageBottomWidget.getContext(), null);
                        appCompatImageView2.setId(j2a.e);
                        float f2 = 32;
                        appCompatImageView2.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        appCompatImageView2.setImageResource(i2a.c);
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView2).a().d().b.b));
                        appCompatImageView2.setContentDescription(appCompatImageView2.getContext().getString(k2a.f));
                        int iX2 = a24.X(4 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX2, iX2, iX2, iX2);
                        final int i4 = 0;
                        a24.Z(appCompatImageView2, 300L, new View.OnClickListener() { // from class: brc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                SearchMessageBottomWidget searchMessageBottomWidget2 = searchMessageBottomWidget;
                                switch (i4) {
                                    case 0:
                                        if (searchMessageBottomWidget2.Z) {
                                            ki2 ki2Var = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i322 = ki2Var.d;
                                            if (i322 - 1 >= 0) {
                                                int i42 = i322 - 1;
                                                ki2Var.d = i42;
                                                hi2 hi2Var = ki2Var.g;
                                                if (hi2Var != null) {
                                                    hi2Var.d(i42, ki2Var.k);
                                                }
                                                hi2 hi2Var2 = ki2Var.g;
                                                if (hi2Var2 != null) {
                                                    hi2Var2.e((ds8) ki2Var.f.get(ki2Var.d - 1));
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        if (searchMessageBottomWidget2.Y) {
                                            ki2 ki2Var2 = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i5 = ki2Var2.d + 1;
                                            ArrayList arrayList = ki2Var2.f;
                                            if (i5 <= arrayList.size()) {
                                                int i6 = ki2Var2.d + 1;
                                                ki2Var2.d = i6;
                                                hi2 hi2Var3 = ki2Var2.g;
                                                if (hi2Var3 != null) {
                                                    hi2Var3.d(i6, ki2Var2.k);
                                                }
                                                hi2 hi2Var4 = ki2Var2.g;
                                                if (hi2Var4 != null) {
                                                    hi2Var4.e((ds8) arrayList.get(ki2Var2.d - 1));
                                                }
                                                if (ki2Var2.d + 1 <= arrayList.size() && ki2Var2.g != null) {
                                                }
                                            }
                                            String str = ki2Var2.c;
                                            if (ki2Var2.h && arrayList.size() - ki2Var2.d < 5 && ki2Var2.j != 0 && str != null && str.length() != 0) {
                                                udd.q("ki2", "Search for next messages");
                                                ki2Var2.h = false;
                                                xs7.E(ki2Var2.e, null, null, new ii2(ki2Var2, str, ki2Var2.j, null), 3);
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        int i5 = s59Var.r(appCompatImageView2).c().a.f;
                        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                        shapeDrawable2.getPaint().setColor(-1);
                        appCompatImageView2.setBackground(new RippleDrawable(ColorStateList.valueOf(i5), null, shapeDrawable2));
                        return appCompatImageView2;
                    default:
                        k77[] k77VarArr4 = SearchMessageBottomWidget.w0;
                        View view = new View(searchMessageBottomWidget.getContext());
                        view.setId(j2a.f);
                        view.setLayoutParams(new re3(a24.X(1 * dh4.c().getDisplayMetrics().density), a24.X(18 * dh4.c().getDisplayMetrics().density)));
                        view.setBackgroundColor(s59Var.r(view).a().d().b.b);
                        return view;
                }
            }
        });
        final int i4 = 3;
        this.X = binding(new s16(this) { // from class: arc
            public final /* synthetic */ SearchMessageBottomWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                final int i22 = 1;
                s59 s59Var = km4.y0;
                final SearchMessageBottomWidget searchMessageBottomWidget = this.b;
                switch (i4) {
                    case 0:
                        k77[] k77VarArr = SearchMessageBottomWidget.w0;
                        AppCompatTextView appCompatTextView = new AppCompatTextView(searchMessageBottomWidget.getContext(), null);
                        appCompatTextView.setId(j2a.d);
                        appCompatTextView.setMaxLines(1);
                        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                        nte.m.b(appCompatTextView, yq4.b);
                        appCompatTextView.setTextColor(ColorStateList.valueOf(s59Var.r(appCompatTextView).a().d().b.b));
                        appCompatTextView.setText(k2a.g);
                        appCompatTextView.setLayoutParams(new re3(-2, -2));
                        return appCompatTextView;
                    case 1:
                        k77[] k77VarArr2 = SearchMessageBottomWidget.w0;
                        AppCompatImageView appCompatImageView = new AppCompatImageView(searchMessageBottomWidget.getContext(), null);
                        appCompatImageView.setId(j2a.g);
                        float f = 32;
                        appCompatImageView.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        appCompatImageView.setImageResource(i2a.d);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView).a().d().b.b));
                        appCompatImageView.setContentDescription(appCompatImageView.getContext().getString(k2a.i));
                        int iX = a24.X(4 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        a24.Z(appCompatImageView, 300L, new View.OnClickListener() { // from class: brc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                SearchMessageBottomWidget searchMessageBottomWidget2 = searchMessageBottomWidget;
                                switch (i22) {
                                    case 0:
                                        if (searchMessageBottomWidget2.Z) {
                                            ki2 ki2Var = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i322 = ki2Var.d;
                                            if (i322 - 1 >= 0) {
                                                int i42 = i322 - 1;
                                                ki2Var.d = i42;
                                                hi2 hi2Var = ki2Var.g;
                                                if (hi2Var != null) {
                                                    hi2Var.d(i42, ki2Var.k);
                                                }
                                                hi2 hi2Var2 = ki2Var.g;
                                                if (hi2Var2 != null) {
                                                    hi2Var2.e((ds8) ki2Var.f.get(ki2Var.d - 1));
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        if (searchMessageBottomWidget2.Y) {
                                            ki2 ki2Var2 = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i5 = ki2Var2.d + 1;
                                            ArrayList arrayList = ki2Var2.f;
                                            if (i5 <= arrayList.size()) {
                                                int i6 = ki2Var2.d + 1;
                                                ki2Var2.d = i6;
                                                hi2 hi2Var3 = ki2Var2.g;
                                                if (hi2Var3 != null) {
                                                    hi2Var3.d(i6, ki2Var2.k);
                                                }
                                                hi2 hi2Var4 = ki2Var2.g;
                                                if (hi2Var4 != null) {
                                                    hi2Var4.e((ds8) arrayList.get(ki2Var2.d - 1));
                                                }
                                                if (ki2Var2.d + 1 <= arrayList.size() && ki2Var2.g != null) {
                                                }
                                            }
                                            String str = ki2Var2.c;
                                            if (ki2Var2.h && arrayList.size() - ki2Var2.d < 5 && ki2Var2.j != 0 && str != null && str.length() != 0) {
                                                udd.q("ki2", "Search for next messages");
                                                ki2Var2.h = false;
                                                xs7.E(ki2Var2.e, null, null, new ii2(ki2Var2, str, ki2Var2.j, null), 3);
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        int i32 = s59Var.r(appCompatImageView).c().a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i32), null, shapeDrawable));
                        return appCompatImageView;
                    case 2:
                        k77[] k77VarArr3 = SearchMessageBottomWidget.w0;
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(searchMessageBottomWidget.getContext(), null);
                        appCompatImageView2.setId(j2a.e);
                        float f2 = 32;
                        appCompatImageView2.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                        appCompatImageView2.setImageResource(i2a.c);
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView2).a().d().b.b));
                        appCompatImageView2.setContentDescription(appCompatImageView2.getContext().getString(k2a.f));
                        int iX2 = a24.X(4 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView2.setPadding(iX2, iX2, iX2, iX2);
                        final int i42 = 0;
                        a24.Z(appCompatImageView2, 300L, new View.OnClickListener() { // from class: brc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                SearchMessageBottomWidget searchMessageBottomWidget2 = searchMessageBottomWidget;
                                switch (i42) {
                                    case 0:
                                        if (searchMessageBottomWidget2.Z) {
                                            ki2 ki2Var = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i322 = ki2Var.d;
                                            if (i322 - 1 >= 0) {
                                                int i422 = i322 - 1;
                                                ki2Var.d = i422;
                                                hi2 hi2Var = ki2Var.g;
                                                if (hi2Var != null) {
                                                    hi2Var.d(i422, ki2Var.k);
                                                }
                                                hi2 hi2Var2 = ki2Var.g;
                                                if (hi2Var2 != null) {
                                                    hi2Var2.e((ds8) ki2Var.f.get(ki2Var.d - 1));
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        if (searchMessageBottomWidget2.Y) {
                                            ki2 ki2Var2 = (ki2) searchMessageBottomWidget2.p0().o.a;
                                            int i5 = ki2Var2.d + 1;
                                            ArrayList arrayList = ki2Var2.f;
                                            if (i5 <= arrayList.size()) {
                                                int i6 = ki2Var2.d + 1;
                                                ki2Var2.d = i6;
                                                hi2 hi2Var3 = ki2Var2.g;
                                                if (hi2Var3 != null) {
                                                    hi2Var3.d(i6, ki2Var2.k);
                                                }
                                                hi2 hi2Var4 = ki2Var2.g;
                                                if (hi2Var4 != null) {
                                                    hi2Var4.e((ds8) arrayList.get(ki2Var2.d - 1));
                                                }
                                                if (ki2Var2.d + 1 <= arrayList.size() && ki2Var2.g != null) {
                                                }
                                            }
                                            String str = ki2Var2.c;
                                            if (ki2Var2.h && arrayList.size() - ki2Var2.d < 5 && ki2Var2.j != 0 && str != null && str.length() != 0) {
                                                udd.q("ki2", "Search for next messages");
                                                ki2Var2.h = false;
                                                xs7.E(ki2Var2.e, null, null, new ii2(ki2Var2, str, ki2Var2.j, null), 3);
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        int i5 = s59Var.r(appCompatImageView2).c().a.f;
                        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                        shapeDrawable2.getPaint().setColor(-1);
                        appCompatImageView2.setBackground(new RippleDrawable(ColorStateList.valueOf(i5), null, shapeDrawable2));
                        return appCompatImageView2;
                    default:
                        k77[] k77VarArr4 = SearchMessageBottomWidget.w0;
                        View view = new View(searchMessageBottomWidget.getContext());
                        view.setId(j2a.f);
                        view.setLayoutParams(new re3(a24.X(1 * dh4.c().getDisplayMetrics().density), a24.X(18 * dh4.c().getDisplayMetrics().density)));
                        view.setBackgroundColor(s59Var.r(view).a().d().b.b);
                        return view;
                }
            }
        });
    }
}
