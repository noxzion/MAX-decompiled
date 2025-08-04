package one.me.notifications.settings.screens.chat;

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
import defpackage.kj2;
import defpackage.lj2;
import defpackage.m7c;
import defpackage.mb1;
import defpackage.mq9;
import defpackage.nea;
import defpackage.nl0;
import defpackage.o;
import defpackage.ob7;
import defpackage.p22;
import defpackage.q7a;
import defpackage.rh2;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t97;
import defpackage.urd;
import defpackage.wn6;
import defpackage.wx3;
import kotlin.Metadata;
import one.me.notifications.settings.screens.chat.ChatNotificationsSettingsScreen;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/notifications/settings/screens/chat/ChatNotificationsSettingsScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "notifications-settings_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ChatNotificationsSettingsScreen extends Widget {
    public static final /* synthetic */ k77[] Y = {new khb(ChatNotificationsSettingsScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), wn6.e(m7c.a, ChatNotificationsSettingsScreen.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0)};
    public final nl0 X;
    public final sy6 a;
    public final t97 b;
    public final g7d c;
    public final nl0 o;

    public ChatNotificationsSettingsScreen() {
        super(null, 0, 3, null);
        this.a = sy6.d;
        int i = 2;
        this.b = createViewModelLazy(lj2.class, new rh2(i, new p22(23)));
        this.c = new g7d(new mb1(i, this), mq9.a.getExecutors().a());
        final int i2 = 0;
        this.o = binding(new s16(this) { // from class: ij2
            public final /* synthetic */ ChatNotificationsSettingsScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ChatNotificationsSettingsScreen chatNotificationsSettingsScreen = this.b;
                int i3 = 0;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = ChatNotificationsSettingsScreen.Y;
                        nea neaVar = new nea(chatNotificationsSettingsScreen.getContext(), 6);
                        neaVar.setId(q7a.e);
                        neaVar.setForm(fea.a);
                        neaVar.setTitle(r7a.d);
                        neaVar.setLeftActions(new vda(new hd1(19)));
                        return neaVar;
                    default:
                        k77[] k77VarArr2 = ChatNotificationsSettingsScreen.Y;
                        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(chatNotificationsSettingsScreen.getContext(), null, 6);
                        endlessRecyclerView2.setId(q7a.c);
                        endlessRecyclerView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        endlessRecyclerView2.getContext();
                        endlessRecyclerView2.setLayoutManager(new LinearLayoutManager());
                        endlessRecyclerView2.setOverScrollMode(2);
                        g7d g7dVar = chatNotificationsSettingsScreen.c;
                        endlessRecyclerView2.setAdapter(g7dVar);
                        endlessRecyclerView2.j(new qtc(km4.y0.r(endlessRecyclerView2), new zx1(12, chatNotificationsSettingsScreen), null, 12));
                        endlessRecyclerView2.j(new vi2(0));
                        ryd rydVar = new ryd(endlessRecyclerView2, g7dVar, new hj2(0, new ka(chatNotificationsSettingsScreen, 5, endlessRecyclerView2)));
                        endlessRecyclerView2.j(rydVar);
                        urd.B(new jj2(rydVar, null, i3), endlessRecyclerView2);
                        return endlessRecyclerView2;
                }
            }
        });
        final int i3 = 1;
        this.X = binding(new s16(this) { // from class: ij2
            public final /* synthetic */ ChatNotificationsSettingsScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ChatNotificationsSettingsScreen chatNotificationsSettingsScreen = this.b;
                int i32 = 0;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = ChatNotificationsSettingsScreen.Y;
                        nea neaVar = new nea(chatNotificationsSettingsScreen.getContext(), 6);
                        neaVar.setId(q7a.e);
                        neaVar.setForm(fea.a);
                        neaVar.setTitle(r7a.d);
                        neaVar.setLeftActions(new vda(new hd1(19)));
                        return neaVar;
                    default:
                        k77[] k77VarArr2 = ChatNotificationsSettingsScreen.Y;
                        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(chatNotificationsSettingsScreen.getContext(), null, 6);
                        endlessRecyclerView2.setId(q7a.c);
                        endlessRecyclerView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        endlessRecyclerView2.getContext();
                        endlessRecyclerView2.setLayoutManager(new LinearLayoutManager());
                        endlessRecyclerView2.setOverScrollMode(2);
                        g7d g7dVar = chatNotificationsSettingsScreen.c;
                        endlessRecyclerView2.setAdapter(g7dVar);
                        endlessRecyclerView2.j(new qtc(km4.y0.r(endlessRecyclerView2), new zx1(12, chatNotificationsSettingsScreen), null, 12));
                        endlessRecyclerView2.j(new vi2(0));
                        ryd rydVar = new ryd(endlessRecyclerView2, g7dVar, new hj2(0, new ka(chatNotificationsSettingsScreen, 5, endlessRecyclerView2)));
                        endlessRecyclerView2.j(rydVar);
                        urd.B(new jj2(rydVar, null, i32), endlessRecyclerView2);
                        return endlessRecyclerView2;
                }
            }
        });
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getC() {
        return this.a;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setId(q7a.b);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        float f = 12;
        linearLayout.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(f * dh4.c().getDisplayMetrics().density), 0);
        k77[] k77VarArr = Y;
        k77 k77Var = k77VarArr[0];
        linearLayout.addView((nea) this.o.getValue());
        k77 k77Var2 = k77VarArr[1];
        linearLayout.addView((EndlessRecyclerView2) this.X.getValue());
        urd.B(new o(3, null, 1), linearLayout);
        return linearLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        ez3.N(new ck5(wx3.e(((lj2) this.b.getValue()).X, getViewLifecycleOwner().R(), ob7.o), new kj2(null, this), 5), getViewLifecycleScope());
    }
}
