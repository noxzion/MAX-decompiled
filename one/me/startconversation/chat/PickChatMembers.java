package one.me.startconversation.chat;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import defpackage.a24;
import defpackage.cic;
import defpackage.ck5;
import defpackage.cs;
import defpackage.dh4;
import defpackage.e98;
import defpackage.eu5;
import defpackage.ez3;
import defpackage.fea;
import defpackage.grd;
import defpackage.h2a;
import defpackage.hc9;
import defpackage.hge;
import defpackage.hq0;
import defpackage.hrd;
import defpackage.ipd;
import defpackage.jj7;
import defpackage.jr;
import defpackage.jrf;
import defpackage.k77;
import defpackage.kca;
import defpackage.lca;
import defpackage.lta;
import defpackage.m7c;
import defpackage.mua;
import defpackage.nea;
import defpackage.ni8;
import defpackage.ob7;
import defpackage.qga;
import defpackage.qk8;
import defpackage.qna;
import defpackage.qw4;
import defpackage.rnc;
import defpackage.s0a;
import defpackage.s16;
import defpackage.s9;
import defpackage.t97;
import defpackage.u0a;
import defpackage.v0a;
import defpackage.vda;
import defpackage.vpa;
import defpackage.wpa;
import defpackage.wx3;
import defpackage.xpa;
import defpackage.zpa;
import defpackage.zqd;
import java.util.Collections;
import java.util.Set;
import kotlin.Metadata;
import one.me.chats.picker.AbstractPickerScreen;
import one.me.chats.picker.members.PickerMembersListWidget;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lone/me/startconversation/chat/PickChatMembers;", "Lone/me/chats/picker/AbstractPickerScreen;", "Lzpa;", "<init>", "()V", "start-conversation_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class PickChatMembers extends AbstractPickerScreen<zpa> {
    public static final /* synthetic */ k77[] B0;
    public final grd A0;
    public final jr x0;
    public final t97 y0;
    public final jj7 z0;

    static {
        hc9 hc9Var = new hc9(PickChatMembers.class, "selectedIds", "getSelectedIds()[J");
        m7c.a.getClass();
        B0 = new k77[]{hc9Var};
    }

    public PickChatMembers() {
        super(new Bundle(0));
        this.x0 = new jr(long[].class, "selected_ids");
        this.y0 = ipd.a.getAccessor().d(qna.class);
        this.z0 = new jj7(new qga(1), (s16) null, 6);
        this.A0 = hrd.a(new hge(lca.w));
        ez3.N(new ck5(u0().Z, new vpa(null, this), 5), getLifecycleScope());
        hq0 hq0Var = new hq0(this, new qk8(25, this));
        if (getRouter() != null) {
            getRouter().a(hq0Var);
        } else {
            addLifecycleListener(new s9(this, hq0Var, 10));
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.z0;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Iterable l0() {
        OneMeButton oneMeButton = new OneMeButton(getContext(), null);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setAppearance(s0a.o);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setText(h2a.Q);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
        layoutParams.setMargins(iX, iX, iX, iX);
        oneMeButton.setLayoutParams(layoutParams);
        a24.Z(oneMeButton, 300L, new eu5(24, this));
        ez3.N(new ck5(u0().Z, new wpa(oneMeButton, null), 5), getViewLifecycleScope());
        return Collections.singletonList(oneMeButton);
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
        neaVar.setId(kca.k);
        neaVar.setTitle(lca.g);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new e98(12, this)));
        return neaVar;
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 156) {
            qna qnaVar = (qna) this.y0.getValue();
            jrf jrfVar = new jrf(this, 1);
            String[] strArr2 = qna.e;
            int i2 = cic.O1;
            int i3 = cic.U1;
            qnaVar.getClass();
            qna.k(jrfVar, strArr, iArr, strArr2, i2, i3);
        }
    }

    @Override // one.me.chats.picker.AbstractPickerScreen, one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(wx3.e(((zpa) u0().c).e, getViewLifecycleOwner().R(), ob7.o), new xpa(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final mua p0() {
        return new zpa();
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final zqd r0() {
        return this.A0;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Set v0(Bundle bundle) {
        long[] longArray = bundle.getLongArray("selected_ids");
        Set setH0 = longArray != null ? cs.h0(longArray) : null;
        return setH0 == null ? qw4.a : setH0;
    }
}
