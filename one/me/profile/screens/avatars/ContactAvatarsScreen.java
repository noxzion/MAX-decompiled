package one.me.profile.screens.avatars;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.a9a;
import defpackage.b20;
import defpackage.bg3;
import defpackage.bh3;
import defpackage.cea;
import defpackage.ck5;
import defpackage.dg3;
import defpackage.eg3;
import defpackage.ek8;
import defpackage.ez3;
import defpackage.f;
import defpackage.fe2;
import defpackage.fea;
import defpackage.g15;
import defpackage.gg3;
import defpackage.gw2;
import defpackage.hg0;
import defpackage.hg3;
import defpackage.hoc;
import defpackage.hw4;
import defpackage.i6b;
import defpackage.ig3;
import defpackage.jb5;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.k77;
import defpackage.kb5;
import defpackage.khb;
import defpackage.m7c;
import defpackage.mnc;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.n7c;
import defpackage.nea;
import defpackage.o23;
import defpackage.ob7;
import defpackage.pae;
import defpackage.qda;
import defpackage.qsf;
import defpackage.r4a;
import defpackage.rh2;
import defpackage.rnc;
import defpackage.s16;
import defpackage.s8a;
import defpackage.spb;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.taf;
import defpackage.tq3;
import defpackage.u8a;
import defpackage.v6e;
import defpackage.vda;
import defpackage.vg3;
import defpackage.wg3;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.xg3;
import defpackage.yg3;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import one.me.profile.screens.avatars.ContactAvatarsScreen;
import one.me.sdk.conductor.changehandlers.swipe.SwipeWidget;
import ru.ok.tamtam.ExceptionHandler$HandledException;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000b¨\u0006\f"}, d2 = {"Lone/me/profile/screens/avatars/ContactAvatarsScreen;", "Lone/me/sdk/conductor/changehandlers/swipe/SwipeWidget;", "Ldg3;", "Ltq3;", "Lhoc;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "id", "(J)V", "profile_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ContactAvatarsScreen extends SwipeWidget implements dg3, tq3, hoc {
    public static final /* synthetic */ k77[] D0;
    public final eg3 A0;
    public final t97 B0;
    public final t97 C0;
    public final qda X;
    public final sy6 Y;
    public final jj7 Z;
    public final t97 o;
    public final t97 w0;
    public final n0c x0;
    public final n0c y0;
    public final n0c z0;

    static {
        khb khbVar = new khb(ContactAvatarsScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0);
        n7c n7cVar = m7c.a;
        D0 = new k77[]{khbVar, wn6.e(n7cVar, ContactAvatarsScreen.class, "viewPager", "getViewPager()Landroidx/viewpager2/widget/ViewPager2;", 0), wn6.f(ContactAvatarsScreen.class, "progressIndication", "getProgressIndication()Landroid/view/View;", 0, n7cVar)};
    }

    public ContactAvatarsScreen(Bundle bundle) {
        super(bundle);
        this.o = i6b.a.g();
        this.X = qda.a;
        this.Y = sy6.c;
        this.Z = new jj7(mnc.AVATAR_VIEWER);
        this.w0 = createViewModelLazy(bh3.class, new rh2(23, new fe2(bundle, 1)));
        this.x0 = viewBinding(spb.profile_contact_avatars_toolbar);
        this.y0 = viewBinding(spb.profile_contact_avatars_viewpager);
        this.z0 = viewBinding(spb.profile_contact_avatars_progress_indicator);
        eg3 eg3Var = new eg3(this, 0);
        eg3Var.A0 = hw4.a;
        this.A0 = eg3Var;
        final int i = 0;
        this.B0 = ez3.O(3, new s16(this) { // from class: fg3
            public final /* synthetic */ ContactAvatarsScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ContactAvatarsScreen contactAvatarsScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = ContactAvatarsScreen.D0;
                        im imVarRequireActivity = contactAvatarsScreen.requireActivity();
                        return new qsf(imVarRequireActivity.getWindow(), imVarRequireActivity.getWindow().getDecorView());
                    default:
                        k77[] k77VarArr2 = ContactAvatarsScreen.D0;
                        return contactAvatarsScreen.requireResources().getString(avb.tt_of);
                }
            }
        });
        final int i2 = 1;
        this.C0 = ez3.O(3, new s16(this) { // from class: fg3
            public final /* synthetic */ ContactAvatarsScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ContactAvatarsScreen contactAvatarsScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = ContactAvatarsScreen.D0;
                        im imVarRequireActivity = contactAvatarsScreen.requireActivity();
                        return new qsf(imVarRequireActivity.getWindow(), imVarRequireActivity.getWindow().getDecorView());
                    default:
                        k77[] k77VarArr2 = ContactAvatarsScreen.D0;
                        return contactAvatarsScreen.requireResources().getString(avb.tt_of);
                }
            }
        });
    }

    public static final void t0(ContactAvatarsScreen contactAvatarsScreen, int i) {
        int size = contactAvatarsScreen.A0.A0.size();
        if (i < 0 || size <= 0) {
            contactAvatarsScreen.y0().setTitle("");
            return;
        }
        contactAvatarsScreen.y0().setTitle((i + 1) + " " + ((String) contactAvatarsScreen.C0.getValue()) + " " + size);
    }

    @Override // defpackage.hoc
    /* renamed from: O */
    public final boolean getZ0() {
        return true;
    }

    @Override // defpackage.t6e
    public final boolean R() {
        return ((kb5) ((jb5) this.o.getValue())).t();
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getX() {
        return this.Y;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.Z;
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget
    public final boolean m0() {
        return false;
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget
    public final void n0() {
        View view = getView();
        if (view != null) {
            this.X.getClass();
            view.setBackgroundColor(-15263716);
        }
        v0(true);
        w0(true);
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget
    public final void o0() {
        View view = getView();
        if (view != null) {
            this.X.getClass();
            view.setBackgroundColor(0);
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        qda qdaVar = qda.a;
        qda qdaVar2 = this.X;
        boolean z = !(qdaVar2 == qdaVar);
        t97 t97Var = this.B0;
        ((qsf) t97Var.getValue()).b(z);
        ((qsf) t97Var.getValue()).a(z);
        ((qsf) t97Var.getValue()).a.J();
        v6e v6eVar = new v6e(getContext());
        v6eVar.setId(-1);
        v6eVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        qdaVar2.getClass();
        v6eVar.setBackgroundColor(-15263716);
        int i = spb.profile_contact_avatars_viewpager;
        ViewPager2 viewPager2 = new ViewPager2(v6eVar.getContext());
        viewPager2.setId(i);
        viewPager2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        viewPager2.setLayoutDirection(0);
        viewPager2.setOffscreenPageLimit(1);
        v6eVar.addView(viewPager2);
        int i2 = spb.profile_contact_avatars_toolbar;
        nea neaVar = new nea(v6eVar.getContext(), 6);
        neaVar.setId(i2);
        neaVar.setCustomTheme(qdaVar2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 48;
        neaVar.setLayoutParams(layoutParams);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new gw2(1, this)));
        neaVar.setRightActions(new cea(new f(1, this, ContactAvatarsScreen.class, "showContextActionsMenu", "showContextActionsMenu(Landroid/view/View;)V", 0, 15)));
        ek8.h(neaVar);
        v6eVar.addView(neaVar);
        int i3 = spb.profile_contact_avatars_progress_indicator;
        FrameLayout frameLayout = new FrameLayout(v6eVar.getContext());
        frameLayout.setId(i3);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        qdaVar2.getClass();
        frameLayout.setBackgroundColor(1376587021);
        a9a a9aVar = new a9a(frameLayout.getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        a9aVar.setLayoutParams(layoutParams2);
        a9aVar.setAppearance(s8a.a);
        a9aVar.setSize(u8a.a);
        frameLayout.addView(a9aVar);
        frameLayout.setOnClickListener(new b20(4));
        frameLayout.setVisibility(8);
        v6eVar.addView(frameLayout);
        return v6eVar;
    }

    @Override // defpackage.rr3
    public final void onDestroy() {
        super.onDestroy();
        v0(true);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        z0().setAdapter(this.A0);
        z0().b(new hg0(6, this));
        t97 t97Var = this.w0;
        t0c t0cVar = ((bh3) t97Var.getValue()).z0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new hg3(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((bh3) t97Var.getValue()).A0, getViewLifecycleOwner().R(), ob7Var), new ig3(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget
    public final void p0() {
        if (getView() != null) {
            y0().setVisibility(8);
            y0().setAlpha(0.0f);
            v0(true);
        }
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget
    public final Long r0() {
        return 1000L;
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget
    public final Integer s0() {
        this.X.getClass();
        return -15263716;
    }

    public final void u0(boolean z) {
        float f = z ? 1.0f : 0.0f;
        if (x0().getAlpha() == f) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = x0().animate();
        viewPropertyAnimatorAnimate.cancel();
        viewPropertyAnimatorAnimate.alpha(f).setDuration(200L).setListener(new gg3(this, z, 0)).start();
    }

    public final void v0(boolean z) {
        t97 t97Var = this.B0;
        if (z) {
            ((qsf) t97Var.getValue()).a.K(3);
        } else {
            ((qsf) t97Var.getValue()).a.r(3);
        }
    }

    public final void w0(boolean z) {
        if ((y0().getVisibility() == 0) == z) {
            return;
        }
        float f = z ? 1.0f : 0.0f;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = y0().animate();
        viewPropertyAnimatorAnimate.cancel();
        viewPropertyAnimatorAnimate.alpha(f).setDuration(200L).setListener(new gg3(this, z, 1)).start();
    }

    public final View x0() {
        return (View) this.z0.T0(this, D0[2]);
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        bh3 bh3Var = (bh3) this.w0.getValue();
        int currentItem = z0().getCurrentItem();
        bg3 bg3Var = (bg3) o23.Y(currentItem, (List) bh3Var.z0.a.getValue());
        if (bg3Var == null) {
            return;
        }
        try {
            String str = (String) o23.V(bg3Var.b);
            t97 t97Var = bh3Var.w0;
            if (i == 1) {
                taf.n(bh3Var, ((n3a) ((pae) t97Var.getValue())).b(), null, new wg3(bh3Var, str, null), 2);
                return;
            }
            if (i == 2) {
                taf.n(bh3Var, ((n3a) ((pae) t97Var.getValue())).b(), null, new yg3(bh3Var, str, null), 2);
            } else if (i == 3) {
                taf.n(bh3Var, ((n3a) ((pae) t97Var.getValue())).b(), null, new xg3(bh3Var, currentItem, str, bg3Var, null), 2);
            } else {
                if (i != 4) {
                    return;
                }
                taf.n(bh3Var, ((n3a) ((pae) t97Var.getValue())).b(), null, new vg3(bh3Var, bg3Var, currentItem, null), 2);
            }
        } catch (NoSuchElementException e) {
            ((r4a) ((g15) bh3Var.Z.getValue())).c(new ExceptionHandler$HandledException("model.urls.isNotEmpty() == false", e, 4, null), false);
        }
    }

    public final nea y0() {
        return (nea) this.x0.T0(this, D0[0]);
    }

    public final ViewPager2 z0() {
        return (ViewPager2) this.y0.T0(this, D0[1]);
    }

    public ContactAvatarsScreen(long j) {
        this(jjd.j(new wia("EXTRA_CONTACT_ID", Long.valueOf(j))));
    }
}
