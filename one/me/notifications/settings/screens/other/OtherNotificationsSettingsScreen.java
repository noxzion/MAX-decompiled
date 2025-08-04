package one.me.notifications.settings.screens.other;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.a24;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.g7d;
import defpackage.k77;
import defpackage.khb;
import defpackage.m7c;
import defpackage.mb1;
import defpackage.mq9;
import defpackage.nea;
import defpackage.nl0;
import defpackage.o;
import defpackage.ob7;
import defpackage.q7a;
import defpackage.qga;
import defpackage.s16;
import defpackage.sga;
import defpackage.sy6;
import defpackage.t97;
import defpackage.uga;
import defpackage.urd;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wx3;
import kotlin.Metadata;
import one.me.notifications.settings.screens.other.OtherNotificationsSettingsScreen;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/notifications/settings/screens/other/OtherNotificationsSettingsScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "notifications-settings_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class OtherNotificationsSettingsScreen extends Widget {
    public static final /* synthetic */ k77[] Y = {new khb(OtherNotificationsSettingsScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), wn6.e(m7c.a, OtherNotificationsSettingsScreen.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0)};
    public final nl0 X;
    public final sy6 a;
    public final t97 b;
    public final g7d c;
    public final nl0 o;

    public OtherNotificationsSettingsScreen() {
        super(null, 0, 3, null);
        this.a = sy6.d;
        this.b = createViewModelLazy(uga.class, new wq9(2, new qga(0)));
        this.c = new g7d(new mb1(19, this), mq9.a.getExecutors().a());
        final int i = 0;
        this.o = binding(new s16(this) { // from class: rga
            public final /* synthetic */ OtherNotificationsSettingsScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                OtherNotificationsSettingsScreen otherNotificationsSettingsScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = OtherNotificationsSettingsScreen.Y;
                        nea neaVar = new nea(otherNotificationsSettingsScreen.getContext(), 6);
                        neaVar.setId(q7a.t);
                        neaVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                        neaVar.setForm(fea.a);
                        neaVar.setTitle(r7a.o);
                        neaVar.setLeftActions(new vda(new qq9(14)));
                        return neaVar;
                    default:
                        k77[] k77VarArr2 = OtherNotificationsSettingsScreen.Y;
                        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(otherNotificationsSettingsScreen.getContext(), null, 6);
                        endlessRecyclerView2.setId(q7a.r);
                        endlessRecyclerView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        endlessRecyclerView2.getContext();
                        endlessRecyclerView2.setLayoutManager(new LinearLayoutManager());
                        endlessRecyclerView2.setOverScrollMode(2);
                        endlessRecyclerView2.setAdapter(otherNotificationsSettingsScreen.c);
                        endlessRecyclerView2.j(new qtc(km4.y0.r(endlessRecyclerView2), new dd9(25), null, 12));
                        endlessRecyclerView2.j(new vi2(1));
                        return endlessRecyclerView2;
                }
            }
        });
        final int i2 = 1;
        this.X = binding(new s16(this) { // from class: rga
            public final /* synthetic */ OtherNotificationsSettingsScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                OtherNotificationsSettingsScreen otherNotificationsSettingsScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = OtherNotificationsSettingsScreen.Y;
                        nea neaVar = new nea(otherNotificationsSettingsScreen.getContext(), 6);
                        neaVar.setId(q7a.t);
                        neaVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                        neaVar.setForm(fea.a);
                        neaVar.setTitle(r7a.o);
                        neaVar.setLeftActions(new vda(new qq9(14)));
                        return neaVar;
                    default:
                        k77[] k77VarArr2 = OtherNotificationsSettingsScreen.Y;
                        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(otherNotificationsSettingsScreen.getContext(), null, 6);
                        endlessRecyclerView2.setId(q7a.r);
                        endlessRecyclerView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        endlessRecyclerView2.getContext();
                        endlessRecyclerView2.setLayoutManager(new LinearLayoutManager());
                        endlessRecyclerView2.setOverScrollMode(2);
                        endlessRecyclerView2.setAdapter(otherNotificationsSettingsScreen.c);
                        endlessRecyclerView2.j(new qtc(km4.y0.r(endlessRecyclerView2), new dd9(25), null, 12));
                        endlessRecyclerView2.j(new vi2(1));
                        return endlessRecyclerView2;
                }
            }
        });
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.a;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setId(q7a.p);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        float f = 12;
        linearLayout.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(f * dh4.c().getDisplayMetrics().density), 0);
        k77[] k77VarArr = Y;
        k77 k77Var = k77VarArr[0];
        linearLayout.addView((nea) this.o.getValue());
        k77 k77Var2 = k77VarArr[1];
        linearLayout.addView((EndlessRecyclerView2) this.X.getValue());
        urd.B(new o(3, null, 8), linearLayout);
        return linearLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        ez3.N(new ck5(wx3.e(((uga) this.b.getValue()).Y, getViewLifecycleOwner().R(), ob7.o), new sga(null, this), 5), getViewLifecycleScope());
    }
}
