package one.me.notifications.settings;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.ah1;
import defpackage.ck5;
import defpackage.cr9;
import defpackage.ez3;
import defpackage.g7d;
import defpackage.jj7;
import defpackage.k77;
import defpackage.khb;
import defpackage.m29;
import defpackage.m7c;
import defpackage.mb1;
import defpackage.mq9;
import defpackage.mr5;
import defpackage.n7c;
import defpackage.nea;
import defpackage.nl0;
import defpackage.o;
import defpackage.ob7;
import defpackage.oq9;
import defpackage.q7a;
import defpackage.qna;
import defpackage.rnc;
import defpackage.rq9;
import defpackage.s16;
import defpackage.sn3;
import defpackage.sq9;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.taf;
import defpackage.tq9;
import defpackage.uq9;
import defpackage.urd;
import defpackage.v11;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.xf0;
import defpackage.zma;
import kotlin.Metadata;
import one.me.notifications.settings.NotificationsSettingsScreen;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lone/me/notifications/settings/NotificationsSettingsScreen;", "Lone/me/sdk/arch/Widget;", "Lsn3;", "Lzma;", "<init>", "()V", "notifications-settings_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class NotificationsSettingsScreen extends Widget implements sn3, zma {
    public static final /* synthetic */ k77[] z0;
    public final g7d X;
    public final t97 Y;
    public final mr5 Z;
    public final jj7 a;
    public final sy6 b;
    public final t97 c;
    public final t97 o;
    public final nl0 w0;
    public final nl0 x0;
    public final nl0 y0;

    static {
        khb khbVar = new khb(NotificationsSettingsScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0);
        n7c n7cVar = m7c.a;
        z0 = new k77[]{khbVar, wn6.e(n7cVar, NotificationsSettingsScreen.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0), wn6.f(NotificationsSettingsScreen.class, "resetDefaultsButton", "getResetDefaultsButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar)};
    }

    public NotificationsSettingsScreen() {
        super(null, 0, 3, null);
        this.a = new jj7(new m29(4), (s16) null, 6);
        this.b = sy6.d;
        this.c = createViewModelLazy(cr9.class, new wq9(0, new m29(5)));
        mq9 mq9Var = mq9.a;
        this.o = mq9Var.getAccessor().d(qna.class);
        this.X = new g7d(new mb1(18, this), mq9Var.getExecutors().a());
        this.Y = createViewModelLazy(xf0.class, new wq9(1, new m29(6)));
        this.Z = new mr5(this, mq9Var.getExecutors().a(), 3);
        final int i = 0;
        this.w0 = binding(new s16(this) { // from class: pq9
            public final /* synthetic */ NotificationsSettingsScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                NotificationsSettingsScreen notificationsSettingsScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = NotificationsSettingsScreen.z0;
                        nea neaVar = new nea(notificationsSettingsScreen.getContext(), 6);
                        neaVar.setId(q7a.x);
                        neaVar.setForm(fea.a);
                        neaVar.setTitle(r7a.r);
                        neaVar.setLeftActions(new vda(new qq9(0)));
                        return neaVar;
                    case 1:
                        k77[] k77VarArr2 = NotificationsSettingsScreen.z0;
                        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(notificationsSettingsScreen.getContext(), null, 6);
                        endlessRecyclerView2.setId(q7a.u);
                        endlessRecyclerView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                        endlessRecyclerView2.getContext();
                        endlessRecyclerView2.setLayoutManager(new LinearLayoutManager());
                        endlessRecyclerView2.setAdapter(new t93(notificationsSettingsScreen.Z, notificationsSettingsScreen.X));
                        endlessRecyclerView2.setOverScrollMode(2);
                        endlessRecyclerView2.j(new qtc(km4.y0.r(endlessRecyclerView2), new w48(endlessRecyclerView2, 14, notificationsSettingsScreen), null, 12));
                        endlessRecyclerView2.j(new ix0(3));
                        return endlessRecyclerView2;
                    default:
                        k77[] k77VarArr3 = NotificationsSettingsScreen.z0;
                        OneMeButton oneMeButton = new OneMeButton(notificationsSettingsScreen.getContext(), null);
                        oneMeButton.setId(q7a.v);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        float f = 12;
                        layoutParams.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
                        layoutParams.setMarginEnd(a24.X(f * dh4.c().getDisplayMetrics().density));
                        oneMeButton.setLayoutParams(layoutParams);
                        oneMeButton.setAppearance(s0a.b);
                        oneMeButton.setSize(v0a.b);
                        oneMeButton.setMode(u0a.c);
                        oneMeButton.setText(r7a.p);
                        a24.Z(oneMeButton, 300L, new eu5(18, notificationsSettingsScreen));
                        return oneMeButton;
                }
            }
        });
        final int i2 = 1;
        this.x0 = binding(new s16(this) { // from class: pq9
            public final /* synthetic */ NotificationsSettingsScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                NotificationsSettingsScreen notificationsSettingsScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = NotificationsSettingsScreen.z0;
                        nea neaVar = new nea(notificationsSettingsScreen.getContext(), 6);
                        neaVar.setId(q7a.x);
                        neaVar.setForm(fea.a);
                        neaVar.setTitle(r7a.r);
                        neaVar.setLeftActions(new vda(new qq9(0)));
                        return neaVar;
                    case 1:
                        k77[] k77VarArr2 = NotificationsSettingsScreen.z0;
                        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(notificationsSettingsScreen.getContext(), null, 6);
                        endlessRecyclerView2.setId(q7a.u);
                        endlessRecyclerView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                        endlessRecyclerView2.getContext();
                        endlessRecyclerView2.setLayoutManager(new LinearLayoutManager());
                        endlessRecyclerView2.setAdapter(new t93(notificationsSettingsScreen.Z, notificationsSettingsScreen.X));
                        endlessRecyclerView2.setOverScrollMode(2);
                        endlessRecyclerView2.j(new qtc(km4.y0.r(endlessRecyclerView2), new w48(endlessRecyclerView2, 14, notificationsSettingsScreen), null, 12));
                        endlessRecyclerView2.j(new ix0(3));
                        return endlessRecyclerView2;
                    default:
                        k77[] k77VarArr3 = NotificationsSettingsScreen.z0;
                        OneMeButton oneMeButton = new OneMeButton(notificationsSettingsScreen.getContext(), null);
                        oneMeButton.setId(q7a.v);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        float f = 12;
                        layoutParams.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
                        layoutParams.setMarginEnd(a24.X(f * dh4.c().getDisplayMetrics().density));
                        oneMeButton.setLayoutParams(layoutParams);
                        oneMeButton.setAppearance(s0a.b);
                        oneMeButton.setSize(v0a.b);
                        oneMeButton.setMode(u0a.c);
                        oneMeButton.setText(r7a.p);
                        a24.Z(oneMeButton, 300L, new eu5(18, notificationsSettingsScreen));
                        return oneMeButton;
                }
            }
        });
        final int i3 = 2;
        this.y0 = binding(new s16(this) { // from class: pq9
            public final /* synthetic */ NotificationsSettingsScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                NotificationsSettingsScreen notificationsSettingsScreen = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = NotificationsSettingsScreen.z0;
                        nea neaVar = new nea(notificationsSettingsScreen.getContext(), 6);
                        neaVar.setId(q7a.x);
                        neaVar.setForm(fea.a);
                        neaVar.setTitle(r7a.r);
                        neaVar.setLeftActions(new vda(new qq9(0)));
                        return neaVar;
                    case 1:
                        k77[] k77VarArr2 = NotificationsSettingsScreen.z0;
                        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(notificationsSettingsScreen.getContext(), null, 6);
                        endlessRecyclerView2.setId(q7a.u);
                        endlessRecyclerView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                        endlessRecyclerView2.getContext();
                        endlessRecyclerView2.setLayoutManager(new LinearLayoutManager());
                        endlessRecyclerView2.setAdapter(new t93(notificationsSettingsScreen.Z, notificationsSettingsScreen.X));
                        endlessRecyclerView2.setOverScrollMode(2);
                        endlessRecyclerView2.j(new qtc(km4.y0.r(endlessRecyclerView2), new w48(endlessRecyclerView2, 14, notificationsSettingsScreen), null, 12));
                        endlessRecyclerView2.j(new ix0(3));
                        return endlessRecyclerView2;
                    default:
                        k77[] k77VarArr3 = NotificationsSettingsScreen.z0;
                        OneMeButton oneMeButton = new OneMeButton(notificationsSettingsScreen.getContext(), null);
                        oneMeButton.setId(q7a.v);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        float f = 12;
                        layoutParams.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
                        layoutParams.setMarginEnd(a24.X(f * dh4.c().getDisplayMetrics().density));
                        oneMeButton.setLayoutParams(layoutParams);
                        oneMeButton.setAppearance(s0a.b);
                        oneMeButton.setSize(v0a.b);
                        oneMeButton.setMode(u0a.c);
                        oneMeButton.setText(r7a.p);
                        a24.Z(oneMeButton, 300L, new eu5(18, notificationsSettingsScreen));
                        return oneMeButton;
                }
            }
        });
    }

    @Override // defpackage.zma
    public final void X(boolean z) {
        if (z) {
            return;
        }
        cr9 cr9VarL0 = l0();
        cr9VarL0.x0.m(null, Boolean.TRUE);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.a;
    }

    public final cr9 l0() {
        return (cr9) this.c.getValue();
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        cr9 cr9VarL0 = l0();
        cr9VarL0.A0.m(null, Boolean.valueOf(cr9VarL0.b.b()));
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setId(q7a.n);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        k77[] k77VarArr = z0;
        k77 k77Var = k77VarArr[0];
        linearLayout.addView((nea) this.w0.getValue());
        k77 k77Var2 = k77VarArr[1];
        linearLayout.addView((EndlessRecyclerView2) this.x0.getValue());
        k77 k77Var3 = k77VarArr[2];
        linearLayout.addView((OneMeButton) this.y0.getValue());
        urd.B(new o(3, null, 7), linearLayout);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 177) {
            l0().x0.m(null, Boolean.valueOf(iArr[0] != 0));
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        t0c t0cVar = l0().z0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new rq9(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new v11(((xf0) this.Y.getValue()).w0, l0().y0, new ah1(3, null, 4), 4), getViewLifecycleOwner().R(), ob7Var), new sq9(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().w0, getViewLifecycleOwner().R(), ob7Var), new tq9(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().C0, getViewLifecycleOwner().R(), ob7Var), new uq9(null, this), 5), getViewLifecycleScope());
    }

    @Override // defpackage.sn3
    public final void w(int i) {
        if (i != 5) {
            return;
        }
        cr9 cr9VarL0 = l0();
        cr9VarL0.getClass();
        taf.o(cr9VarL0.C0, oq9.b);
    }
}
