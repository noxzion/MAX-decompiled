package one.me.profile.screens.addmembers;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import defpackage.a24;
import defpackage.c3d;
import defpackage.c6;
import defpackage.ck5;
import defpackage.cs;
import defpackage.d5;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.fea;
import defpackage.grd;
import defpackage.hge;
import defpackage.hq0;
import defpackage.hrd;
import defpackage.i6b;
import defpackage.j8a;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.l;
import defpackage.l8a;
import defpackage.lc3;
import defpackage.lta;
import defpackage.m;
import defpackage.m7c;
import defpackage.mua;
import defpackage.n3a;
import defpackage.n9;
import defpackage.nea;
import defpackage.ni8;
import defpackage.o9;
import defpackage.ob7;
import defpackage.ou3;
import defpackage.p9;
import defpackage.pae;
import defpackage.q9;
import defpackage.qw4;
import defpackage.r9;
import defpackage.rnc;
import defpackage.ru3;
import defpackage.s0a;
import defpackage.s16;
import defpackage.s9;
import defpackage.u0a;
import defpackage.v0a;
import defpackage.vda;
import defpackage.wia;
import defpackage.wx3;
import defpackage.xs7;
import defpackage.zqd;
import java.util.Collections;
import java.util.Set;
import kotlin.Metadata;
import one.me.chats.picker.AbstractPickerScreen;
import one.me.chats.picker.members.PickerMembersListWidget;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\n¨\u0006\u000b"}, d2 = {"Lone/me/profile/screens/addmembers/AddChatMembersScreen;", "Lone/me/chats/picker/AbstractPickerScreen;", "Lo9;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", ApiProtocol.PARAM_CHAT_ID, "(J)V", "profile_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class AddChatMembersScreen extends AbstractPickerScreen<o9> implements lc3 {
    public static final /* synthetic */ k77[] B0 = {new khb(AddChatMembersScreen.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0), c3d.g(m7c.a, AddChatMembersScreen.class, "selectedIds", "getSelectedIds()[J")};
    public final grd A0;
    public final jr x0;
    public final jr y0;
    public final jj7 z0;

    public AddChatMembersScreen(Bundle bundle) {
        super(bundle);
        this.x0 = new jr(Long.class, 0L, "chat_id");
        this.y0 = new jr(long[].class, "selected_ids");
        this.z0 = new jj7(new m(2), (s16) null, 6);
        this.A0 = hrd.a(new hge(l8a.d));
        ez3.N(new ck5(u0().Z, new p9(null, this), 5), getLifecycleScope());
        hq0 hq0Var = new hq0(this, new c6(3, this));
        if (getRouter() != null) {
            getRouter().a(hq0Var);
        } else {
            addLifecycleListener(new s9(this, hq0Var, 0));
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.z0;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (i == j8a.h) {
            return;
        }
        o9 o9Var = (o9) u0().c;
        Set set = (Set) u0().Z.a.getValue();
        ou3 ou3Var = o9Var.d;
        o9Var.g.o1(o9Var, o9.i[0], ou3Var != null ? xs7.D(ou3Var, ((n3a) ((pae) o9Var.c.getValue())).b(), ru3.b, new n9(i, o9Var, set, null)) : null);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Iterable l0() {
        OneMeButton oneMeButton = new OneMeButton(getContext(), null);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setAppearance(s0a.o);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setText(((o9) u0().c).h ? l8a.c : l8a.b);
        oneMeButton.c(1, false);
        oneMeButton.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
        layoutParams.setMargins(iX, iX, iX, iX);
        oneMeButton.setLayoutParams(layoutParams);
        a24.Z(oneMeButton, 300L, new d5(5, this));
        ez3.N(new ck5(u0().Z, new q9(oneMeButton, null), 5), getViewLifecycleScope());
        return Collections.singletonList(oneMeButton);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final lta m0() {
        return (ni8) i6b.a.getAccessor().c(ni8.class);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Widget n0(String str) {
        k77 k77Var = B0[0];
        return new PickerMembersListWidget(str, ((Number) this.x0.a(this)).longValue(), true, null);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final nea o0(Context context) {
        nea neaVar = new nea(context, 6);
        neaVar.setId(j8a.k);
        neaVar.setTitle(((o9) u0().c).h ? l8a.f : l8a.e);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new l(3, this)));
        return neaVar;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen, one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(wx3.e(((o9) u0().c).f, getViewLifecycleOwner().R(), ob7.o), new r9(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final mua p0() {
        k77 k77Var = B0[0];
        long jLongValue = ((Number) this.x0.a(this)).longValue();
        i6b i6bVar = i6b.a;
        return new o9(jLongValue, i6bVar.c(), i6bVar.f());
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

    public AddChatMembersScreen(long j) {
        this(jjd.j(new wia("chat_id", Long.valueOf(j))));
    }
}
