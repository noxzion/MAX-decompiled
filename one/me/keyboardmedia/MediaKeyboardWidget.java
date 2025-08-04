package one.me.keyboardmedia;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.a24;
import defpackage.b20;
import defpackage.c78;
import defpackage.c9;
import defpackage.d78;
import defpackage.dh4;
import defpackage.e78;
import defpackage.e87;
import defpackage.ek8;
import defpackage.er7;
import defpackage.ex1;
import defpackage.ex9;
import defpackage.gw2;
import defpackage.hg0;
import defpackage.hw4;
import defpackage.inc;
import defpackage.ip;
import defpackage.iu7;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.l61;
import defpackage.l87;
import defpackage.m7c;
import defpackage.mhe;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nc7;
import defpackage.o87;
import defpackage.or3;
import defpackage.p23;
import defpackage.p87;
import defpackage.pda;
import defpackage.qpc;
import defpackage.rd2;
import defpackage.swb;
import defpackage.t97;
import defpackage.u68;
import defpackage.ug4;
import defpackage.uo3;
import defpackage.ur3;
import defpackage.urd;
import defpackage.vz0;
import defpackage.wia;
import defpackage.wn6;
import defpackage.x54;
import defpackage.x5a;
import defpackage.xz;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.keyboardmedia.MediaKeyboardWidget;
import one.me.sdk.arch.Widget;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000eB\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B%\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\r¨\u0006\u000f"}, d2 = {"Lone/me/keyboardmedia/MediaKeyboardWidget;", "Lone/me/sdk/arch/Widget;", "Lmhe;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "", ApiProtocol.PARAM_CHAT_ID, "", "onlyEmoji", "(Ljava/lang/String;JZLx54;)V", "c78", "keyboard-media_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class MediaKeyboardWidget extends Widget implements mhe {
    public static final /* synthetic */ k77[] G0;
    public final p87 A0;
    public rd2 B0;
    public hg0 C0;
    public final EnumMap D0;
    public ObjectAnimator E0;
    public AnimatorSet F0;
    public final n0c X;
    public final n0c Y;
    public final n0c Z;
    public final jr a;
    public final jr b;
    public final t97 c;
    public er7 o;
    public final n0c w0;
    public final n0c x0;
    public final n0c y0;
    public ur3 z0;

    static {
        khb khbVar = new khb(MediaKeyboardWidget.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0);
        n7c n7cVar = m7c.a;
        G0 = new k77[]{khbVar, wn6.e(n7cVar, MediaKeyboardWidget.class, "onlyEmoji", "getOnlyEmoji()Z", 0), wn6.f(MediaKeyboardWidget.class, "bottomPanelView", "getBottomPanelView()Landroid/view/View;", 0, n7cVar), wn6.f(MediaKeyboardWidget.class, "keyboardBottomTabs", "getKeyboardBottomTabs()Lone/me/keyboardmedia/tablayout/KeyboardTabLayout;", 0, n7cVar), wn6.f(MediaKeyboardWidget.class, "keyboardViewPager", "getKeyboardViewPager()Landroidx/viewpager2/widget/ViewPager2;", 0, n7cVar), wn6.f(MediaKeyboardWidget.class, "settingsButton", "getSettingsButton()Landroid/view/View;", 0, n7cVar), wn6.f(MediaKeyboardWidget.class, "removeButton", "getRemoveButton()Landroid/view/View;", 0, n7cVar), wn6.f(MediaKeyboardWidget.class, "showcaseButton", "getShowcaseButton()Landroid/view/View;", 0, n7cVar)};
    }

    public MediaKeyboardWidget(String str, long j, boolean z, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str)), new wia("arg_key_chat_id", Long.valueOf(j)), new wia("arg_key_only_emoji", Boolean.valueOf(z))));
    }

    public final void l0() {
        if (getView() == null) {
            return;
        }
        List list = this.A0.a;
        int currentItem = n0().getCurrentItem();
        if (currentItem < 0 || currentItem > p23.A(list)) {
            return;
        }
        l87 l87Var = (l87) list.get(currentItem);
        int iOrdinal = l87Var.ordinal();
        if (iOrdinal == 0) {
            p0(l87Var, (RecyclerView) n0().findViewById(x5a.n));
        } else {
            if (iOrdinal != 1) {
                return;
            }
            p0(l87Var, (RecyclerView) n0().findViewById(x5a.c));
        }
    }

    public final View m0() {
        return (View) this.X.T0(this, G0[2]);
    }

    public final ViewPager2 n0() {
        return (ViewPager2) this.Z.T0(this, G0[4]);
    }

    public final boolean o0() {
        k77 k77Var = G0[1];
        return ((Boolean) this.b.a(this)).booleanValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = 3;
        final int i2 = 0;
        final int i3 = 1;
        FrameLayout frameLayout = new FrameLayout(getContext());
        Continuation continuation = null;
        urd.B(new d78(i, continuation, i3), frameLayout);
        int i4 = e87.a;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, e87.a(frameLayout.getContext())));
        ViewPager2 viewPager2 = new ViewPager2(frameLayout.getContext());
        viewPager2.setId(x5a.f);
        viewPager2.setUserInputEnabled(false);
        viewPager2.setOverScrollMode(2);
        viewPager2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        swb.r(viewPager2);
        frameLayout.addView(viewPager2);
        FrameLayout frameLayout2 = new FrameLayout(frameLayout.getContext());
        frameLayout2.setId(x5a.a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, a24.X(48 * dh4.c().getDisplayMetrics().density));
        layoutParams.gravity = 80;
        frameLayout2.setLayoutParams(layoutParams);
        urd.B(new d78(i, continuation, i2), frameLayout2);
        frameLayout2.setClickable(true);
        View view = new View(frameLayout2.getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, a24.W(dh4.c().getDisplayMetrics().density * 0.5d));
        layoutParams2.gravity = 48;
        view.setLayoutParams(layoutParams2);
        urd.B(new uo3(i, continuation, i3), view);
        frameLayout2.addView(view);
        int iX = a24.X(28 * dh4.c().getDisplayMetrics().density);
        View appCompatImageView = new AppCompatImageView(frameLayout2.getContext(), null);
        appCompatImageView.setId(x5a.j);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iX, iX);
        layoutParams3.gravity = 8388627;
        float f = 12;
        layoutParams3.leftMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        appCompatImageView.setLayoutParams(layoutParams3);
        appCompatImageView.setPadding(4, 4, 4, 4);
        urd.B(new ex1(i, continuation, i3), appCompatImageView);
        a24.Z(appCompatImageView, 300L, new b20(5));
        frameLayout2.addView(appCompatImageView);
        View appCompatImageView2 = new AppCompatImageView(frameLayout2.getContext(), null);
        appCompatImageView2.setId(x5a.k);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(iX, iX);
        layoutParams4.gravity = 8388629;
        layoutParams4.rightMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        appCompatImageView2.setLayoutParams(layoutParams4);
        appCompatImageView2.setPadding(4, 4, 4, 4);
        urd.B(new ex1(i, continuation, 2), appCompatImageView2);
        a24.Z(appCompatImageView2, 300L, new View.OnClickListener(this) { // from class: a78
            public final /* synthetic */ MediaKeyboardWidget b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MediaKeyboardWidget mediaKeyboardWidget = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = MediaKeyboardWidget.G0;
                        b87 b87Var = b87.c;
                        mediaKeyboardWidget.getClass();
                        k77 k77Var = MediaKeyboardWidget.G0[0];
                        long jLongValue = ((Number) mediaKeyboardWidget.a.a(mediaKeyboardWidget)).longValue();
                        b87Var.P1().b(":stickers/showcase?chat_id=" + jLongValue, null);
                        break;
                    default:
                        k77[] k77VarArr2 = MediaKeyboardWidget.G0;
                        View view3 = mediaKeyboardWidget.getView();
                        if (view3 != null) {
                            lp.K(view3, ie6.KEYBOARD_TAP);
                        }
                        taf.o(((u68) mediaKeyboardWidget.c.getValue()).X, n68.a);
                        break;
                }
            }
        });
        frameLayout2.addView(appCompatImageView2);
        View appCompatImageView3 = new AppCompatImageView(frameLayout2.getContext(), null);
        appCompatImageView3.setId(x5a.i);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iX, iX);
        layoutParams5.gravity = 8388629;
        layoutParams5.rightMargin = a24.X(f * dh4.c().getDisplayMetrics().density);
        appCompatImageView3.setLayoutParams(layoutParams5);
        appCompatImageView3.setPadding(4, 4, 4, 4);
        urd.B(new ex1(i, continuation, i), appCompatImageView3);
        appCompatImageView3.setOnClickListener(new View.OnClickListener(this) { // from class: a78
            public final /* synthetic */ MediaKeyboardWidget b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MediaKeyboardWidget mediaKeyboardWidget = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = MediaKeyboardWidget.G0;
                        b87 b87Var = b87.c;
                        mediaKeyboardWidget.getClass();
                        k77 k77Var = MediaKeyboardWidget.G0[0];
                        long jLongValue = ((Number) mediaKeyboardWidget.a.a(mediaKeyboardWidget)).longValue();
                        b87Var.P1().b(":stickers/showcase?chat_id=" + jLongValue, null);
                        break;
                    default:
                        k77[] k77VarArr2 = MediaKeyboardWidget.G0;
                        View view3 = mediaKeyboardWidget.getView();
                        if (view3 != null) {
                            lp.K(view3, ie6.KEYBOARD_TAP);
                        }
                        taf.o(((u68) mediaKeyboardWidget.c.getValue()).X, n68.a);
                        break;
                }
            }
        });
        frameLayout2.addView(appCompatImageView3);
        o87 o87Var = new o87(frameLayout2.getContext(), null);
        o87Var.setId(x5a.p);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 17;
        int iX2 = a24.X(8 * dh4.c().getDisplayMetrics().density);
        o87Var.setPadding(o87Var.getPaddingLeft(), iX2, o87Var.getPaddingRight(), iX2);
        o87Var.setLayoutParams(layoutParams6);
        o87Var.setTabMode(0);
        frameLayout2.addView(o87Var);
        frameLayout.addView(frameLayout2);
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        u68 u68Var = (u68) this.c.getValue();
        int currentItem = n0().getCurrentItem();
        List list = this.A0.a;
        u68Var.getClass();
        if (currentItem >= 0 && currentItem < list.size()) {
            l87 l87Var = (l87) list.get(currentItem);
            ((qpc) ((ip) u68Var.c.getValue())).k("app.last.media_keyboard.page.id", Long.valueOf(wn6.c(l87Var.b)));
        }
        ObjectAnimator objectAnimator = this.E0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.E0 = null;
        AnimatorSet animatorSet = this.F0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.F0 = null;
        ur3 ur3Var = this.z0;
        if (ur3Var != null) {
            ur3Var.c();
        }
        this.z0 = null;
        hg0 hg0Var = this.C0;
        if (hg0Var != null) {
            n0().g(hg0Var);
        }
        this.C0 = null;
        this.D0.clear();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        ((o87) this.Y.T0(this, G0[3])).onThemeChanged(pdaVar);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        List listSingletonList;
        int i = 3;
        er7 er7Var = this.o;
        k77[] k77VarArr = G0;
        k77 k77Var = k77VarArr[0];
        long jLongValue = ((Number) this.a.a(this)).longValue();
        Object objE = ek8.E(getArgs(), Widget.ARG_SCOPE_ID, inc.class);
        if (objE == null) {
            throw new IllegalArgumentException(wn6.i("No value passed for key arg_key_scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
        }
        this.B0 = new rd2(this, er7Var, jLongValue, ((inc) ((Parcelable) objE)).a);
        n0().setAdapter(this.B0);
        ViewPager2 viewPager2N0 = n0();
        hg0 hg0Var = new hg0(9, this);
        this.C0 = hg0Var;
        viewPager2N0.b(hg0Var);
        o87 o87Var = (o87) this.Y.T0(this, k77VarArr[3]);
        ViewPager2 viewPager2N02 = n0();
        p87 p87Var = this.A0;
        p87Var.getClass();
        ur3 ur3Var = new ur3(o87Var, viewPager2N02, new xz(o87Var, p87Var, viewPager2N02, 12));
        ur3Var.a();
        this.z0 = ur3Var;
        ex9 onBackPressedDispatcher = getOnBackPressedDispatcher();
        if (onBackPressedDispatcher != null) {
            nc7 nc7Var = this.lifecycleOwner;
            or3 or3Var = new or3(!o0(), new gw2(29, this));
            if (nc7Var != null) {
                onBackPressedDispatcher.a(nc7Var, or3Var);
            } else {
                onBackPressedDispatcher.b(or3Var);
            }
        }
        if (o0()) {
            listSingletonList = Collections.singletonList(l87.Z);
        } else {
            l87.o.getClass();
            listSingletonList = l87.X;
        }
        p87Var.a = listSingletonList;
        rd2 rd2Var = this.B0;
        if (rd2Var != null) {
            if (rd2Var.C0.isEmpty() && (!listSingletonList.isEmpty())) {
                rd2Var.C0 = listSingletonList;
                rd2Var.p(0, listSingletonList.size());
            } else {
                ug4 ug4VarE = iu7.e(new l61(i, rd2Var.C0, listSingletonList));
                rd2Var.C0 = listSingletonList;
                ug4VarE.a(new c9(i, rd2Var));
            }
        }
        ViewPager2 viewPager2N03 = n0();
        View childAt = viewPager2N03.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
            recyclerView.setHasFixedSize(true);
        }
        rd2 rd2Var2 = this.B0;
        if ((rd2Var2 != null ? rd2Var2.C0.size() : 0) > 0) {
            ((View) this.x0.T0(this, k77VarArr[6])).setVisibility(o0() ? 0 : 8);
            ((View) this.w0.T0(this, k77VarArr[5])).setVisibility(o0() ^ true ? 0 : 8);
            ((View) this.y0.T0(this, k77VarArr[7])).setVisibility(o0() ^ true ? 0 : 8);
            u68 u68Var = (u68) this.c.getValue();
            u68Var.getClass();
            Iterator it = listSingletonList.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (wn6.c(((l87) it.next()).b) == ((qpc) ((ip) u68Var.c.getValue())).g.getLong("app.last.media_keyboard.page.id", 0L)) {
                    break;
                } else {
                    i2++;
                }
            }
            viewPager2N03.e(i2 >= 0 ? i2 : 0, true);
            int i3 = e87.a;
            viewPager2N03.measure(View.MeasureSpec.makeMeasureSpec(viewPager2N03.getContext().getResources().getDisplayMetrics().widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(e87.a(viewPager2N03.getContext()), 1073741824));
            l0();
        }
    }

    public final void p0(l87 l87Var, RecyclerView recyclerView) {
        EnumMap enumMap = this.D0;
        if (enumMap.containsKey(l87Var) || recyclerView == null) {
            return;
        }
        c78 c78Var = new c78(getContext(), new vz0(0, this, MediaKeyboardWidget.class, "showBottomPanel", "showBottomPanel()V", 0, 29), new e78(0, this, MediaKeyboardWidget.class, "hideBottomPanel", "hideBottomPanel()V", 0, 0));
        recyclerView.m(c78Var);
        enumMap.put((EnumMap) l87Var, (l87) c78Var);
    }

    public MediaKeyboardWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jr(Long.class, 0L, "arg_key_chat_id");
        this.b = new jr(Boolean.class, Boolean.FALSE, "arg_key_only_emoji");
        Object objE = ek8.E(bundle, Widget.ARG_SCOPE_ID, inc.class);
        if (objE != null) {
            this.c = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE)).a, u68.class, null);
            this.X = viewBinding(x5a.a);
            this.Y = viewBinding(x5a.p);
            this.Z = viewBinding(x5a.f);
            this.w0 = viewBinding(x5a.j);
            this.x0 = viewBinding(x5a.i);
            this.y0 = viewBinding(x5a.k);
            p87 p87Var = new p87();
            p87Var.a = hw4.a;
            this.A0 = p87Var;
            this.D0 = new EnumMap(l87.class);
            return;
        }
        throw new IllegalArgumentException(wn6.i("No value passed for key arg_key_scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
    }

    public /* synthetic */ MediaKeyboardWidget(String str, long j, boolean z, int i, x54 x54Var) {
        this(str, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? false : z, null);
    }
}
