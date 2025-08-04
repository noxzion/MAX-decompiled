package one.me.startconversation.channel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import defpackage.bv2;
import defpackage.ck5;
import defpackage.cs;
import defpackage.ed3;
import defpackage.ez3;
import defpackage.fea;
import defpackage.gba;
import defpackage.gqa;
import defpackage.grd;
import defpackage.hc9;
import defpackage.hge;
import defpackage.hq0;
import defpackage.hrd;
import defpackage.ipd;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.kca;
import defpackage.khb;
import defpackage.lca;
import defpackage.lta;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.mqa;
import defpackage.mua;
import defpackage.nea;
import defpackage.ni8;
import defpackage.nl0;
import defpackage.oqa;
import defpackage.pae;
import defpackage.pk;
import defpackage.pqa;
import defpackage.qga;
import defpackage.qw4;
import defpackage.r7e;
import defpackage.rqa;
import defpackage.s16;
import defpackage.s9;
import defpackage.sqa;
import defpackage.vda;
import defpackage.wia;
import defpackage.zqd;
import java.util.Collections;
import java.util.Set;
import kotlin.Metadata;
import one.me.chats.picker.AbstractPickerScreen;
import one.me.chats.picker.members.PickerMembersListWidget;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;
import one.me.startconversation.channel.PickSubscribersScreen;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lone/me/startconversation/channel/PickSubscribersScreen;", "Lone/me/chats/picker/AbstractPickerScreen;", "Lgqa;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", ApiProtocol.PARAM_CHAT_ID, "(J)V", "start-conversation_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class PickSubscribersScreen extends AbstractPickerScreen<gqa> {
    public static final /* synthetic */ k77[] D0 = {new hc9(PickSubscribersScreen.class, "selectedIds", "getSelectedIds()[J"), m4b.g(m7c.a, PickSubscribersScreen.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0), new khb(PickSubscribersScreen.class, "confirmButton", "getConfirmButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0)};
    public gba A0;
    public final grd B0;
    public final nl0 C0;
    public final jr x0;
    public final jr y0;
    public final r7e z0;

    public PickSubscribersScreen(Bundle bundle) {
        super(bundle);
        this.x0 = new jr(long[].class, "selected_ids");
        this.y0 = new jr(Long.class, "id");
        this.z0 = new r7e(new qga(2));
        this.B0 = hrd.a(new hge(lca.w));
        final int i = 0;
        this.C0 = binding(new s16(this) { // from class: nqa
            public final /* synthetic */ PickSubscribersScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                PickSubscribersScreen pickSubscribersScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = PickSubscribersScreen.D0;
                        OneMeButton oneMeButton = new OneMeButton(pickSubscribersScreen.getContext(), null);
                        oneMeButton.setId(kca.l);
                        oneMeButton.setSize(v0a.c);
                        oneMeButton.setAppearance(s0a.o);
                        oneMeButton.setMode(u0a.a);
                        oneMeButton.setText(h2a.Q);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        layoutParams.setMargins(iX, iX, iX, iX);
                        oneMeButton.setLayoutParams(layoutParams);
                        return oneMeButton;
                    default:
                        k77[] k77VarArr2 = PickSubscribersScreen.D0;
                        int i2 = e87.a;
                        if (e87.b(e87.c)) {
                            bm3.p(pickSubscribersScreen);
                        }
                        return jue.a;
                }
            }
        });
        ez3.N(new ck5(u0().Z, new pqa(this, null), 5), getLifecycleScope());
        final int i2 = 1;
        hq0 hq0Var = new hq0(this, new s16(this) { // from class: nqa
            public final /* synthetic */ PickSubscribersScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                PickSubscribersScreen pickSubscribersScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = PickSubscribersScreen.D0;
                        OneMeButton oneMeButton = new OneMeButton(pickSubscribersScreen.getContext(), null);
                        oneMeButton.setId(kca.l);
                        oneMeButton.setSize(v0a.c);
                        oneMeButton.setAppearance(s0a.o);
                        oneMeButton.setMode(u0a.a);
                        oneMeButton.setText(h2a.Q);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        layoutParams.setMargins(iX, iX, iX, iX);
                        oneMeButton.setLayoutParams(layoutParams);
                        return oneMeButton;
                    default:
                        k77[] k77VarArr2 = PickSubscribersScreen.D0;
                        int i22 = e87.a;
                        if (e87.b(e87.c)) {
                            bm3.p(pickSubscribersScreen);
                        }
                        return jue.a;
                }
            }
        });
        if (getRouter() != null) {
            getRouter().a(hq0Var);
        } else {
            addLifecycleListener(new s9(this, hq0Var, 11));
        }
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Iterable l0() {
        ez3.N(new ck5(u0().Z, new rqa(this, null), 5), getViewLifecycleScope());
        return Collections.singletonList(w0());
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final lta m0() {
        return (ni8) ipd.a.getAccessor().c(ni8.class);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Widget n0(String str) {
        return new PickerMembersListWidget(str, 0L, false, 6, null);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final nea o0(Context context) {
        nea neaVar = new nea(context, 6);
        neaVar.setId(kca.p);
        neaVar.setTitle(lca.e);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new oqa(this, 0)));
        return neaVar;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen, one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(((gqa) u0().c).h, new sqa(this, null), 5), getViewLifecycleScope());
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final mua p0() {
        k77 k77Var = D0[1];
        long jLongValue = ((Number) this.y0.a(this)).longValue();
        ipd ipdVar = ipd.a;
        return new gqa(jLongValue, ipdVar.getAccessor().d(pk.class), ipdVar.getAccessor().d(pae.class), ipdVar.getAccessor().d(bv2.class), ipdVar.getAccessor().d(mqa.class), ipdVar.getAccessor().d(ed3.class));
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final zqd r0() {
        return this.B0;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Set v0(Bundle bundle) {
        long[] longArray = bundle.getLongArray("selected_ids");
        Set setH0 = longArray != null ? cs.h0(longArray) : null;
        return setH0 == null ? qw4.a : setH0;
    }

    public final OneMeButton w0() {
        k77 k77Var = D0[2];
        return (OneMeButton) this.C0.getValue();
    }

    public PickSubscribersScreen(long j) {
        this(jjd.j(new wia("id", Long.valueOf(j))));
    }
}
